/**
 * Quick-launch multiplayer server slots and the servers.dat import flow,
 * recovered from the 4.5.12 bundle (app/static/js/main.a563641a.js module
 * 53813, declared at offset 1959659).
 *
 * Recovered constants: 10 server slots (w), 3 singleplayer world slots (k)
 * and a 6e4 ms retry delay (C). Exports Ay (the component) / Io (w).
 *
 * Flow (recovered call order):
 * - load() = recovered G(): QuickLaunchService.getItems({jwt}) —
 *   - payload.err === "User not logged in" with a jwt present:
 *     setTimeout(load, 6e4) retry;
 *   - payload.error -> errorMessage(payload.error);
 *   - payload.success with zero items: when launcherApp is available,
 *     invoke("get-server-list-file", jsonStorage.get("client_mc_path")
 *     || await invokeLaunchAppMethod("getMinecraftDir") || "") and register
 *     the server-list-received / server-list-error handlers; otherwise
 *     seedDefaults() (the recovered X(), getDefaultItems + addItem per
 *     default server, then getItems refresh);
 *   - payload.success with items: update each slot by position
 *     (updateSlot(position, server_ip, server_name, mc_version,
 *     icon_texture || "", default_server)); missing positions log
 *     "Could not find server by position when importing servers. serverItem: ".
 * - handleReceived (server-list-received): the main process parses
 *   servers.dat (NBT) and replies with the nested shape
 *   payload.value.servers.value.value (array of {ip:{value}, name:{value}}).
 *   The first 10 servers go through addItem({jwt:{jwt, microsoft_jwt},
 *   item:{server_ip, server_name, mc_version, position}}); per-add success
 *   surfaces icon errors except "ALREADY_EXISTS", records the item
 *   (imported_server: true), emits the recovered LAUNCHER_QUICK_LAUNCH_ADD
 *   analytics event and, once every add resolved, refreshes the slots with
 *   imported_server: true / default_server: false. Per-add errors show
 *   "There was an error reaching the quick launch service to add servers
 *   from your servers.dat file." and the catch logs "Quick launch error
 *   when importing servers from servers.dat file".
 * - handleError (server-list-error): truthy errors become
 *   `Error while loading in multiplayer servers: ${e}` and fall back to
 *   seedDefaults().
 * - An errorMessage drives the recovered quick-launch-error-modal
 *   (showModal/hideModal effect on the error state).
 *
 * gRPC transport: the original renderer calls i.BL.grpc.quicklaunch.
 * QuickLaunchService.{getItems,getDefaultItems,addItem} directly; the
 * reconstruction routes the same service/method/payload triples through the
 * streams surface (bridge.streamsRequest, send-streams-request). The client
 * is injectable so tests drive the controller offline.
 *
 * Not reconstructed here (adjacent surfaces of the same module, kept as
 * named gaps): the singleplayer world slots (get-single-player-list-file /
 * set-single-player-worlds-json), the slot launch handlers and the banner
 * carousel. The React presentation (ui-kit 82998) remains a documented gap;
 * the DOM below mirrors the recovered state transitions with plain nodes.
 */
import { createBridge } from './bridge.js';

/**
 * Final mc_version fallback of the servers.dat import
 * (jsonStorage.get("mcVersion") || selector || 56492 j, offset 1964083):
 * module 56492 is `n.d(t,{j:()=>r});const r="1.8.9"`.
 */
export const DEFAULT_MC_VERSION = '1.8.9';

export const SERVER_SLOT_COUNT = 10; // recovered w
export const WORLD_SLOT_COUNT = 3; // recovered k (singleplayer; flow unrecovered)
export const ITEMS_RETRY_MS = 6e4; // recovered C

