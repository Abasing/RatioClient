/**
 * Bug-report navigation, recovered from the 4.5.12 bundle
 * (app/static/js/main.a563641a.js module 70402; formatted copy
 * recovered/renderer/modules/70402-bug-report.js; export A = submitLogs,
 * consumed by the error modal family 15041 and the /bug-report route from
 * the recovered route list).
 *
 * Recovered semantics:
 * - submitLogs(onCancelled): when `launcherApp` exists and
 *   `await launcherApp.appLoaded()` resolves truthy, invokes launchApp
 *   "submitLogs" with a (resultCode, uploadUrl) callback; the callback first
 *   calls onCancelled when present, then navigates to
 *   "/bug-report?link=<uploadUrl>" with encodeURI around the whole template
 *   on resultCode 0, or to the bare "/bug-report" otherwise. When the app
 *   has not loaded (or launcherApp is missing) it calls onCancelled and
 *   navigates to "/bug-report" directly.
 * - Navigation goes through the entry history (module 80434 export b,
 *   history.push); the reconstruction routes it through the injectable
 *   onNavigate callback (the plain-DOM app has no history object).
 *
 * The /bug-report screen BODY is an unrecovered React route (only the route
 * path and this navigation helper are recovered); it stays a named gap and
 * is not invented here. The recovered routes list carries "/bug-report" and
 * "/bug-report?link=..." is only produced by this helper.
 */
import { createBridge } from './bridge.js';

export const BUG_REPORT_PATH = '/bug-report';

/**
 * The recovered submitLogs flow. bridge supplies appLoaded() and
 * invokeLaunchAppMethod; onNavigate(history.push equivalent) and
 * onCancelled map onto the injectable host surface.
 */
export const submitLogs = async ({
  bridge = createBridge(),
  onNavigate,
  onCancelled,
  // The bridge wrapper stands in for window.launcherApp: a bridge with
  // appLoaded counts as the launcher being present unless the host says
  // otherwise.
  hasLauncherApp = (host) => typeof launcherApp !== 'undefined' || Boolean(host && host.appLoaded),
} = {}) => {
  let loaded = false;
  if (hasLauncherApp(bridge) && bridge.appLoaded) {
    loaded = await bridge.appLoaded();
  }
  if (!loaded) {
    if (onCancelled) onCancelled();
    onNavigate(BUG_REPORT_PATH);
    return BUG_REPORT_PATH;
  }
  return new Promise((resolve) => {
    bridge.invokeLaunchAppMethod('submitLogs', (resultCode, uploadUrl) => {
      if (onCancelled) onCancelled();
      if (resultCode === 0) {
        const link = encodeURI(`${BUG_REPORT_PATH}?link=${uploadUrl}`);
        onNavigate(link);
        resolve(link);
      } else {
        onNavigate(BUG_REPORT_PATH);
        resolve(BUG_REPORT_PATH);
      }
    });
  });
};
