// Integration tests: drive the native-core host against the recovered
// Electron<->native message protocol.
//
// Two layers:
// - In-process message pairs: a minimal replica of the skeleton client
//   (reconstructed/launcher/src/native-client.ts) sends requests in the exact
//   wire shape and routes replies exactly as NativeClient.onMessage does.
// - Forked entry: the real dist/src/child.js is forked with an IPC channel to
//   verify the load report and a round trip over actual Node IPC.

import assert from 'node:assert/strict';
import { fork } from 'node:child_process';
import { once } from 'node:events';
import * as path from 'node:path';
import { test } from 'node:test';
import {
  ALL_FUNCTION_NAMES,
  BACKGROUND_FUNCTION_NAMES,
  CHECK_FOR_BACKGROUND_JAR_UPDATES_DONE_CALLBACK_INDEX,
  CHECK_FOR_JAR_UPDATES_DATA_CALLBACK_INDEX,
  CHECK_FOR_JAR_UPDATES_DONE_CALLBACK_INDEX,
  JAR_UPDATE_STATES,
  LaunchAppFunction,
  NativeHost,
  NativeReply,
  NativeRpcRequest,
  RECONSTRUCTED_RENDERER_FUNCTION_NAMES,
  RENDERER_FUNCTION_NAMES,
  augmentRegistryWithNativeModule,
  createRegistry,
  loadNativeModule,
} from '../src';

type CallbackFn = (...args: unknown[]) => void;

interface PendingCall {
  resolve: (value: unknown) => void;
  reject: (reason: unknown) => void;
  callbacks: Map<number, CallbackFn>;
}

// Mirrors NativeClient: function arguments become null placeholders at their
// indexes, replies are routed by type, native_callback dispatches through the
// per-callbackId callback map.
class CapturingClient {
  readonly messages: NativeReply[] = [];
  private nextCallbackId = 0;
  private readonly pending = new Map<number, PendingCall>();
  readonly host: NativeHost;

  constructor(registry: Map<string, LaunchAppFunction>) {
    this.host = new NativeHost(registry, (message) => {
      this.messages.push(message);
      this.route(message);
    });
  }

  get lastCallbackId(): number {
    return this.nextCallbackId;
  }

  call(name: string, ...args: unknown[]): Promise<unknown> {
    return new Promise((resolve, reject) => {
      const callbackId = ++this.nextCallbackId;
      const callbacks = new Map<number, CallbackFn>();
      const functionsToSend: number[] = [];
      const callArgs = args.map((value, index) => {
        if (typeof value === 'function') {
          callbacks.set(index, value as CallbackFn);
          functionsToSend.push(index);
          return null; // placeholder; rebuilt in the host
        }
        return value;
      });
      this.pending.set(callbackId, { resolve, reject, callbacks });
      const request: NativeRpcRequest = { functionName: name, args: callArgs, callbackId, functionsToSend };
      this.host.handleMessage(request);
    });
  }

  private route(message: NativeReply): void {
    switch (message.type) {
      case 'native_result':
        this.pending.get(message.callbackId)?.resolve(message.result);
        break;
      case 'native_error':
        this.pending.get(message.callbackId)?.reject(new Error(String(message.error)));
        break;
      case 'native_callback': {
        const callback = this.pending.get(message.callbackId)?.callbacks.get(message.index);
        callback?.(...message.args);
        break;
      }
      default:
        break;
    }
  }
}

test('every background.js launchApp method is registered and rejects honestly', async () => {
  const client = new CapturingClient(createRegistry());
  let expectedCallbackId = 0;
  for (const name of BACKGROUND_FUNCTION_NAMES) {
    expectedCallbackId += 1;
    await assert.rejects(client.call(name), { message: `not reconstructed: ${name}` });
    assert.deepEqual(client.messages[client.messages.length - 1], {
      type: 'native_error',
      callbackId: expectedCallbackId,
      error: `not reconstructed: ${name}`,
    });
  }
  assert.equal(client.messages.length, BACKGROUND_FUNCTION_NAMES.length);
});

