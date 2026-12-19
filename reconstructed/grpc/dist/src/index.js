"use strict";
// Wing gRPC protocol layer.
//
// Typed TypeScript access to the recovered Badlion Client 4.5.12 gRPC
// definitions in recovered/proto/*.proto. The recovered .proto files are
// read-only artifacts; everything under reconstructed/grpc is reconstructed
// source over them.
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
var __exportStar = (this && this.__exportStar) || function(m, exports) {
    for (var p in m) if (p !== "default" && !Object.prototype.hasOwnProperty.call(exports, p)) __createBinding(exports, m, p);
};
var __importStar = (this && this.__importStar) || function (mod) {
    if (mod && mod.__esModule) return mod;
    var result = {};
    if (mod != null) for (var k in mod) if (k !== "default" && Object.prototype.hasOwnProperty.call(mod, k)) __createBinding(result, mod, k);
    __setModuleDefault(result, mod);
    return result;
};
Object.defineProperty(exports, "__esModule", { value: true });
exports.streams = exports.store = exports.resourcepacks = exports.register = exports.playertracker = exports.modprofiles = exports.hypixel = exports.gberrytest = exports.datapackservice = exports.crashreporter = exports.cosmetics = exports.menuservice = exports.auth = exports.clientcommunicatorstream = exports.clientservice = exports.servermapping = exports.mcauth = exports.versionservice = void 0;
__exportStar(require("./loader"), exports);
__exportStar(require("./codec"), exports);
__exportStar(require("./clients"), exports);
__exportStar(require("./transport/channel"), exports);
__exportStar(require("./transport/memory"), exports);
__exportStar(require("./transport/rpc"), exports);
exports.versionservice = __importStar(require("./services/versionservice"));
exports.mcauth = __importStar(require("./services/mcauth"));
exports.servermapping = __importStar(require("./services/servermapping"));
exports.clientservice = __importStar(require("./services/clientservice"));
exports.clientcommunicatorstream = __importStar(require("./services/clientcommunicatorstream"));
exports.auth = __importStar(require("./services/auth"));
exports.menuservice = __importStar(require("./services/menuservice"));
exports.cosmetics = __importStar(require("./services/cosmetics"));
exports.crashreporter = __importStar(require("./services/crashreporter"));
exports.datapackservice = __importStar(require("./services/datapackservice"));
exports.gberrytest = __importStar(require("./services/gberrytest"));
exports.hypixel = __importStar(require("./services/hypixel"));
exports.modprofiles = __importStar(require("./services/modprofiles"));
exports.playertracker = __importStar(require("./services/playertracker"));
exports.register = __importStar(require("./services/register"));
exports.resourcepacks = __importStar(require("./services/resourcepacks"));
exports.store = __importStar(require("./services/store"));
exports.streams = __importStar(require("./services/streams"));
//# sourceMappingURL=index.js.map