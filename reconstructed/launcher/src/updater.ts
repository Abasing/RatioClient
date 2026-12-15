// electron-updater wiring, reconstructed from the 4.5.12 main bundle:
// - autoInstallOnAppQuit = false, autoDownload = false ("we trigger it instead")
// - checkForUpdates() once at startup; if the returned cancellation token is
//   present (update available), downloadUpdate(token) runs immediately
// - all updater events are forwarded to the boot window, queued until the
//   window reports 'updater-mounted'
// - on update-downloaded with the updater window active: native suicide(),
//   then quitAndInstall(true, true)
// - errors are classified and forwarded as 'error'; the app keeps running

import { BrowserWindow } from 'electron';
import log from 'electron-log';
import { AppUpdater, CancellationToken, UpdateInfo } from 'electron-updater';
import { AUTO_DOWNLOAD, AUTO_INSTALL_ON_APP_QUIT, UPDATE_CHANNEL, UPDATE_FEED_URL } from './updater-config';

// Structural subset of the electron-log logger that electron-updater accepts.
interface UpdaterLogger {
  info(...args: unknown[]): void;
  warn(...args: unknown[]): void;
  error(...args: unknown[]): void;
  debug?(...args: unknown[]): void;
  verbose?(...args: unknown[]): void;
  silly?(...args: unknown[]): void;
}

const NETWORK_ERROR_PREFIXES = ['net::ERR_INTERNET_DISCONNECTED', 'net::ERR_PROXY_CONNECTION_FAILED', 'net::ERR_CONNECTION_RESET'];

function isNetworkError(error: unknown): boolean {
  const message = error instanceof Error ? error.message : String(error);
  return NETWORK_ERROR_PREFIXES.some((prefix) => message.includes(prefix));
}

export class UpdaterController {
  private readonly forward: (channel: string, data?: unknown) => void;
  private mounted = false;
  private readonly queue: Array<{ channel: string; data?: unknown }> = [];
  private cancellationToken: CancellationToken | null = null;

  constructor(
    private readonly autoUpdater: AppUpdater,
    private readonly log: UpdaterLogger,
    forward: (channel: string, data?: unknown) => void,
  ) {
    this.forward = (channel, data) => {
      if (this.mounted) {
        forward(channel, data);
      } else {
        this.queue.push({ channel, data });
        this.log.info(`Updater has not yet mounted. Message "${channel}" queued...`);
      }
    };
  }

  init(): void {
    this.log.info('initializing autoupdater.');
    // Force installs to only happen when the client is being opened
    this.autoUpdater.autoInstallOnAppQuit = AUTO_INSTALL_ON_APP_QUIT;
    this.autoUpdater.logger = this.log;
    this.autoUpdater.channel = UPDATE_CHANNEL;
    this.autoUpdater.setFeedURL(UPDATE_FEED_URL);

    this.autoUpdater.on('checking-for-update', () => this.forward('checking-for-update'));
    this.autoUpdater.on('update-available', (info: UpdateInfo) => this.forward('update-available', info));
    this.autoUpdater.on('update-not-available', (info: UpdateInfo) => this.forward('update-not-available', info));
    this.autoUpdater.on('download-progress', (data) => this.forward('download-progress', data));
    this.autoUpdater.on('update-downloaded', (info: UpdateInfo) => {
      this.forward('update-downloaded', info);
      const active = BrowserWindow.getAllWindows().find((w) => w.webContents.getURL().includes('updater.html'));
      if (active && active.isFocused()) {
        this.log.info('calling quitAndInstall');
        setImmediate(() => {
          this.autoUpdater.quitAndInstall(true, true);
        });
      }
    });
    this.autoUpdater.on('error', (e) => {
      this.log.verbose?.('autoUpdater error received', e);
      this.forward('error');
    });
  }

  // Called once at startup and on the 'check-for-updates' IPC channel.
  async checkForUpdates(): Promise<void> {
    this.log.info('check for updates');
    try {
      const info = await this.autoUpdater.checkForUpdates();
      // A cancellation token means an update is available: download it.
      if (info?.cancellationToken) {
        this.cancellationToken = info.cancellationToken;
        await this.autoUpdater.downloadUpdate(this.cancellationToken);
      } else {
        this.log.info('no update available at this time');
      }
    } catch (error) {
      if (isNetworkError(error)) {
        this.log.error('Network Error when checking for updates', error);
      } else {
        this.log.error(error instanceof Error ? error.stack || error.toString() : String(error));
      }
      this.forward('error');
    }
  }

  // Renderer reported that the updater UI mounted: flush queued messages.
  onMounted(): void {
    this.mounted = true;
    while (this.queue.length > 0) {
      const msg = this.queue.shift();
      if (msg) {
        this.forward(msg.channel, msg.data);
      }
    }
  }
}
