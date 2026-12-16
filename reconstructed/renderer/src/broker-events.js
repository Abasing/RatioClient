/**
 * Renderer-side handlers for the broker-fed events (native -> renderer).
 *
 * Delivery path (background.js:148-167): the native core pushes a JSON string
 * through the registered messageBroker callback; the main process JSON.parses
 * it, and when the `event` field is set forwards THE WHOLE STRING verbatim to
 * the renderer window (webContents.send(obj.event, data), background.js:155).
 * That forward is the only delivery path for the channels handled here:
 * background.js has NO direct send site for them (verified against the
 * broker-events lane catalog BROKER_EVENT_CATALOG,
 * reconstructed/native-core/src/broker.ts; payload shapes follow that
 * catalog's provenance and were re-extracted from static/js/main.a563641a.js).
 *
 * Recovered handlers, each gated like the bundle
 * ("window.electronMode && window.electronAppOrUpdater === 'app' &&
 * launcherApp") and therefore app-window only - the chat bundle
 * (main.ce9e20dd.js) subscribes to none of them:
 *
 * - check-auth (recovered module 13716): polls
 *   invokeLaunchAppMethod("getAuthStatus") once on mount and again on every
 *   "check-auth" message (payload unconsumed); codes 0 and -11 stay silent,
 *   any other code shows the legacy mc-auth-modal.
 * - sanity-error (recovered module 49682, receive("sanity-error")):
 *   JSON.parse, destructure {err}; truthy err picks the message table entry;
 *   err -4 reads {server} (default "Unknown") and err -10 reads
 *   {maliciousDriver} into runtime template messages; the
 *   "sanity-error-modal" (title "BAC Error", noClose) shows unless err is the
 *   string "0".
 * - launcher-error (recovered module 94692, receive("launcher-error")):
 *   JSON.parse, destructure {err}; truthy err with err !== 0 shows the
 *   "launch-error-modal" (title "Launch Error").
 *
 * Main-direction broker events are NOT renderer handlers: copy-image
 * (background.js:1884-1908), open-microsoft-prompt (1910-1913) and
 * close-microsoft-prompt (1914-1921) are consumed by the main process through
 * nativeEventHandler.on; neither bundle subscribes to them.
 */
import { createBridge } from './bridge.js';
import { showErrorModal } from './error-handler.js';

/** 13716 checkAuthStatus switch: case 0 and case -11 break silently. */
export const AUTH_STATUS_SILENT_CODES = [0, -11];

/**
 * 13716 message table v.DEFAULT, used by app.js as the presentation text when
 * the poll reports a failing auth code (the original dispatches
 * showModal("mc-auth-modal"); the reconstructed app surfaces the failure on
 * the login screen - a documented presentation decision).
 */
export const AUTH_POLL_DEFAULT_ERROR_TEXT = 'Invalid login provided or something else went wrong.';

/** 49682 runtime message templates (i18n.t('...%s...', arg) call sites). */
export const SANITY_ERROR_TEMPLATES = {
  '-4': 'Something went wrong. It looks like the server "%s" does not have BAC configured properly. Let them know so they can fix it.',
  '-10': 'Malicious Driver detected: "%s". Make sure your computer drivers are all up to date to fix this problem. Contact support if you need further assistance.',
};

/** 49682 d[-4] default when the payload carries no server field. */
export const SANITY_UNKNOWN_SERVER_DEFAULT = 'Unknown';

/**
 * 49682 message table d: plain strings, or {msg, link} objects. The "-4" and
 * "-10" entries ship as "" and are runtime-filled by the handler templates.
 * Keyed by the string form of the recovered codes.
 */