test('the full recovered surface (background + renderer + jar update) is registered without gaps or duplicates', () => {
  const registry = createRegistry();
  assert.equal(new Set(ALL_FUNCTION_NAMES).size, ALL_FUNCTION_NAMES.length);
  assert.equal(registry.size, ALL_FUNCTION_NAMES.length);
  // 9 background.js direct calls + 34 renderer invokeLaunchAppMethod names +
  // the reconstructed checkForJarUpdates.
  assert.equal(ALL_FUNCTION_NAMES.length, 44);
  for (const name of ALL_FUNCTION_NAMES) {
    assert.equal(typeof registry.get(name), 'function', `missing registry entry: ${name}`);
  }
});

test('every renderer invokeLaunchAppMethod name dispatches as an honest stub', async () => {
  const client = new CapturingClient(createRegistry());
  let expectedCallbackId = 0;
  for (const name of RENDERER_FUNCTION_NAMES) {
    if ((RECONSTRUCTED_RENDERER_FUNCTION_NAMES as readonly string[]).includes(name)) {
      continue; // reconstructed variants are covered by their own tests
    }
    expectedCallbackId += 1;
    await assert.rejects(client.call(name), { message: `not reconstructed: ${name}` });
    assert.deepEqual(client.messages[client.messages.length - 1], {
      type: 'native_error',
      callbackId: expectedCallbackId,
      error: `not reconstructed: ${name}`,
    });
  }
  // RENDERER_FUNCTION_NAMES holds only the stub names; the reconstructed
  // renderer variant checkForBackgroundJarUpdates is excluded from the walk.
  const stubbedNames = RENDERER_FUNCTION_NAMES.filter(
    (name) => !(RECONSTRUCTED_RENDERER_FUNCTION_NAMES as readonly string[]).includes(name),
  );
  assert.equal(client.messages.length, stubbedNames.length);
});

test('unknown functions take the skeleton not-available path', async () => {
  const client = new CapturingClient(createRegistry());
  await assert.rejects(client.call('definitelyNotARecoveredFunction'), {
    message: 'native function not available: definitelyNotARecoveredFunction',
  });
  assert.deepEqual(client.messages[0], {
    type: 'native_error',
    callbackId: 1,
    error: 'native function not available: definitelyNotARecoveredFunction',
  });
});

test('value arguments round trip untouched', async () => {
  const registry = createRegistry();
  registry.set('test.echo', (...args: unknown[]) => args);
  const client = new CapturingClient(registry);
  const result = await client.call('test.echo', 'uuid', 3, null, true);
  assert.deepEqual(result, ['uuid', 3, null, true]);
  assert.deepEqual(client.messages[0], {
    type: 'native_result',
    callbackId: 1,
    result: ['uuid', 3, null, true],
  });
});

test('function-arg callback round trip: callback message precedes the result', async () => {
  const registry = createRegistry();
  registry.set('test.emit', (...args: unknown[]) => {
    (args[0] as CallbackFn)('hello', 42);
    return 'done';
  });
  const client = new CapturingClient(registry);
  const received: unknown[][] = [];
  const result = await client.call('test.emit', (...args: unknown[]) => {
    received.push(args);
  });
  assert.equal(result, 'done');
  assert.deepEqual(received, [['hello', 42]]);
  assert.deepEqual(client.messages, [
    { type: 'native_callback', callbackId: 1, index: 0, args: ['hello', 42] },
    { type: 'native_result', callbackId: 1, result: 'done' },
  ]);
});

test('thrown errors become native_error replies', async () => {
  const registry = createRegistry();
  registry.set('test.boom', () => {
    throw new Error('boom');
  });
  const client = new CapturingClient(registry);
  await assert.rejects(client.call('test.boom'), { message: 'boom' });
  assert.deepEqual(client.messages[0], { type: 'native_error', callbackId: 1, error: 'boom' });
});