export const SERVER_LIST_STRINGS = {
  userNotLoggedIn: 'User not logged in',
  itemsError:
    'Unknown Error getting quick launch servers from our backend. Our service may be down.',
  addDefaultError: 'Unknown Error adding quick launch default server',
  defaultsError: 'Unknown Error getting Default Quick Launch Servers',
  importAddError:
    'There was an error reaching the quick launch service to add servers from your servers.dat file.',
  checkError:
    'There was an error reaching the quick launch service to check your quick launch servers.',
  importPositionError: 'Could not find server by position when importing servers.',
  itemsPositionError: 'Could not find server by position when importing servers. serverItem: ',
  updatePositionError: 'Could not update quick launch item because that position does not exist in list. serverItem: ',
  serverListErrorPrefix: 'Error while loading in multiplayer servers: ',
  iconServiceError: 'Icon Service Error: ',
  alreadyExists: 'ALREADY_EXISTS',
};

export const SERVER_LIST_LOG_MESSAGES = {
  importCatch: 'Quick launch error when importing servers from servers.dat file',
  seedAddCatch: 'Quick launch error adding default servers from backend',
  seedRefreshCatch: 'Quick launch error getting default quick launch items from backend.',
  seedDefaultsCatchTemplate: 'Quick launch default servers from backend. Error: ',
  loadCatch: 'Quick launch error adding servers after update',
};

export const MIXPANEL_QUICK_LAUNCH_ADD = 'LAUNCHER_QUICK_LAUNCH_ADD';

/** Recovered initial slot shape (Array(w).fill(null).map((e,t)=>({...}))). */
export const createInitialServerSlots = () =>
  Array(SERVER_SLOT_COUNT)
    .fill(null)
    .map((e, t) => ({ server_ip: '', server_name: '', mc_version: '', position: t, icon_texture: '' }));

/**
 * Default gRPC adapter: the original renderer calls i.BL.grpc.quicklaunch.
 * QuickLaunchService.<method> directly; the reconstruction maps the same
 * service/method/payload triples onto the streams surface
 * (bridge.streamsRequest -> send-streams-request).
 */
export const createStreamsQuicklaunchClient = (bridge) => ({
  getItems: (payload) => bridge.streamsRequest('quicklaunch.QuickLaunchService', 'getItems', payload),
  getDefaultItems: (payload) => bridge.streamsRequest('quicklaunch.QuickLaunchService', 'getDefaultItems', payload),
  addItem: (payload) => bridge.streamsRequest('quicklaunch.QuickLaunchService', 'addItem', payload),
});

/**
 * Controller for the recovered 53813 component. quicklaunch is the gRPC
 * client ({getItems, getDefaultItems, addItem}, each taking the payload and
 * resolving {payload}); jwt/microsoftJwt mirror the recovered core
 * selectors. scheduleTimer exists for tests (the recovered retry is
 * setTimeout(G, C)).
 */
