/**
 * Modal stack, recovered from the 4.5.12 bundle
 * (app/static/js/main.a563641a.js modules 10050 and 25073; formatted copies
 * recovered/renderer/modules/10050-modal-actions.js and
 * 25073-modal-reducer.js).
 *
 * Module 10050 (modal redux actions): showModal(name) dispatches
 * {type: UI_MODAL_SHOW, payload: name}, hideModal(name) dispatches
 * {type: UI_MODAL_HIDE, payload: name}, clearModals() dispatches
 * {type: UI_MODAL_CLEAR}. The type strings come from module 76315's
 * UI_MODAL_* table (referenced through the default import).
 *
 * Module 25073 (modal reducer): ModalState = [] (an array STACK);
 * UI_MODAL_SHOW prepends the payload and dedupes the previous occurrence
 * (`[n.payload].concat(e.filter((e) => e !== n.payload))`), UI_MODAL_HIDE
 * removes the named entry and UI_MODAL_CLEAR empties the stack. The current
 * modal (storeModules.modalModule.getCurrentModal in module 69448's
 * startMcUpdateCountdown) is the stack head.
 *
 * The reconstructed surface keeps the recovered shape: an array-backed
 * store slice with the three actions, plus getCurrentModal for the 69448
 * countdown guard. Every recovered open-flag call site (launch-errors,
 * sanity-errors, auth-status, broker-events, jar-progress, updater-modals)
 * keeps its local `open` flag; this slice is the shared stack those flags
 * mirror, wired for new consumers (the mc-updater countdown).
 */
export const MODAL_ACTION_TYPES = {
  UI_MODAL_SHOW: 'UI_MODAL_SHOW',
  UI_MODAL_HIDE: 'UI_MODAL_HIDE',
  UI_MODAL_CLEAR: 'UI_MODAL_CLEAR',
};

/** Module 25073 ModalState default: an empty stack. */
export const MODAL_STATE = [];

/** Module 25073 modalReducer (state is the stack array). */
export const modalReducer = (state = MODAL_STATE, action) => {
  if (action.type === MODAL_ACTION_TYPES.UI_MODAL_SHOW) {
    return [action.payload].concat(state.filter((name) => name !== action.payload));
  }
  if (action.type === MODAL_ACTION_TYPES.UI_MODAL_HIDE) {
    return state.filter((name) => name !== action.payload);
  }
  if (action.type === MODAL_ACTION_TYPES.UI_MODAL_CLEAR) {
    return [];
  }
  return state;
};

/** Module 10050 action creators over the 25073 reducer. */
export const modalActions = (dispatch) => ({
  showModal: (name) => dispatch({ type: MODAL_ACTION_TYPES.UI_MODAL_SHOW, payload: name }),
  hideModal: (name) => dispatch({ type: MODAL_ACTION_TYPES.UI_MODAL_HIDE, payload: name }),
  clearModals: () => dispatch({ type: MODAL_ACTION_TYPES.UI_MODAL_CLEAR }),
});

/** Module 69448's getCurrentModal: the stack head. */
export const getCurrentModal = (state) => (state.length > 0 ? state[0] : null);

/**
 * Standalone modal-stack store mirroring the recovered reducer wiring:
 * dispatch() reduces through modalReducer and notifies subscribers.
 */
export const createModalStack = () => {
  let state = MODAL_STATE;
  const listeners = new Set();
  const dispatch = (action) => {
    state = modalReducer(state, action);
    listeners.forEach((listener) => listener(state));
    return action;
  };
  return {
    dispatch,
    actions: modalActions(dispatch),
    getState: () => state,
    getCurrentModal: () => getCurrentModal(state),
    subscribe: (listener) => {
      listeners.add(listener);
      listener(state);
      return () => listeners.delete(listener);
    },
  };
};
