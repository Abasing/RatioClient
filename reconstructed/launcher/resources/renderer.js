// Shared renderer slice for the reconstructed launcher.
//
// Mirrors the recovered 4.5.12 structure: one script serves both windows and
// the window role comes from the URL (index.html = boot/updater window,
// app.html = main window). The full React UI is not reconstructed yet; this
// slice reproduces the recovered boot gate and updater states, and an honest
// status page for the main window.
(function () {
  'use strict';

  const root = document.getElementById('root');
  const isBootWindow = location.pathname.endsWith('index.html');

  function el(tag, className, text) {
    const node = document.createElement(tag);
    if (className) node.className = className;
    if (text !== undefined) node.textContent = text;
    return node;
  }

  if (!isBootWindow) {
    // Main window slice. The original window renders the full launcher UI;
    // until that bundle is reconstructed this is the honest status page.
    const box = el('div', 'box');
    box.appendChild(el('h1', undefined, 'Wing launcher'));
    box.appendChild(el('p', undefined,
      'The launcher core did not load. In the original application this window ' +
      'would render the full launcher UI and report the underlying error.'));
    box.appendChild(el('p', undefined,
      'The renderer UI is not reconstructed yet (see documentation/PROGRESS.md). ' +
      'This window exists to reproduce the recovered boot error path.'));
    root.appendChild(box);
    return;
  }

  // Boot window slice: recovered updater states (senders live in the original
  // main process bundle) plus the boot gate. Renderer-side literals exist only
  // for update-available / update-not-available in the original app bundle;
  // the remaining states are subscribed defensively (reconnaissance/RENDERER.md).
  const box = el('div', 'box');
  box.appendChild(el('h1', undefined, 'Wing launcher'));
  const statusEl = el('p', undefined, 'booting…');
  const bar = el('div', 'bar');
  bar.hidden = true;
  const barfill = el('div', 'barfill');
  bar.appendChild(barfill);
  const checkbtn = el('button', undefined, 'Check for updates');
  checkbtn.hidden = true;
  box.appendChild(statusEl);
  box.appendChild(bar);
  box.appendChild(checkbtn);
  root.appendChild(box);

  const setStatus = (line) => {
    statusEl.textContent = line;
  };

  const onUpdaterEvent = (channel, render) => {
    window.launcherApp.ipcBridge.on(channel, (data) => render(data));
  };

  onUpdaterEvent('checking-for-update', () => setStatus('Checking for updates…'));
  onUpdaterEvent('update-available', () => {
    setStatus('Update available — downloading…');
    bar.hidden = false;
  });
  onUpdaterEvent('update-not-available', () => {
    setStatus('No update available at this time');
    bar.hidden = true;
    checkbtn.hidden = false;
  });
  onUpdaterEvent('download-progress', (data) => {
    const percent = Math.round((data && data.percent) || 0);
    setStatus('Downloading update… ' + percent + '%');
    barfill.style.width = percent + '%';
  });
  onUpdaterEvent('update-downloaded', () => {
    setStatus('Update downloaded — installing on next launch');
    bar.hidden = true;
  });
  onUpdaterEvent('error', () => {
    setStatus('Update check failed (non-fatal)');
    bar.hidden = true;
    checkbtn.hidden = false;
  });

  checkbtn.addEventListener('click', () => {
    checkbtn.hidden = true;
    window.launcherApp.ipcBridge.invoke('check-for-updates');
  });

  // Boot gate recovered from app/updater.js: ask whether the launcher core
  // loaded; on failure proceed to the main window which displays the error
  // state.
  (async () => {
    try {
      window.launcherApp.ipcBridge.invoke('updater-mounted');
      const loaded = await window.launcherApp.appLoaded();
      if (!loaded) {
        setStatus('launcher core not available, opening main window…');
        await window.launcherApp.ipcBridge.invoke('open-main-window');
      } else {
        setStatus('Checking for updates…');
      }
    } catch (err) {
      setStatus('boot error: ' + err.message);
    }
  })();
})();
