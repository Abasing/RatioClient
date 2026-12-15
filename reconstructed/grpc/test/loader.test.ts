// Verifies that every recovered .proto file parses and that the priority
// services expose the recovered RPC surface.

import test from 'node:test';
import assert from 'node:assert/strict';
import { loadProtoRegistry } from '../src/loader';

const registry = loadProtoRegistry();

test('all 18 recovered proto files parse', () => {
  assert.equal(registry.results.length, 18);
  assert.equal(registry.parsedCount, 18);
  assert.deepEqual(registry.failures, []);
});

test('recovered packages are preserved per file', () => {
  const packages = new Map(registry.results.map((r) => [r.file, r.package]));
  // modprofiles.proto declares package modprofileservice, not "modprofiles".
  assert.equal(packages.get('modprofiles.proto'), 'modprofileservice');
  // register.proto declares package registering.
  assert.equal(packages.get('register.proto'), 'registering');
  // store.proto declares package store and defines two services.
  assert.equal(packages.get('store.proto'), 'store');
  assert.equal(packages.get('versionservice.proto'), 'versionservice');
});

test('priority services expose the recovered RPC surface', () => {
  const expectedMethodCounts: Record<string, number> = {
    'versionservice.MinecraftPatcherService': 10,
    'mcauth.MinecraftAuth': 2,
    'servermapping.ServerMappingService': 1,
    'clientservice.ClientService': 4,
    'clientcommunicatorstream.CommunicatorService': 2,
    'auth.Auth': 2,
    'menuservice.MenuService': 1,
  };
  for (const [fullName, count] of Object.entries(expectedMethodCounts)) {
    const service = registry.lookupService(fullName);
    assert.equal(Object.keys(service.methods).length, count, fullName);
  }
});

test('every recovered file resolves as a service definition set', () => {
  // The remaining files (not priority for this lane) must still resolve.
  for (const fullName of [
    'cosmetics.CosmeticsService',
    'crashreporter.CrashService',
    'datapackservice.DataPackService',
    'gberrytest.GberryTestService',
    'hypixel.HypixelService',
    'modprofileservice.ModProfilesService',
    'playertracker.PlayerTracker',
    'registering.Register',
    'resourcepacks.ResourcePacksService',
    'store.Products',
    'store.Ranks',
    'streams.StreamService',
  ]) {
    const service = registry.lookupService(fullName);
    assert.ok(Object.keys(service.methods).length >= 1, fullName);
  }
});
