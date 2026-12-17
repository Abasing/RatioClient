/**
 * Jar-patcher modal, recovered from the 4.5.12 bundle
 * (app/static/js/main.a563641a.js module 71039; formatted copy
 * recovered/renderer/modules/71039-jar-patcher-modal.js; offsets: premium
 * video element 1766494, checkbox block ~1767100).
 *
 * Recovered semantics:
 * - DarkModal name "jar-patcher"; title "Update Available"; content
 *   background var(--gray-3).
 * - Premium banner: a 708x200 block with a ::before overlay
 *   rgba(0,0,0,0.25), radius 8, and a muted/loop/autoPlay <video> whose src
 *   is picked randomly from the four premium asset modules — 63169
 *   cloaks.1cf029ae4a4e55d7cd63.mp4, 12272
 *   early_access.0ab6f6c5974be16c06cf.mp4, 14862
 *   free_emotes.804977daedf91d3f77fd.mp4, 97582
 *   mini_me.4b7dacc712abc69033a6.mp4 (lodash random(0, C.length - 1)).
 * - Insider gating (t = isInsider, n = isPremiumPlus): the content flex
 *   sits at left 0px for insider non-plus and 10px otherwise; the icon is
 *   "premiumWithText" for insider non-plus and "premiumPlusWithText"
 *   otherwise; the "Upgrade Now" button (theme blueLight, bold, rounded,
 *   padding 8px 12px, font-size 14px) renders only when NOT insider; the
 *   whole banner is wrapped in a link to
 *   https://store.badlion.net/category/premium?utm_campaign=JarPatcher&utm_medium=launcher&utm_source=Patching-popup
 *   (target _blank) only for non-insiders.
 * - Rows: the jarPatcherIcon 30px icon, "Minecraft Version: <selected>"
 *   (the version-slice HF selector), the hideJarPatcherModal checkbox
 *   (20x20) whose checked state initializes from
 *   jsonStorage.get("client_hide_jar_patching") on mount and whose click
 *   handler calls checkbox.select() — a shipped quirk (text selection on a
 *   checkbox element) — before persisting
 *   jsonStorage.set("client_hide_jar_patching", checked); the label
 *   "Hide this window when patching" (padding-left 8px, normal weight,
 *   white, cursor pointer); and the cancel button (theme red, radius 8,
 *   ml lg, px lg, py md) labeled "Patching..." while the 81839 patching
 *   selector (XW) reports patching — disabled in that state — else
 *   "Cancel Launch", invoking closeClient (7643 export A).
 * - The 62186 progress component nests inside the modal (reconstructed in
 *   src/jar-progress.js; mounted here through the injectable progressNode).
 */

/** Premium banner video pool (modules 63169/12272/14862/97582, n.p-relative). */
export const JAR_PATCHER_PREMIUM_VIDEOS = [
  'static/media/cloaks.1cf029ae4a4e55d7cd63.mp4',
  'static/media/early_access.0ab6f6c5974be16c06cf.mp4',
  'static/media/free_emotes.804977daedf91d3f77fd.mp4',
  'static/media/mini_me.4b7dacc712abc69033a6.mp4',
];

export const JAR_PATCHER_MODAL_NAME = 'jar-patcher';
export const JAR_PATCHER_STORE_URL =
  'https://store.badlion.net/category/premium?utm_campaign=JarPatcher&utm_medium=launcher&utm_source=Patching-popup';

export const JAR_PATCHER_STRINGS = {
  title: 'Update Available',
  minecraftVersion: 'Minecraft Version',
  hideLabel: 'Hide this window when patching',
  upgradeNow: 'Upgrade Now',
  patching: 'Patching...',
  cancelLaunch: 'Cancel Launch',
};

export const CLIENT_HIDE_JAR_PATCHING_KEY = 'client_hide_jar_patching';

/** The recovered random pick: lodash random(0, C.length - 1). */
export const pickPremiumVideo = (videos = JAR_PATCHER_PREMIUM_VIDEOS, random = Math.random) =>
  videos[Math.floor(random() * videos.length)];

