import { inspectSlackAccount as inspectSlackAccountImpl } from "jarvis/plugin-sdk/slack";

export type { InspectedSlackAccount } from "jarvis/plugin-sdk/slack";

type InspectSlackAccount = typeof import("jarvis/plugin-sdk/slack").inspectSlackAccount;

export function inspectSlackAccount(
  ...args: Parameters<InspectSlackAccount>
): ReturnType<InspectSlackAccount> {
  return inspectSlackAccountImpl(...args);
}
