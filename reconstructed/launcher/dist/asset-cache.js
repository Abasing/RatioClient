"use strict";
// Asset cache webserver (background.js 1731-1754).
//
// The original main process runs a small express server with exactly ONE
// route: GET /assets/:asset_id proxies
// https://assets.badlion.net/client/launcher_cache/<asset_id> through
// express-asset-file-cache-middleware (LRU file cache capped at 128 MiB)
// and answers with the buffered bytes. The windows never load from this
// server — app.html / updater.html / chat.html all use loadFile
// (background.js 897 / 1769 / 2349) — it exists only for renderer asset
// requests. The whole setup sits inside whenReady between the `--login`
// check (1724-1729) and the puny-monitor shrink (1755-1761).
//
// Dependencies are the versions shipped in the 4.5.12 asar:
// node_modules/express/package.json -> 4.20.0,
// node_modules/express-asset-file-cache-middleware/package.json -> 1.3.0
// (which resolves node-fetch 2.7.0 and get-folder-size 2.0.1, matching the
// shipped tree).
var __importDefault = (this && this.__importDefault) || function (mod) {
    return (mod && mod.__esModule) ? mod : { "default": mod };
};
Object.defineProperty(exports, "__esModule", { value: true });
exports.startAssetCacheServer = exports.createAssetCacheApp = exports.ASSET_CACHE_PORT = void 0;
const express_1 = __importDefault(require("express"));
const path_1 = require("path");
const express_asset_file_cache_middleware_1 = __importDefault(require("express-asset-file-cache-middleware"));
// background.js:840 `const PORT = 6465` — the asset server listens on
// PORT + 1 (1747).
exports.ASSET_CACHE_PORT = 6466;
// The cache directory is `<appData>/Badlion Client/tmp` (1738). The shipped
// middleware buckets entries as cacheDir/<bucket1>/<bucket2>/<sha256>/
// <base64("contentType:contentLength")>; eviction sweeps the tree by atime.
const createAssetCacheApp = (options) => {
    const app = (0, express_1.default)();
    app.get('/assets/:asset_id', async (req, res, next) => {
        res.locals.fetchUrl = `https://assets.badlion.net/client/launcher_cache/${req.params.asset_id}`;
        next();
    }, (0, express_asset_file_cache_middleware_1.default)({
        cacheDir: (0, path_1.join)(options.appDataPath, '/Badlion Client/tmp'),
        maxSize: 128 * 1024 * 1024,
    }), (req, res) => {
        res.set({
            'Content-Type': res.locals.contentType,
            'Content-Length': res.locals.contentLength,
        });
        res.end(res.locals.buffer, 'binary');
    });
    return app;
};
exports.createAssetCacheApp = createAssetCacheApp;
// background.js 1731-1753: the setup is wrapped in a try/catch; a listen
// failure logs the same message through the listen 'error' event. The
// success log fires right after listen() is initiated, exactly like the
// bundle (1748-1750).
const startAssetCacheServer = (options, logger) => {
    try {
        const app = (0, exports.createAssetCacheApp)(options);
        const server = app
            .listen(exports.ASSET_CACHE_PORT)
            .on('error', (err) => {
            logger.error('local express server failed to startup', err);
        });
        logger.info('local express server setup');
        return { close: () => server.close() };
    }
    catch (e) {
        logger.error('local express server failed to startup', e);
        return { close: () => undefined };
    }
};
exports.startAssetCacheServer = startAssetCacheServer;
//# sourceMappingURL=asset-cache.js.map