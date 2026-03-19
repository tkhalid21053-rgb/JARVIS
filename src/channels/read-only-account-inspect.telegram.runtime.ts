import { inspectTelegramAccount as inspectTelegramAccountImpl } from "jarvis/plugin-sdk/telegram";

export type { InspectedTelegramAccount } from "jarvis/plugin-sdk/telegram";

type InspectTelegramAccount = typeof import("jarvis/plugin-sdk/telegram").inspectTelegramAccount;

export function inspectTelegramAccount(
  ...args: Parameters<InspectTelegramAccount>
): ReturnType<InspectTelegramAccount> {
  return inspectTelegramAccountImpl(...args);
}
