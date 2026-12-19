"use strict";
// Version manifest parsing and available-version selection, recovered from
// the 4.5.12 renderer bundle (app/static/js/main.a563641a.js).
//
// The manifest request itself never leaves launcher.node: no JS bundle fetches
// or caches the raw manifest. The renderer receives the finished list through
// getAvailableVersions (a versionservice gRPC GetMinecraftClientVersionsRequest
// on the native side, see src/native-bridge.ts) and caches only user-derived
// state (recently used versions, selected version). This module reconstructs
// the renderer-visible parse/selection/cache logic with the exact literal
// constants.
//
// Evidence (module + offset in main.a563641a.js):
// - module 34380 (offset 1994630): getAvailableVersions callback parses
//   JSON and reads `.versions`; each entry carries {version, buildType,
//   latest, displayName}; build types TEST/TEST3 need isTester, INSIDER/
//   INSIDER3 need isInsider, PRODUCTION/PRODUCTION3/PRODUCTION4 are public;
//   list is deduplicated by version string; the last entry with latest=true
//   wins; legacy versions render with an "(legacy)" label
// - module 56492 (offset 2036515): default Minecraft version "1.8.9"
// - module 10194 (offset 1826985): blcVersionNumber enum {BLC2:2, BLC3:3,
//   BLC4:4}; the standard launch path hardcodes BLC4
// - module 65094 S (offset 12571): background patch selection — versions
//   launched within the last 30 days (2592e6 ms) excluding the "snapshots"
//   pseudo-key, plus every letter version when "snapshots" was recently used
// - module ~1669774 (offset 1669774): recently-used touch — letter versions
//   are grouped under the single "snapshots" key; totalTimePlayed accumulates
//   in seconds at 2-decimal precision
// - module 34380 prune loop: recently-used keys missing from the response
//   (except "snapshots") are deleted; the storage write only happens when
//   something was actually removed
Object.defineProperty(exports, "__esModule", { value: true });
exports.selectBackgroundPatchTargets = exports.touchRecentlyUsedVersion = exports.pruneRecentlyUsedVersions = exports.selectVisibleVersions = exports.isSnapshotVersion = exports.parseAvailableVersionsResponse = exports.RECENT_USE_WINDOW_MS = exports.SNAPSHOT_KEY = exports.LEGACY_VERSION_PATTERN = exports.DEFAULT_BLC_VERSION_NUMBER = exports.BLC_VERSION_NUMBER = exports.DEFAULT_MINECRAFT_VERSION = void 0;
exports.DEFAULT_MINECRAFT_VERSION = '1.8.9';
exports.BLC_VERSION_NUMBER = {
    BLC2: 2,
    BLC3: 3,
    BLC4: 4,
};
// Standard launch path: launcherApp blcVersionNumber defaults to BLC4
// (module 34380 launch wrapper `l=f.Q.BLC4`, offset ~1652755; module 73952
// falls back to a.Q.BLC4 when the launch payload omits it).
exports.DEFAULT_BLC_VERSION_NUMBER = exports.BLC_VERSION_NUMBER.BLC4;
// Versions rendered as "{version} (legacy)" in the version dropdown
// (module 34380).
exports.LEGACY_VERSION_PATTERN = /^(1.7.10|1.14.4|1.15.2|1.16.4|1.20.2|1.20.6|1.19.2|1.20)$/;
// Pseudo-key under which letter (snapshot) versions are grouped in
// recently_used_versions (modules 65094 and ~1669774).
exports.SNAPSHOT_KEY = 'snapshots';
// Background patching window: versions launched within the last 30 days are
// kept up to date (module 65094 S: `Date.now()-t<=2592e6`).
exports.RECENT_USE_WINDOW_MS = 2592e6;
// Mirrors `JSON.parse(e).versions` in the getAvailableVersions callback.
// Invalid JSON throws exactly like JSON.parse; a response without a versions
// array yields [] (the original dispatched undefined into the store).
function parseAvailableVersionsResponse(raw) {
    const parsed = JSON.parse(raw);
    return parsed.versions ?? [];
}
exports.parseAvailableVersionsResponse = parseAvailableVersionsResponse;
// Letter versions are treated as snapshots throughout the bundle
// (`/[a-zA-Z]/.test(version)`, modules 65094 and ~1669774).
function isSnapshotVersion(version) {
    return /[a-zA-Z]/.test(version);
}
exports.isSnapshotVersion = isSnapshotVersion;
function buildTypeVisible(buildType, access) {
    if (buildType === 'TEST' || buildType === 'TEST3')
        return access.isTester;
    if (buildType === 'INSIDER' || buildType === 'INSIDER3')
        return access.isInsider;
    return buildType === 'PRODUCTION' || buildType === 'PRODUCTION3' || buildType === 'PRODUCTION4';
}
function selectVisibleVersions(entries, access) {
    const versions = [];
    let latest = '';
    for (const entry of entries) {
        if (!entry.version || !buildTypeVisible(entry.buildType, access))
            continue;
        if (!versions.includes(entry.version))
            versions.push(entry.version);
        if (entry.latest === true)
            latest = entry.version;
    }
    return { versions, latest };
}
exports.selectVisibleVersions = selectVisibleVersions;
// Prune loop (module 34380): keys that are not in the response and are not
// "snapshots" are removed. Returns null when nothing changed (the original
// only writes back after at least one deletion).
function pruneRecentlyUsedVersions(recent, entries) {
    const available = entries.map((entry) => entry.version);
    const keys = Object.keys(recent);
    if (keys.length === 0)
        return null;
    const pruned = {};
    let changed = false;
    for (const key of keys) {
        if (available.includes(key) || key === exports.SNAPSHOT_KEY) {
            pruned[key] = recent[key];
        }
        else {
            changed = true;
        }
    }
    return changed ? pruned : null;
}
exports.pruneRecentlyUsedVersions = pruneRecentlyUsedVersions;
// Recently-used touch (module ~1669774): launching updates lastTimeLaunched
// (creating the entry with totalTimePlayed 0 when absent); stopping adds the
// elapsed seconds (2-decimal precision) to totalTimePlayed.
function touchRecentlyUsedVersion(recent, version, launching, now) {
    const key = isSnapshotVersion(version) ? exports.SNAPSHOT_KEY : version;
    const next = { ...recent };
    const existing = next[key];
    if (launching) {
        if (existing) {
            next[key] = { ...existing, lastTimeLaunched: now };
        }
        else {
            next[key] = { lastTimeLaunched: now, totalTimePlayed: 0 };
        }
    }
    else if (existing) {
        const elapsedSeconds = parseFloat(((now - existing.lastTimeLaunched) / 1000).toFixed(2));
        next[key] = { ...existing, totalTimePlayed: existing.totalTimePlayed + elapsedSeconds };
    }
    return next;
}
exports.touchRecentlyUsedVersion = touchRecentlyUsedVersion;
// Background patch selection (module 65094 S): every recently used version
// launched within the last 30 days (excluding "snapshots"), plus every letter
// version from the response when "snapshots" is in the recently used record.
function selectBackgroundPatchTargets(recent, entries, builds, now) {
    const letterVersions = entries
        .map((entry) => entry.version)
        .filter((version) => isSnapshotVersion(version));
    const targets = Object.keys(recent)
        .filter((key) => now - recent[key].lastTimeLaunched <= exports.RECENT_USE_WINDOW_MS && key !== exports.SNAPSHOT_KEY)
        .map((key) => ({ mcVersion: key, ...builds }));
    if (letterVersions.length > 0 && exports.SNAPSHOT_KEY in recent) {
        for (const version of letterVersions) {
            targets.push({ mcVersion: version, ...builds });
        }
    }
    return targets;
}
exports.selectBackgroundPatchTargets = selectBackgroundPatchTargets;
//# sourceMappingURL=version-manifest.js.map