test('checkForJarUpdates walks updateFound + the 54 recovered states and completes with code 0', async () => {
  const client = new CapturingClient(createRegistry());
  const payloads: string[] = [];
  const doneCode = new Promise<number>((resolve, reject) => {
    client
      .call(
        'checkForJarUpdates',
        'account-uuid',
        3,
        'value',
        null,
        true,
        { nested: 'value' },
        (payload: string) => {
          payloads.push(payload);
        },
        (code: number) => resolve(code),
      )
      .catch(reject);
  });

  const code = await doneCode;
  assert.equal(code, 0);

  interface ProgressEvent {
    type: string;
    extra_data?: { fileName?: string };
    percent?: number;
    bytesPerSec?: number;
    name?: string;
  }
  const events = payloads.map((payload) => JSON.parse(payload) as ProgressEvent);

  const walkedTypes = events.slice(1).map((event) => event.type);
  assert.deepEqual(walkedTypes, JAR_UPDATE_STATES.map((state) => state.name));
  assert.equal(events.length, JAR_UPDATE_STATES.length + 1);
  assert.equal(walkedTypes[walkedTypes.length - 1], 'updateDone');

  // Field placement follows the renderer switch evidence: progress fields are
  // TOP-LEVEL on the event; extra_data carries only fileName.
  assert.deepEqual(events[0], { type: 'updateFound', extra_data: { fileName: 'BLClient.jar' } });
  assert.deepEqual(events.find((event) => event.type === 'verifyJar'), {
    type: 'verifyJar',
    extra_data: { fileName: 'BLClient.jar' },
  });
  const patchData = events.find((event) => event.type === 'patchDataProgress');
  assert.ok(patchData);
  assert.ok(typeof patchData.percent === 'number');
  assert.deepEqual(patchData.extra_data, { fileName: 'BLClient.jar' });
  const dependency = events.find((event) => event.type === 'dependencyDownloadReceiveRate');
  assert.ok(dependency);
  assert.ok('name' in dependency && 'percent' in dependency && 'bytesPerSec' in dependency);
  assert.equal(dependency.extra_data, undefined);
  const downloadJson = events.find(
    (event) => event.type === 'downloadBadlionAssetsJsonDownloadPercentComplete',
  );
  assert.ok(downloadJson);
  assert.ok('percent' in downloadJson && 'bytesPerSec' in downloadJson && !('name' in downloadJson));
  const patchFile = events.find((event) => event.type === 'patchBadlionAssetFile');
  assert.ok(patchFile && typeof patchFile.name === 'string' && !('percent' in patchFile));
  assert.deepEqual(events.find((event) => event.type === 'baseCheck'), { type: 'baseCheck' });

  // Placeholder percent values progress monotonically across the run.
  let lastPercent = 0;
  for (const event of events) {
    const percent = event.percent;
    if (typeof percent === 'number') {
      assert.ok(percent >= lastPercent, `percent regressed at ${event.type}`);
      lastPercent = percent;
    }
  }

  // Wire shape: updateFound is delivered synchronously during the native call
  // (before native_result), the state walk and completion follow on the event
  // loop, done (index 7) with code 0 is the last message.
  const updateFoundPayload = JSON.stringify({ type: 'updateFound', extra_data: { fileName: 'BLClient.jar' } });
  assert.deepEqual(client.messages[0], {
    type: 'native_callback',
    callbackId: 1,
    index: CHECK_FOR_JAR_UPDATES_DATA_CALLBACK_INDEX,
    args: [updateFoundPayload],
  });
  assert.equal(client.messages[1].type, 'native_result');
  assert.equal((client.messages[1] as { result?: unknown }).result, undefined);
  assert.equal(client.messages.length, 1 + 1 + JAR_UPDATE_STATES.length + 1);
  assert.deepEqual(client.messages[client.messages.length - 1], {
    type: 'native_callback',
    callbackId: 1,
    index: CHECK_FOR_JAR_UPDATES_DONE_CALLBACK_INDEX,
    args: [0],
  });
});