export const createServerListController = ({
  bridge,
  quicklaunch,
  storage,
  jwt = '',
  microsoftJwt = '',
  selectedMcVersion = '',
  defaultMcVersion = DEFAULT_MC_VERSION,
  logger = { error: () => {}, silly: () => {} },
  onMixpanel = () => {},
  scheduleTimer = (fn, ms) => setTimeout(fn, ms),
}) => {
  let slots = createInitialServerSlots();
  let loading = true;
  let errorMessage = '';
  const listeners = new Set();
  const emit = () => listeners.forEach((listener) => listener(getState()));
  const getState = () => ({ slots, loading, errorMessage });

  const setLoading = (value) => {
    loading = value;
    emit();
  };

  const setError = (message) => {
    errorMessage = message;
    emit();
  };

  // Recovered Y(position, ip, name, version, texture, default_server,
  // imported_server): with a truthy texture the map writes icon_texture,
  // otherwise the slot keeps its existing texture; both branches write
  // default_server: a || !1 and imported_server: i || !1.
  const updateSlot = (position, serverIp, serverName, mcVersion, iconTexture, defaultServer, importedServer) => {
    slots = slots.map((slot) =>
      slot.position === position
        ? iconTexture
          ? { ...slot, server_name: serverName, server_ip: serverIp, mc_version: mcVersion, icon_texture: iconTexture, default_server: defaultServer || false, imported_server: importedServer || false }
          : { ...slot, server_name: serverName, server_ip: serverIp, mc_version: mcVersion, default_server: defaultServer || false, imported_server: importedServer || false }
        : slot,
    );
    emit();
  };

  const mcVersionForImport = () => storage.get('mcVersion') || selectedMcVersion || defaultMcVersion;

  const buildMixpanelEvent = (mcVersion, serverIp, standard) =>
    JSON.stringify({
      domain: 'Launcher',
      timestamp_web_event: Date.now(),
      Screen_Width: typeof window !== 'undefined' ? window.innerWidth : 0,
      Screen_Height: typeof window !== 'undefined' ? window.innerHeight : 0,
      launch_type: 'server',
      $mcVersion: mcVersion,
      $server_type: standard ? 'standard' : 'custom',
      $serverIP: serverIp,
    });

  // Recovered X(): seed default servers when the account has none yet.
  const seedDefaults = () => {
    if (loading) setLoading(false);
    return quicklaunch
      .getDefaultItems({ jwt: jwt || microsoftJwt })
      .then((result) => {
        if (result.payload && result.payload.error) {
          setError(result.payload.error);
          return;
        }
        if (result.payload && result.payload.success) {
          if (result.payload.items) {
            let added = 0;
            result.payload.items.forEach((item, position) => {
              quicklaunch
                .addItem({ jwt: { jwt, microsoft_jwt: microsoftJwt }, item: { server_ip: item.server_ip, server_name: item.server_name, mc_version: item.mc_version, position } })
                .then((addResult) => {
                  if (addResult.payload && addResult.payload.error) {
                    setError(addResult.payload.error);
                  } else if (addResult.payload && addResult.payload.success) {
                    if (addResult.payload.icon_error && logger) {
                      logger.error(SERVER_LIST_STRINGS.iconServiceError, addResult.payload.icon_error);
                    }
                    onMixpanel(
                      MIXPANEL_QUICK_LAUNCH_ADD,
                      buildMixpanelEvent(item.mc_version, item.server_ip, Boolean(item.default_server)),
                    );
                    added += 1;
                    if (added === result.payload.items.length) {
                      quicklaunch
                        .getItems({ jwt: jwt || microsoftJwt })
                        .then((refreshed) => {
                          if (refreshed.payload && refreshed.payload.error) {
                            setError(refreshed.payload.error);
                          } else if (refreshed.payload && refreshed.payload.success) {
                            const snapshot = slots;
                            setLoading(false);
                            refreshed.payload.items.forEach((entry) => {
                              const at = snapshot.findIndex((slot) => slot.position === entry.position);
                              if (at !== -1) {
                                updateSlot(entry.position, entry.server_ip, entry.server_name, entry.mc_version, entry.icon_texture || '', true);
                              } else {
                                logger.error(SERVER_LIST_STRINGS.updatePositionError, entry);
                              }
                            });
                          } else {
                            setError(SERVER_LIST_STRINGS.itemsError);
                          }
                        })
                        .catch(() => logger.error(SERVER_LIST_LOG_MESSAGES.seedRefreshCatch));
                    }
                  } else {
                    setError(SERVER_LIST_STRINGS.addDefaultError);
                  }
                })
                .catch(() => logger.error(SERVER_LIST_LOG_MESSAGES.seedAddCatch));
            });
          }
        } else {
          setError(SERVER_LIST_STRINGS.defaultsError);
        }
      })
      .catch((error) => logger.error(`${SERVER_LIST_LOG_MESSAGES.seedDefaultsCatchTemplate}${error}`));
  };

  // server-list-received handler: the nested NBT unwrap
  // o.value.servers.value.value, first 10 servers added by position.
  const handleReceived = (raw) => {
    const payload = typeof raw === 'string' ? JSON.parse(raw) : raw;
    const servers = payload && payload.value && payload.value.servers && payload.value.servers.value && payload.value.servers.value.value;
    if (!servers) {
      seedDefaults();
      return;
    }
    setLoading(false);
    const imported = [];
    let done = 0;
    servers.slice(0, SERVER_SLOT_COUNT).forEach((server, position) => {
      quicklaunch
        .addItem({
          jwt: { jwt, microsoft_jwt: microsoftJwt },
          item: { server_ip: server.ip.value, server_name: server.name.value, mc_version: mcVersionForImport(), position },
        })
        .then((addResult) => {
          if (addResult.payload && addResult.payload.error) {
            setError(addResult.payload.error);
            return;
          }
          if (addResult.payload && addResult.payload.success) {
            if (addResult.payload.icon_error && addResult.payload.icon_error !== SERVER_LIST_STRINGS.alreadyExists) {
              setError(addResult.payload.icon_error);
            }
            imported.push({
              server_ip: server.ip.value,
              server_name: server.name.value,
              mc_version: mcVersionForImport(),
              icon_texture: addResult.payload.icon_texture || '',
              position,
              imported_server: true,
            });
            onMixpanel(
              MIXPANEL_QUICK_LAUNCH_ADD,
              buildMixpanelEvent(mcVersionForImport(), server.ip.value, Boolean(addResult.payload.default_server)),
            );
            done += 1;
            if (done === imported.length) {
              imported.forEach((entry) => {
                const at = slots.findIndex((slot) => slot.position === entry.position);
                if (at !== -1) {
                  updateSlot(entry.position, entry.server_ip, entry.server_name, entry.mc_version, entry.icon_texture || '', false, true);
                } else {
                  setError(SERVER_LIST_STRINGS.importPositionError);
                }
              });
            }
          } else {
            setError(SERVER_LIST_STRINGS.importAddError);
          }
        })
        .catch(() => logger.error(SERVER_LIST_LOG_MESSAGES.importCatch));
    });
  };

  const handleError = (message) => {
    if (message) {
      setError(`${SERVER_LIST_STRINGS.serverListErrorPrefix}${message}`);
      seedDefaults();
    }
  };

  // servers.dat import: get-server-list-file + the two receives (the
  // recovered W.current/q.current registrations). Returns the unsubs.
  const importFromServersDat = () => {
    const mcPath = storage.get('client_mc_path');
    return Promise.resolve(
      mcPath || bridge.invokeLaunchAppMethod('getMinecraftDir') || '',
    ).then((path) => {
      bridge.invoke('get-server-list-file', path || '');
      const unsubReceived = bridge.receive('server-list-received', (payload) => handleReceived(payload));
      const unsubError = bridge.receive('server-list-error', (message) => handleError(message));
      return () => {
        unsubReceived();
        unsubError();
      };
    });
  };

  // Recovered G(): getItems with the unbounded "User not logged in" retry
  // (setTimeout(G, C), 6e4 ms — the bundle has no retry cap).
  const load = () => {
    return quicklaunch
      .getItems({ jwt: jwt || microsoftJwt })
      .then((result) => {
        if (result.payload && result.payload.err === SERVER_LIST_STRINGS.userNotLoggedIn && (jwt || microsoftJwt)) {
          scheduleTimer(() => load(), ITEMS_RETRY_MS);
          return;
        }
        if (result.payload && result.payload.error) {
          setError(result.payload.error);
          return;
        }
        if (result.payload && result.payload.success) {
          const items = result.payload.items;
          if (items && items.length === 0) {
            if (bridge.available()) {
              importFromServersDat();
            } else {
              seedDefaults();
            }
            return;
          }
          items.forEach((entry) => {
            const at = slots.findIndex((slot) => slot.position === entry.position);
            if (at !== -1) {
              updateSlot(entry.position, entry.server_ip, entry.server_name, entry.mc_version, entry.icon_texture || '', entry.default_server);
            } else {
              logger.error(SERVER_LIST_STRINGS.itemsPositionError, entry);
            }
          });
          setLoading(false);
        } else {
          setError(SERVER_LIST_STRINGS.checkError);
          logger.error('QuickLaunchService.getItems gave success false without an error message (could be no uuid)');
        }
      })
      .catch(() => logger.error(SERVER_LIST_LOG_MESSAGES.loadCatch));
  };

  // Recovered K(): slot reorder on drop (multiplayer tab only, distinct
  // positions); the swap writes the two positions back into the array.
  const swapSlots = (sourcePosition, targetPosition) => {
    if (sourcePosition === targetPosition) return;
    const next = [...slots];
    const from = next.findIndex((slot) => slot.position === sourcePosition);
    const to = next.findIndex((slot) => slot.position === targetPosition);
    if (from === -1 || to === -1) return;
    const moved = next[from].position;
    next[from].position = next[to].position;
    next[to].position = moved;
    slots = next;
    emit();
  };

  return {
    load,
    handleReceived,
    handleError,
    seedDefaults,
    swapSlots,
    subscribe: (listener) => {
      listeners.add(listener);
      listener(getState());
      return () => listeners.delete(listener);
    },
    getState,
  };
};

