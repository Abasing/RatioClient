"use strict";
// Transport-agnostic request channel for the recovered gRPC services.
//
// In the original application the network stack lives inside the native
// modules (launcher.node / badlion_electron.dll / badlion_js.dll). Endpoint
// reconnaissance is a separate lane, so this interface only models the
// message boundary: a fully qualified method path, an encoded request
// payload and an encoded response payload. No hosts or endpoints are
// defined here.
Object.defineProperty(exports, "__esModule", { value: true });
//# sourceMappingURL=channel.js.map