test('checkForJarUpdates validates its six value arguments defensively', async () => {
  const client = new CapturingClient(createRegistry());
  const onData = () => {};

  await assert.rejects(
    client.call('checkForJarUpdates', 'uuid', 2, 3, 4, 5, 6, onData),
    { message: 'checkForJarUpdates: expected 8 arguments (6 value arguments + data callback + done callback), received 7' },
  );
  await assert.rejects(
    client.call('checkForJarUpdates', 42, 2, 3, 4, 5, 6, onData, () => {}),
    { message: 'checkForJarUpdates: argument 0 (uuid) must be a string' },
  );
  await assert.rejects(
    client.call('checkForJarUpdates', 'uuid', 2, undefined, 4, 5, 6, onData, () => {}),
    { message: 'checkForJarUpdates: argument 2 must be a value argument (semantics not reconstructed; shape validated only)' },
  );
  await assert.rejects(
    client.call('checkForJarUpdates', 'uuid', 2, 3, 4, 5, 6, 'not-a-function', () => {}),
    { message: 'checkForJarUpdates: argument 6 must be the progress data callback' },
  );
  await assert.rejects(
    client.call('checkForJarUpdates', 'uuid', 2, 3, 4, 5, 6, onData, null),
    { message: 'checkForJarUpdates: argument 7 must be the completion code callback' },
  );

  // Failed validation must not start a state walk: only native_error replies
  // exist for these callback ids.
  assert.equal(client.messages.filter((message) => message.type === 'native_error').length, 5);
  assert.equal(client.messages.filter((message) => message.type === 'native_callback').length, 0);
});

test('checkForBackgroundJarUpdates walks every requested version and reports the recovered per-version codes object', async () => {
  const client = new CapturingClient(createRegistry());
  const payloads: string[] = [];
  const doneCodes = new Promise<Record<string, number>>((resolve, reject) => {
    client
      .call(
        'checkForBackgroundJarUpdates',
        'account-uuid',
        [
          { mcVersion: '1.8.9', insiderBuild: false, testBuild: false, optifine: true },
          { mcVersion: '1.21.4', insiderBuild: true },
        ],
        4,
        (payload: string) => payloads.push(payload),
        (codes: Record<string, number>) => resolve(codes),
      )
      .catch(reject);
  });

  const codes = await doneCodes;
  assert.deepEqual(codes, { '1.8.9': 0, '1.21.4': 0 });

  interface BackgroundEvent {
    type: string;
    mcVersion?: string;
  }
  const events = payloads.map((payload) => JSON.parse(payload) as BackgroundEvent);

  // updateFound + the 54 recovered states, per version, sequentially.
  assert.equal(events.length, 2 * (JAR_UPDATE_STATES.length + 1));
  assert.equal(events[0].type, 'updateFound');
  assert.equal(events[0].mcVersion, '1.8.9');

  const perVersionTypes = new Map<string, string[]>();
  for (const event of events) {
    assert.equal(typeof event.mcVersion, 'string', `event ${event.type} lacks mcVersion`);
    const list = perVersionTypes.get(event.mcVersion as string) ?? [];
    list.push(event.type);
    perVersionTypes.set(event.mcVersion as string, list);
  }
  const expectedWalk = ['updateFound', ...JAR_UPDATE_STATES.map((state) => state.name)];
  assert.deepEqual(perVersionTypes.get('1.8.9'), expectedWalk);
  assert.deepEqual(perVersionTypes.get('1.21.4'), expectedWalk);

  // Wire shape: data callbacks for both versions, one native_result, then the
  // done callback (index 4) carrying the recovered codes object last.
  assert.equal(client.messages[0].type, 'native_callback');
  assert.equal(client.messages[1].type, 'native_result');
  assert.deepEqual(client.messages[client.messages.length - 1], {
    type: 'native_callback',
    callbackId: 1,
    index: CHECK_FOR_BACKGROUND_JAR_UPDATES_DONE_CALLBACK_INDEX,
    args: [{ '1.8.9': 0, '1.21.4': 0 }],
  });
  assert.equal(
    client.messages.filter((message) => message.type === 'native_callback').length,
    2 * (JAR_UPDATE_STATES.length + 1) + 1,
  );
});

