import { Channel } from './transport/channel';
import { ProtoRegistry } from './loader';
import * as auth from './services/auth';
import * as clientcommunicatorstream from './services/clientcommunicatorstream';
import * as clientservice from './services/clientservice';
import * as cosmetics from './services/cosmetics';
import * as crashreporter from './services/crashreporter';
import * as datapackservice from './services/datapackservice';
import * as gberrytest from './services/gberrytest';
import * as hypixel from './services/hypixel';
import * as mcauth from './services/mcauth';
import * as menuservice from './services/menuservice';
import * as modprofiles from './services/modprofiles';
import * as playertracker from './services/playertracker';
import * as register from './services/register';
import * as resourcepacks from './services/resourcepacks';
import * as servermapping from './services/servermapping';
import * as store from './services/store';
import * as streams from './services/streams';
import * as versionservice from './services/versionservice';
/** All 19 recovered service clients (store contributes Products and Ranks). */
export interface WingClients {
    versionservice: ReturnType<typeof versionservice.createMinecraftPatcherServiceClient>;
    mcauth: ReturnType<typeof mcauth.createMinecraftAuthClient>;
    servermapping: ReturnType<typeof servermapping.createServerMappingServiceClient>;
    clientservice: ReturnType<typeof clientservice.createClientServiceClient>;
    clientcommunicatorstream: ReturnType<typeof clientcommunicatorstream.createCommunicatorServiceClient>;
    auth: ReturnType<typeof auth.createAuthClient>;
    menuservice: ReturnType<typeof menuservice.createMenuServiceClient>;
    cosmetics: ReturnType<typeof cosmetics.createCosmeticsServiceClient>;
    crashreporter: ReturnType<typeof crashreporter.createCrashServiceClient>;
    datapackservice: ReturnType<typeof datapackservice.createDataPackServiceClient>;
    gberrytest: ReturnType<typeof gberrytest.createGberryTestServiceClient>;
    hypixel: ReturnType<typeof hypixel.createHypixelServiceClient>;
    modprofiles: ReturnType<typeof modprofiles.createModProfilesServiceClient>;
    playertracker: ReturnType<typeof playertracker.createPlayerTrackerClient>;
    register: ReturnType<typeof register.createRegisterClient>;
    resourcepacks: ReturnType<typeof resourcepacks.createResourcePacksServiceClient>;
    products: ReturnType<typeof store.createProductsClient>;
    ranks: ReturnType<typeof store.createRanksClient>;
    streams: ReturnType<typeof streams.createStreamServiceClient>;
}
/** Builds every typed client over one shared RpcCaller and registry. */
export declare function createAllClients(channel: Channel, registry: ProtoRegistry): WingClients;
