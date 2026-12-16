/**
 * Error modal family for the reconstructed renderer.
 *
 * Evidence: recovered module 15041 - error modal family including the
 * jar-update error-modal-handler variant. Strings preserved from the
 * recovered module: "Error", "Warning", "Restart Required", "Restart Now",
 * "Cancel", "Understood", "Submit Bug Report", "Submit Logs?", "Submitting
 * Logs", "Updater". The jar-update handler wires the restart action to
 * launcherApp.restart() (call sites 15041/75222); the bug-report action
 * navigates through the bug report flow (recovered module 70402, submitLogs).
 */
import { createBridge } from './bridge.js';

export const ERROR_MODAL_STRINGS = {
  error: 'Error',
  warning: 'Warning',
  restartRequired: 'Restart Required',
  restartNow: 'Restart Now',
  cancel: 'Cancel',
  understood: 'Understood',
  submitBugReport: 'Submit Bug Report',
  submitLogs: 'Submit Logs?',
  submittingLogs: 'Submitting Logs',
  updater: 'Updater',
};

/**
 * Error presentation contract shared by every modal variant.
 * kind: "error" | "warning"; actions: restart | submitLogs | dismiss.
 */
export const showErrorModal = (root, { bridge, kind, title, message, actions }) => {
  const container = document.createElement('div');
  container.className = `modal-overlay ${kind === 'warning' ? 'warning' : ''}`.trim();

  const panel = document.createElement('div');
  panel.className = 'modal-panel';

  const heading = document.createElement('h2');
  heading.textContent = title || ERROR_MODAL_STRINGS[kind] || ERROR_MODAL_STRINGS.error;

  const text = document.createElement('p');
  text.textContent = message;

  panel.append(heading, text);

  for (const action of actions || ['dismiss']) {
    const button = document.createElement('button');
    button.className = `btn ${action === 'restart' ? 'btn-danger' : ''}`.trim();
    if (action === 'restart') {
      button.textContent = ERROR_MODAL_STRINGS.restartNow;
      button.addEventListener('click', () => bridge.restart());
    } else if (action === 'submitLogs') {
      button.textContent = ERROR_MODAL_STRINGS.submitBugReport;
      button.addEventListener('click', () => bridge.invokeLaunchAppMethod('submitLogs'));
    } else {
      button.textContent = ERROR_MODAL_STRINGS.understood;
      button.addEventListener('click', () => container.remove());
    }
    panel.appendChild(button);
  }

  container.appendChild(panel);
  root.appendChild(container);
  return () => container.remove();
};

/**
 * Wire the whitelisted error surfaces into the modal:
 * "error" receive (49051 call site) and "launcher-error" receive (94692).
 */
export const connectErrorHandler = (root, bridge = createBridge()) => {
  const unsubs = [];
  if (bridge.available()) {
    unsubs.push(
      bridge.receive('error', () => {
        showErrorModal(root, { bridge, kind: 'error', title: ERROR_MODAL_STRINGS.updater, message: '', actions: ['dismiss'] });
      }),
      bridge.receive('launcher-error', (payload) => {
        showErrorModal(root, { bridge, kind: 'error', message: String(payload), actions: ['dismiss'] });
      }),
    );
  }
  return () => unsubs.forEach((unsub) => unsub());
};
