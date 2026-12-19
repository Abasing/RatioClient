"use strict";
// Verifies that every recovered .proto file parses and that the priority
// services expose the recovered RPC surface.
var __importDefault = (this && this.__importDefault) || function (mod) {
    return (mod && mod.__esModule) ? mod : { "default": mod };
};
Object.defineProperty(exports, "__esModule", { value: true });
const node_test_1 = __importDefault(require("node:test"));
const strict_1 = __importDefault(require("node:assert/strict"));
const loader_1 = require("../src/loader");
const registry = (0, loader_1.loadProtoRegistry)();
(0, node_test_1.default)('all 18 recovered proto files parse', () => {
    strict_1.default.equal(registry.results.length, 18);
    strict_1.default.equal(registry.parsedCount, 18);
    strict_1.default.deepEqual(registry.failures, []);
});
(0, node_test_1.default)('recovered packages are preserved per file', () => {
    const packages = new Map(registry.results.map((r) => [r.file, r.package]));
    // modprofiles.proto declares package modprofileservice, not "modprofiles".
    strict_1.default.equal(packages.get('modprofiles.proto'), 'modprofileservice');
    // register.proto declares package registering.
    strict_1.default.equal(packages.get('register.proto'), 'registering');
    // store.proto declares package store and defines two services.
    strict_1.default.equal(packages.get('store.proto'), 'store');
    strict_1.default.equal(packages.get('versionservice.proto'), 'versionservice');
});
(0, node_test_1.default)('all 19 recovered services expose the recovered RPC surface', () => {
    const expectedMethodCounts = {
        'versionservice.MinecraftPatcherService': 10,
        'mcauth.MinecraftAuth': 2,
        'servermapping.ServerMappingService': 1,
        'clientservice.ClientService': 4,
        'clientcommunicatorstream.CommunicatorService': 2,
        'auth.Auth': 2,
        'menuservice.MenuService': 1,
        'cosmetics.CosmeticsService': 9,
        'crashreporter.CrashService': 1,
        'datapackservice.DataPackService': 2,
        'gberrytest.GberryTestService': 1,
        'hypixel.HypixelService': 2,
        'modprofileservice.ModProfilesService': 4,
        'playertracker.PlayerTracker': 1,
        'registering.Register': 1,
        'resourcepacks.ResourcePacksService': 1,
        'store.Products': 1,
        'store.Ranks': 1,
        'streams.StreamService': 1,
    };
    strict_1.default.equal(Object.keys(expectedMethodCounts).length, 19);
    for (const [fullName, count] of Object.entries(expectedMethodCounts)) {
        const service = registry.lookupService(fullName);
        strict_1.default.equal(Object.keys(service.methods).length, count, fullName);
    }
});
//# sourceMappingURL=loader.test.js.map