test('checkForBackgroundJarUpdates validates uuid, versions, sentinel, and callbacks defensively', async () => {
  const client = new CapturingClient(createRegistry());
  const onData = () => {};
  const versions = [{ mcVersion: '1.8.9' }];

  await assert.rejects(
    client.call('checkForBackgroundJarUpdates', 'uuid', versions, 4, onData),
    { message: 'checkForBackgroundJarUpdates: expected 5 arguments (uuid + versions + sentinel + data callback + done callback), received 4' },
  );
  await assert.rejects(
    client.call('checkForBackgroundJarUpdates', 42, versions, 4, onData, () => {}),
    { message: 'checkForBackgroundJarUpdates: argument 0 (uuid) must be a string' },
  );
  await assert.rejects(
    client.call('checkForBackgroundJarUpdates', 'uuid', 'nope', 4, onData, () => {}),
    { message: 'checkForBackgroundJarUpdates: argument 1 (versions) must be a non-empty array of version requests' },
  );
  await assert.rejects(
    client.call('checkForBackgroundJarUpdates', 'uuid', [], 4, onData, () => {}),
    { message: 'checkForBackgroundJarUpdates: argument 1 (versions) must be a non-empty array of version requests' },
  );
  await assert.rejects(
    client.call('checkForBackgroundJarUpdates', 'uuid', ['1.8.9'], 4, onData, () => {}),
    { message: 'checkForBackgroundJarUpdates: versions[0] must be a {mcVersion, insiderBuild, testBuild, optifine} request object' },
  );
  await assert.rejects(
    client.call('checkForBackgroundJarUpdates', 'uuid', [{ insiderBuild: false }], 4, onData, () => {}),
    { message: 'checkForBackgroundJarUpdates: versions[0].mcVersion must be a string' },
  );
  await assert.rejects(
    client.call('checkForBackgroundJarUpdates', 'uuid', versions, undefined, onData, () => {}),
    { message: 'checkForBackgroundJarUpdates: argument 2 (sentinel, literal 4 at the recovered call site) must be a value argument' },
  );
  await assert.rejects(
    client.call('checkForBackgroundJarUpdates', 'uuid', versions, 4, 'not-a-function', () => {}),
    { message: 'checkForBackgroundJarUpdates: argument 3 must be the progress data callback' },
  );
  await assert.rejects(
    client.call('checkForBackgroundJarUpdates', 'uuid', versions, 4, onData, null),
    { message: 'checkForBackgroundJarUpdates: argument 4 must be the per-version completion codes callback' },
  );

  // Failed validation must not start any state walk.
  assert.equal(client.messages.filter((message) => message.type === 'native_error').length, 9);
  assert.equal(client.messages.filter((message) => message.type === 'native_callback').length, 0);
});

test('loadNativeModule honors WING_NATIVE_MODULE_PATH and native functions override JS stubs', async () => {
  assert.deepEqual(loadNativeModule(undefined), {});
  const missing = loadNativeModule('/nonexistent/launcher.node');
  assert.ok(missing.error instanceof Error);

  const fixturePath = path.join(__dirname, 'fixtures', 'fake-launcher-node.js');
  const loaded = loadNativeModule(fixturePath);
  assert.ok(loaded.module);

  const registry = createRegistry();
  augmentRegistryWithNativeModule(registry, loaded.module as Record<string, unknown>);
  const client = new CapturingClient(registry);
  assert.equal(await client.call('suicide'), 'native-suicide');
  assert.deepEqual(client.messages[0], { type: 'native_result', callbackId: 1, result: 'native-suicide' });
});

test('forked entry reports the JS-host load message and answers RPC over real IPC', async (t) => {
  const entry = path.join(__dirname, '..', 'src', 'child.js');
  const child = fork(entry, [], { stdio: ['inherit', 'inherit', 'inherit', 'ipc'] });
  t.after(() => child.kill());

  const [loadMessage] = (await once(child, 'message')) as NativeReply[];
  assert.deepEqual(loadMessage, { type: 'node_child_process_load', status: 'loaded' });

  const rpcReply = await new Promise<NativeReply>((resolve) => {
    child.once('message', (message: NativeReply) => resolve(message));
    child.send({ functionName: 'suicide', args: [], callbackId: 1, functionsToSend: [] });
  });
  assert.deepEqual(rpcReply, { type: 'native_error', callbackId: 1, error: 'not reconstructed: suicide' });
});

test('forked entry still loads when WING_NATIVE_MODULE_PATH is missing', async (t) => {
  const entry = path.join(__dirname, '..', 'src', 'child.js');
  const child = fork(entry, [], {
    env: { ...process.env, WING_NATIVE_MODULE_PATH: '/nonexistent/launcher.node' },
    stdio: ['inherit', 'inherit', 'inherit', 'ipc'],
  });
  t.after(() => child.kill());

  const [loadMessage] = (await once(child, 'message')) as NativeReply[];
  assert.deepEqual(loadMessage, { type: 'node_child_process_load', status: 'loaded' });
});