export const SANITY_ERROR_MESSAGES = {
  '-1': 'You are low on disk space on the Badlion Client installation drive. Please free up some space or the Badlion Client might become unstable.',
  '-2': 'You are low on disk space on your Minecraft installation drive. Please free up some space or the Badlion Client might become unstable.',
  '-3': 'The Badlion Client is not compatible in a virtual machine environment. Please disable any tools that might enable VM services such as Windows Sandbox, VMWare, VirtualBox, Hyper-V, etc.',
  '-4': '',
  '-5': {
    msg: 'We cannot resolve the Badlion Client servers using your DNS. The client will not work properly until this issue is resolved. Please use the button below to learn more and how to fix this problem.',
    link: 'https://www.badlion.net/wiki/dns',
  },
  '-6': 'We can not connect to the BAC servers. Please ensure that there is no firewall blocking connections or that your internet is not having any connectivity issues.',
  '-7': 'Your HOSTS file contains mojang.com or badlion.net in it. Please note that cracked account authenticators and messing with this file could cause the Badlion Client to not function properly.',
  '-8': {
    msg: 'It appears your graphics drivers might be out of date. Please update them in order to properly use the Badlion Client.',
    link: 'https://support.badlion.net/hc/articles/360013931840-Updating-Windows-and-Graphics-Driver',
  },
  '-9': 'Your anticheat installation appears to be corrupted or tampered with. Please disable any conflicting software or contact support if you require further assistance.',
  '-10': '',
};

/** 49682 DarkModal: name sanity-error-modal, noClose, title "BAC Error". */
export const SANITY_ERROR_MODAL_NAME = 'sanity-error-modal';
export const SANITY_ERROR_MODAL_TITLE = 'BAC Error';
export const SANITY_ERROR_MODAL_NO_CLOSE = true;

/**
 * 94692 message table p: {msg, link} per code; codes "1" and "0" ship with
 * empty msg/link. Keyed by the string form of the recovered codes.
 */
export const LAUNCHER_ERROR_MESSAGES = {
  1: { msg: '', link: '' },
  0: { msg: '', link: '' },
  '-1': {
    msg: 'Intel Graphics Drivers are out of date. Please update them in order to properly use the Badlion Client.',
    link: 'https://support.badlion.net/hc/articles/360013931840-Updating-Windows-and-Graphics-Driver',
  },
  '-2': {
    msg: 'Your game has run out of memory. If this continues to happen please submit a bug report.',
    link: 'https://support.badlion.net/hc/articles/360013931420-Minecraft-has-Run-Out-of-Memory',
  },
  '-3': {
    msg: 'Your game has crashed due to plays.tv. We recommend uninstalling plays.tv as it is not stable with the Badlion Client.',
    link: 'https://help.plays.tv/support/solutions/articles/12000040373-how-to-do-a-full-uninstall-of-the-plays-app',
  },
  '-4': {
    msg: 'Your game has run out of memory. If this continues to happen please submit a bug report.',
    link: 'https://support.badlion.net/hc/articles/360013931420-Minecraft-has-Run-Out-of-Memory',
  },
  '-5': {
    msg: 'AMD Graphics Drivers are out of date. Please update them in order to properly use the Badlion Client.',
    link: 'https://support.badlion.net/hc/articles/360013931840-Updating-Windows-and-Graphics-Driver',
  },
  '-6': {
    msg: 'Nvidia Graphics Drivers are out of date. Please update them in order to properly use the Badlion Client.',
    link: 'https://support.badlion.net/hc/articles/360013931840-Updating-Windows-and-Graphics-Driver',
  },
  '-7': {
    msg: 'It appears your graphics drivers might be out of date. Please update them in order to properly use the Badlion Client.',
    link: 'https://support.badlion.net/hc/articles/360013931840-Updating-Windows-and-Graphics-Driver',
  },
  '-8': {
    msg: 'It appears your graphics drivers might be out of date. Please update them in order to properly use the Badlion Client.',
    link: 'https://support.badlion.net/hc/articles/360013931840-Updating-Windows-and-Graphics-Driver',
  },
  '-9': {
    msg: 'OBS seems to have caused your game to crash. We suggest you disable OBS and play without it or update their software.',
    link: 'https://support.badlion.net/hc/articles/360013931480-OBS-Crash',
  },
  '-10': {
    msg: 'It appears your sound drivers might be out of date. Please update them in order to properly use the Badlion Client.',
    link: 'https://support.badlion.net/hc/articles/360013991499-Sound-Driver-Crash',
  },
  '-11': {
    msg: 'Action! seems to have caused your game to crash. We suggest you disable Action and play without it or update their software.',
    link: '',
  },
  '-12': {
    msg: 'LonLifeLSP seems to have caused your game to crash. We suggest you disable LonLifeLSP and play without it or update their software.',
    link: '',
  },
  '-13': {
    msg: 'It looks like your Windows installation or graphics drivers are out of date. Please update them in order to properly use the Badlion Client.',
    link: 'https://support.badlion.net/hc/articles/360013931840-Updating-Windows-and-Graphics-Driver',
  },
  '-14': {
    msg: 'Your game crashed due to some graphics driver error. Please update your Mac to the latest version to ensure you have any fixes available.',
    link: 'https://support.apple.com/en-us/HT201541',
  },
  '-15': {
    msg: 'Your game crashed due to a macOS software error. Please ensure that your Mac is on the latest version of macOs to ensure you have any fixes available.',
    link: 'https://support.apple.com/en-us/HT201541',
  },
  '-16': {
    msg: 'You have too many files opened on your operating system. Close some applications or restart your computer to resolve the problem.',
    link: '',
  },
  '-17': {
    msg: 'We have detected a crash and reported it automatically to the Badlion servers. We are sorry about the inconvenience and hope to resolve the problems soon. Thanks for your understanding.',
    link: '',
  },
  '-18': {
    msg: "Your computer hardware is very old and as a result we are forced to use an old less stable version of Java. We can't fix this crash. Consider buying a new PC with better hardware.",
    link: '',
  },
};

