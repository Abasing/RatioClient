"use strict";
// One-shot factory binding every recovered service client to a single Channel.
//
// Consuming lanes (launcher, native-core) get the full 19-service surface
// without wiring codec factories by hand. Service names and client
// constructors come from the per-service modules under src/services; all of
// them follow the same shape: create*Client(rpc, codecs).
var __createBinding = (this && this.__createBinding) || (Object.create ? (function(o, m, k, k2) {
    if (k2 === undefined) k2 = k;
    var desc = Object.getOwnPropertyDescriptor(m, k);
    if (!desc || ("get" in desc ? !m.__esModule : desc.writable || desc.configurable)) {
      desc = { enumerable: true, get: function() { return m[k]; } };
    }
    Object.defineProperty(o, k2, desc);
}) : (function(o, m, k, k2) {
    if (k2 === undefined) k2 = k;
    o[k2] = m[k];
}));
var __setModuleDefault = (this && this.__setModuleDefault) || (Object.create ? (function(o, v) {
    Object.defineProperty(o, "default", { enumerable: true, value: v });
}) : function(o, v) {
    o["default"] = v;
});
var __importStar = (this && this.__importStar) || function (mod) {
    if (mod && mod.__esModule) return mod;
    var result = {};
    if (mod != null) for (var k in mod) if (k !== "default" && Object.prototype.hasOwnProperty.call(mod, k)) __createBinding(result, mod, k);
    __setModuleDefault(result, mod);
    return result;
};
Object.defineProperty(exports, "__esModule", { value: true });
exports.createAllClients = void 0;
const rpc_1 = require("./transport/rpc");
const auth = __importStar(require("./services/auth"));
const clientcommunicatorstream = __importStar(require("./services/clientcommunicatorstream"));
const clientservice = __importStar(require("./services/clientservice"));
const cosmetics = __importStar(require("./services/cosmetics"));
const crashreporter = __importStar(require("./services/crashreporter"));
const datapackservice = __importStar(require("./services/datapackservice"));
const gberrytest = __importStar(require("./services/gberrytest"));
const hypixel = __importStar(require("./services/hypixel"));
const mcauth = __importStar(require("./services/mcauth"));
const menuservice = __importStar(require("./services/menuservice"));
const modprofiles = __importStar(require("./services/modprofiles"));
const playertracker = __importStar(require("./services/playertracker"));
const register = __importStar(require("./services/register"));
const resourcepacks = __importStar(require("./services/resourcepacks"));
const servermapping = __importStar(require("./services/servermapping"));
const store = __importStar(require("./services/store"));
const streams = __importStar(require("./services/streams"));
const versionservice = __importStar(require("./services/versionservice"));
/** Builds every typed client over one shared RpcCaller and registry. */
function createAllClients(channel, registry) {
    const rpc = (0, rpc_1.createRpcCaller)(channel);
    return {
        versionservice: versionservice.createMinecraftPatcherServiceClient(rpc, versionservice.makeVersionserviceCodecs(registry)),
        mcauth: mcauth.createMinecraftAuthClient(rpc, mcauth.makeMcauthCodecs(registry)),
        servermapping: servermapping.createServerMappingServiceClient(rpc, servermapping.makeServermappingCodecs(registry)),
        clientservice: clientservice.createClientServiceClient(rpc, clientservice.makeClientserviceCodecs(registry)),
        clientcommunicatorstream: clientcommunicatorstream.createCommunicatorServiceClient(rpc, clientcommunicatorstream.makeClientcommunicatorstreamCodecs(registry)),
        auth: auth.createAuthClient(rpc, auth.makeAuthCodecs(registry)),
        menuservice: menuservice.createMenuServiceClient(rpc, menuservice.makeMenuserviceCodecs(registry)),
        cosmetics: cosmetics.createCosmeticsServiceClient(rpc, cosmetics.makeCosmeticsCodecs(registry)),
        crashreporter: crashreporter.createCrashServiceClient(rpc, crashreporter.makeCrashreporterCodecs(registry)),
        datapackservice: datapackservice.createDataPackServiceClient(rpc, datapackservice.makeDatapackserviceCodecs(registry)),
        gberrytest: gberrytest.createGberryTestServiceClient(rpc, gberrytest.makeGberrytestCodecs(registry)),
        hypixel: hypixel.createHypixelServiceClient(rpc, hypixel.makeHypixelCodecs(registry)),
        modprofiles: modprofiles.createModProfilesServiceClient(rpc, modprofiles.makeModprofilesCodecs(registry)),
        playertracker: playertracker.createPlayerTrackerClient(rpc, playertracker.makePlayertrackerCodecs(registry)),
        register: register.createRegisterClient(rpc, register.makeRegisteringCodecs(registry)),
        resourcepacks: resourcepacks.createResourcePacksServiceClient(rpc, resourcepacks.makeResourcepacksCodecs(registry)),
        products: store.createProductsClient(rpc, store.makeStoreCodecs(registry)),
        ranks: store.createRanksClient(rpc, store.makeStoreCodecs(registry)),
        streams: streams.createStreamServiceClient(rpc, streams.makeStreamsCodecs(registry)),
    };
}
exports.createAllClients = createAllClients;
//# sourceMappingURL=clients.js.map