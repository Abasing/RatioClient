// Wire protocol between the launcher main process and the native-core child.
//
// Recovered from the original 4.5.12 app/child-process.js (child side) and
// app/background.js (main side). The field names below follow the
// reconstruction skeleton (reconstructed/launcher/src/native-client.ts and
// src/child-process.ts), which is the transport this host must be
// message-for-message compatible with.
//
// Request shape: identical in the original and the skeleton:
//   { functionName, args, callbackId, functionsToSend }
// functionsToSend lists the argument indexes the main process replaced with
// `null` placeholders (JSON IPC cannot carry functions); the child rebuilds a
// callback shim at every listed index.
//
// Reply mapping, skeleton field names against the original child-process.js
// send sites (verified against reference/asar/app/background.js lines
// 2372-2405 and reference/asar/app/child-process.js):
//
//   skeleton { type: 'native_result',  callbackId, result }
//     <- original { type: 'node_child_process_return_value', callback_id, value }
//   skeleton { type: 'native_error',   callbackId, error }
//     <- original { type: 'node_child_process_error', callback_id, error }
//   skeleton { type: 'native_callback', callbackId, index, args }
//     <- original { type: 'node_child_process_callback', callback_id, callback_index, callback_args }
//   { type: 'node_child_process_load', status, error? } is identical in both.
//
// The original main-process handler rejects with the literal string
// 'native function not found' on node_child_process_error and ignores the
// error payload; the skeleton rejects with new Error(String(msg.error)) and
// forwards the payload. This host targets the skeleton behavior.

export interface NativeRpcRequest {
  functionName: string;
  args: unknown[];
  callbackId: number;
  functionsToSend: number[];
}

export type LoadStatus = 'loaded' | 'error';

export interface NodeChildProcessLoadMessage {
  type: 'node_child_process_load';
  status: LoadStatus;
  error?: unknown;
}

export interface NativeResultMessage {
  type: 'native_result';
  callbackId: number;
  result: unknown;
}

export interface NativeErrorMessage {
  type: 'native_error';
  callbackId: number;
  error: unknown;
}

export interface NativeCallbackMessage {
  type: 'native_callback';
  callbackId: number;
  index: number;
  args: unknown[];
}

export type NativeReply =
  | NodeChildProcessLoadMessage
  | NativeResultMessage
  | NativeErrorMessage
  | NativeCallbackMessage;

// Delivery sink for replies. The forked child binds this to process.send;
// tests bind it to a capture array.
export type ReplySender = (message: NativeReply) => void;
