"use strict";
Object.defineProperty(exports, "__esModule", { value: true });
exports.AUTO_INSTALL_ON_APP_QUIT = exports.AUTO_DOWNLOAD = exports.ORIGINAL_UPDATE_FEED_URL = exports.UPDATE_CHANNEL = exports.UPDATE_FEED_URL = void 0;
// Update feed configuration for the reconstructed launcher.
//
// The original 4.5.12 app-update.yml pointed electron-updater at:
//   https://client-updates.badlion.net/moonsworth  (channel: latest)
// That live feed currently serves 4.5.13 and would replace the 4.5.12
// reference installation. See reconnaissance/NETWORK.md for the verified
// protocol and the developer's warning.
//
// The reconstruction defaults to an inert controlled endpoint so a 4.5.12
// baseline stays reproducible. The check fails with an error event, which the
// original launcher treats as non-fatal.
exports.UPDATE_FEED_URL = 'https://example.com/';
exports.UPDATE_CHANNEL = 'latest';
exports.ORIGINAL_UPDATE_FEED_URL = 'https://client-updates.badlion.net/moonsworth';
exports.AUTO_DOWNLOAD = false;
exports.AUTO_INSTALL_ON_APP_QUIT = false;
//# sourceMappingURL=updater-config.js.map