/** 94692 DarkModal: name launch-error-modal, title "Launch Error". */
export const LAUNCHER_ERROR_MODAL_NAME = 'launch-error-modal';
export const LAUNCHER_ERROR_MODAL_TITLE = 'Launch Error';

/** Mirrors i18n.t('...%s...', arg): substitutes the first %s placeholder. */
const formatI18nTemplate = (template, value) => template.replace('%s', String(value));

/**
 * parseSanityErrorPayload (49682 receive handler, pure part).
 *
 * JSON.parse is unguarded exactly as shipped: the main process only forwards
 * parseable broker JSON (background.js:150-166 drops malformed data before
 * the renderer sees it), so malformed renderer input throws SyntaxError here
 * the same way the bundle would. The shipped comparisons are reproduced
 * verbatim, including their mixed strictness: the -4/-10 branches compare
 * numerically (-4 === err) while the modal gate compares against the STRING
 * "0" (the component keeps the code in useState("0")).
 */
export const parseSanityErrorPayload = (payload) => {
  const parsed = JSON.parse(payload);
  const { err } = parsed;
  if (!err) {
    return { code: err, showModal: false, message: undefined, link: undefined };
  }
  let message;
  let link;
  if (-4 === err) {
    let { server } = parsed;
    server || (server = SANITY_UNKNOWN_SERVER_DEFAULT);
    message = formatI18nTemplate(SANITY_ERROR_TEMPLATES['-4'], server);
  } else if (-10 === err) {
    const { maliciousDriver } = parsed;
    message = formatI18nTemplate(SANITY_ERROR_TEMPLATES['-10'], maliciousDriver);
  } else {
    const entry = SANITY_ERROR_MESSAGES[String(err)];
    if (typeof entry === 'string') {
      message = entry;
    } else if (entry) {
      message = entry.msg;
      link = entry.link;
    }
  }
  return { code: err, showModal: '0' !== err, message, link };
};

/**
 * parseLauncherErrorPayload (94692 receive handler, pure part). Same unguarded
 * JSON.parse as shipped; the modal gate is the numeric strict comparison
 * 0 !== err (so a string "0" WOULD show the modal in the bundle - reproduced).
 */