/**
 * The checkbox click handler: the shipped e.select() quirk (text selection
 * on the checkbox element) then the jsonStorage persist.
 */
export const handleHideJarPatcherClick = (checkbox, storage) => {
  if (checkbox && typeof checkbox.select === 'function') checkbox.select();
  storage.set(CLIENT_HIDE_JAR_PATCHING_KEY, Boolean(checkbox && checkbox.checked));
};

export const createJarPatcherModalController = ({
  bridge,
  storage,
  isInsider = () => false,
  isPremiumPlus = () => false,
  isPatching = () => false,
  onCloseClient = () => bridge && bridge.invokeLaunchAppMethod && bridge.invokeLaunchAppMethod('closeClient'),
} = {}) => {
  const listeners = new Set();
  const emit = () => listeners.forEach((listener) => listener(getState()));
  // The patching flag reads the selector live (the recovered XW selector is
  // evaluated on every render).
  const getState = () => ({
    patching: isPatching(),
    isInsider: isInsider(),
    isPremiumPlus: isPremiumPlus(),
  });

  const cancelLaunch = () => {
    if (!isPatching()) onCloseClient();
  };

  return {
    cancelLaunch,
    subscribe: (listener) => {
      listeners.add(listener);
      listener(getState());
      return () => listeners.delete(listener);
    },
    getState,
  };
};

/**
 * Plain-DOM modal mirroring the recovered render: the premium banner (with
 * the insider gating and the random video), the version row, the hide
 * checkbox and the cancel button. The kit icon blocks render as text glyphs
 * (the kit icon fonts are unrecovered modules).
 */