/**
 * Plain-DOM rendering of the quick-launch slot grid plus the
 * quick-launch-error-modal. Drag reorder mirrors the recovered K handler
 * (dataTransfer sourcePosition -> position swap).
 */
export const mountServerListSection = (root, controller) => {
  const container = document.createElement('div');
  container.className = 'quick-launch-container';

  const slots = [];
  for (let position = 0; position < SERVER_SLOT_COUNT; position += 1) {
    const slot = document.createElement('div');
    slot.className = 'quick-launch-slot';
    slot.dataset.position = String(position);
    slot.draggable = true;
    slot.addEventListener('dragstart', (event) => event.dataTransfer.setData('sourcePosition', slot.dataset.position));
    slot.addEventListener('dragover', (event) => event.preventDefault());
    slot.addEventListener('drop', (event) => {
      const source = Number(event.dataTransfer.getData('sourcePosition'));
      const target = Number(slot.dataset.position);
      controller.swapSlots(source, target);
    });
    slots.push(slot);
  }

  const render = ({ slots: current }) => {
    current.forEach((entry, index) => {
      const slot = slots[index];
      slot.textContent = entry.server_name
        ? `${entry.server_name} (${entry.server_ip || entry.mc_version})${entry.imported_server ? ' [imported]' : ''}`
        : `Slot ${entry.position}`;
      slot.classList.toggle('filled', Boolean(entry.server_name));
    });
    container.replaceChildren(...slots);
  };

  const errorModal = document.createElement('div');
  errorModal.className = 'modal-overlay hidden';
  errorModal.id = 'quickLaunchErrorModal';
  const panel = document.createElement('div');
  panel.className = 'modal-panel';
  const errorLine = document.createElement('p');
  errorLine.className = 'modal-alert';
  panel.appendChild(errorLine);
  errorModal.appendChild(panel);
  root.appendChild(errorModal);

  const renderError = ({ errorMessage: message }) => {
    errorLine.textContent = message || '';
    errorModal.classList.toggle('hidden', !message);
  };

  const unsubscribe = controller.subscribe((state) => {
    render(state);
    renderError(state);
  });
  root.appendChild(container);
  return { unsubscribe, errorModal, render };
};

/**
 * Wire the recovered mount effect into the app window: the controller loads
 * when a jwt is available ((t || n) && (G(), E(!1)) in 53813) and cleans up
 * its server-list receives on unsubscribe. The reconstruction supplies the
 * jwt through the options; the auth store carrying the real values is not
 * reconstructed yet, so load() runs once with the supplied options.
 */
export const connectServerList = (root, { bridge = createBridge(), quicklaunch, storage, jwt, microsoftJwt, onMixpanel } = {}) => {
  if (!bridge.available()) return () => {};
  if (!storage) throw new Error('connectServerList requires the jsonStorage client');
  const controller = createServerListController({
    bridge,
    quicklaunch: quicklaunch || createStreamsQuicklaunchClient(bridge),
    storage,
    jwt,
    microsoftJwt,
    onMixpanel,
  });
  const view = mountServerListSection(root, controller);
  if (jwt || microsoftJwt) controller.load();
  return () => {
    view.unsubscribe();
  };
};