export const parseLauncherErrorPayload = (payload) => {
  const parsed = JSON.parse(payload);
  const { err } = parsed;
  if (!err) {
    return { code: err, showModal: false, message: undefined, link: undefined };
  }
  const entry = LAUNCHER_ERROR_MESSAGES[String(err)];
  const message = entry ? entry.msg : undefined;
  const link = entry ? entry.link : undefined;
  return { code: err, showModal: 0 !== err, message, link };
};

const defaultIsAppWindow = () =>
  typeof window !== 'undefined' &&
  window.electronMode === true &&
  Boolean(window.electronAppOrUpdater) &&
  window.electronAppOrUpdater === 'app' &&
  Boolean(window.launcherApp);

/**
 * The 13716 auth-status poll: subscribes "check-auth" and polls
 * getAuthStatus immediately and on every message. The original never
 * unsubscribes (useEffect with no cleanup); the returned disposer exists for
 * tests and callers that need to stop, not because the bundle does.
 */
export const createAuthStatusPoller = (options = {}) => {
  const bridge = options.bridge || createBridge();
  const onAuthError = options.onAuthError || (() => {});
  const isAuthModalOpen = options.isAuthModalOpen || (() => false);
  const isAppWindow = options.isAppWindow || defaultIsAppWindow;
  let unsubscribe = null;

  const checkAuthStatus = () => {
    // 13716: "mc-auth-modal" !== currentModal guard.
    if (isAuthModalOpen()) return;
    bridge.invokeLaunchAppMethod('getAuthStatus', (code) => {
      switch (code) {
        case 0:
        case -11:
          break;
        default:
          onAuthError(code);
      }
    });
  };

  return {
    start() {
      if (unsubscribe || !isAppWindow() || !bridge.available()) return () => {};
      unsubscribe = bridge.receive('check-auth', () => {
        // 13716 ignores the message payload entirely.
        checkAuthStatus();
      });
      checkAuthStatus();
      return () => {
        if (unsubscribe) unsubscribe();
        unsubscribe = null;
      };
    },
    checkAuthStatus,
    isSubscribed: () => unsubscribe !== null,
  };
};

/**
 * Wire the sanity-error and launcher-error surfaces into a window root
 * (49682 / 94692 useEffect bodies). One modal instance per name, matching the
 * showModal-if-not-current-modal guards in the bundle. Malformed payloads
 * throw out of the receive callback exactly as shipped.
 */
export const connectBrokerEventSurfaces = (root, options = {}) => {
  const bridge = options.bridge || createBridge();
  const showErrorModalFn = options.showErrorModal || showErrorModal;
  const isAppWindow = options.isAppWindow || defaultIsAppWindow;
  if (!bridge.available() || !isAppWindow()) return () => {};

  const openModals = new Set();
  const showModalFor = (name, buildOptions) => {
    if (openModals.has(name)) return;
    openModals.add(name);
    showErrorModalFn(root, {
      onClose: () => openModals.delete(name),
      ...buildOptions,
    });
  };

  const unsubs = [
    bridge.receive('sanity-error', (payload) => {
      const decision = parseSanityErrorPayload(payload);
      if (decision.showModal) {
        showModalFor(SANITY_ERROR_MODAL_NAME, {
          kind: 'error',
          title: SANITY_ERROR_MODAL_TITLE,
          message: decision.message ?? '',
          link: decision.link,
          noClose: SANITY_ERROR_MODAL_NO_CLOSE,
        });
      }
    }),
    bridge.receive('launcher-error', (payload) => {
      const decision = parseLauncherErrorPayload(payload);
      if (decision.showModal) {
        showModalFor(LAUNCHER_ERROR_MODAL_NAME, {
          kind: 'error',
          title: LAUNCHER_ERROR_MODAL_TITLE,
          message: decision.message ?? '',
          link: decision.link,
          actions: ['dismiss'],
        });
      }
    }),
  ];
  return () => unsubs.forEach((unsub) => unsub());
};