export const mountJarPatcherModal = (root, controller, { storage, documentRef = document, publicPath = '', progressNode = null } = {}) => {
  const container = documentRef.createElement('div');
  container.className = 'modal-overlay hidden';
  container.id = 'jarPatcherModal';
  container.dataset.modalName = JAR_PATCHER_MODAL_NAME;

  const panel = documentRef.createElement('div');
  panel.className = 'modal-panel';
  panel.setAttribute('style', 'background: var(--gray-3, #2b2b2b); max-width: 708px; overflow: hidden;');

  const title = documentRef.createElement('h2');
  title.textContent = JAR_PATCHER_STRINGS.title;

  const content = documentRef.createElement('div');
  content.setAttribute('style', 'background: var(--gray-3); padding: 16px; width: 100%;');

  // Premium banner block with the ::before overlay reproduced as a child div.
  const banner = documentRef.createElement('div');
  banner.setAttribute(
    'style',
    'width: 708px; max-width: 100%; height: 200px; position: relative;',
  );
  const overlay = documentRef.createElement('div');
  overlay.setAttribute(
    'style',
    "position: absolute; content: ''; background: rgba(0, 0, 0, 0.25); top: 0; right: 0; bottom: 0; left: 0; border-radius: 8px;",
  );
  banner.appendChild(overlay);

  const state = controller.getState();
  const insiderNonPlus = state.isInsider && !state.isPremiumPlus;
  const copy = documentRef.createElement('div');
  copy.setAttribute('style', `position: absolute; top: 0px; left: ${insiderNonPlus ? '0px' : '10px'}; z-index: 1; display: flex; flex-direction: column;`);
  const icon = documentRef.createElement('span');
  icon.textContent = insiderNonPlus ? '[premiumWithText]' : '[premiumPlusWithText]';
  copy.appendChild(icon);
  if (!state.isInsider) {
    const upgrade = documentRef.createElement('button');
    upgrade.textContent = JAR_PATCHER_STRINGS.upgradeNow;
    upgrade.setAttribute('style', 'padding: 8px 12px; font-weight: bold; font-size: 14px; margin: 0 16px;');
    copy.appendChild(upgrade);
  }
  banner.appendChild(copy);

  const video = documentRef.createElement('video');
  video.muted = true;
  video.loop = true;
  video.autoplay = true;
  video.src = `${publicPath}${pickPremiumVideo()}`;
  video.setAttribute(
    'style',
    'width: 708px; height: 200px; border-radius: 8px; border: 1px solid rgba(255, 255, 255, 0.2); object-fit: cover; object-position: top;',
  );
  banner.appendChild(video);

  // Non-insiders get the store link wrapper around the banner.
  if (state.isInsider) {
    content.appendChild(banner);
  } else {
    const link = documentRef.createElement('a');
    link.href = JAR_PATCHER_STORE_URL;
    link.target = '_blank';
    link.rel = 'noopener';
    link.setAttribute('style', 'text-decoration: none;');
    link.appendChild(banner);
    content.appendChild(link);
  }

  const row = documentRef.createElement('div');
  row.setAttribute('style', 'padding: 0 16px; margin-top: 16px; font-size: 16px; align-items: center; display: flex;');
  const iconBlock = documentRef.createElement('div');
  iconBlock.setAttribute('style', 'margin-right: 16px; margin-top: 8px;');
  const jarIcon = documentRef.createElement('span');
  jarIcon.textContent = '[jarPatcherIcon]';
  jarIcon.setAttribute('style', 'width: 30px;');
  iconBlock.appendChild(jarIcon);
  const versionBlock = documentRef.createElement('div');
  versionBlock.setAttribute('style', 'flex-grow: 1;');
  const versionLine = documentRef.createElement('div');
  versionLine.id = 'jarPatcherVersionLine';
  versionBlock.appendChild(versionLine);
  const checkbox = documentRef.createElement('input');
  checkbox.type = 'checkbox';
  checkbox.name = 'hideJarPatcherModal';
  checkbox.id = 'hideJarPatcherModal';
  checkbox.setAttribute('style', 'width: 20px; height: 20px; margin-top: 0px !important;');
  const label = documentRef.createElement('label');
  label.htmlFor = 'hideJarPatcherModal';
  label.textContent = JAR_PATCHER_STRINGS.hideLabel;
  label.setAttribute('style', 'padding-left: 8px; font-weight: normal; color: white; font-size: 16px; cursor: pointer;');
  const cancelButton = documentRef.createElement('button');
  cancelButton.setAttribute('style', 'margin-left: 32px; border-radius: 8px; padding: 16px 32px;');
  cancelButton.addEventListener('click', () => controller.cancelLaunch());
  row.append(iconBlock, versionBlock, checkbox, label, cancelButton);
  content.appendChild(row);

  if (progressNode) content.appendChild(progressNode);

  panel.append(title, content);
  container.appendChild(panel);
  root.appendChild(container);

  const render = (next) => {
    checkbox.checked = Boolean(storage.get(CLIENT_HIDE_JAR_PATCHING_KEY));
    cancelButton.disabled = next.patching;
    cancelButton.textContent = next.patching ? JAR_PATCHER_STRINGS.patching : JAR_PATCHER_STRINGS.cancelLaunch;
  };

  // The recovered mount effect: initialize the checkbox from jsonStorage.
  checkbox.checked = Boolean(storage.get(CLIENT_HIDE_JAR_PATCHING_KEY));
  checkbox.addEventListener('click', () => handleHideJarPatcherClick(checkbox, storage));

  const unsubscribe = controller.subscribe(render);
  render(controller.getState());
  return {
    container,
    unsubscribe,
    setVersion: (version) => {
      versionLine.textContent = `${JAR_PATCHER_STRINGS.minecraftVersion}: ${version}`;
    },
    setVisible: (visible) => {
      container.classList.toggle('hidden', !visible);
    },
  };
};

/**
 * Recovery of the modal-route flag: the launcher opens "jar-patcher" through
 * the modal stack (server-list statusFlags routing and the recovered
 * showModal("jar-patcher") sites).
 */
export const isJarPatcherCurrent = (getCurrentModal) => getCurrentModal() === JAR_PATCHER_MODAL_NAME;
