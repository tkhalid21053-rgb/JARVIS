import { inspectDiscordAccount as inspectDiscordAccountImpl } from "jarvis/plugin-sdk/discord";

export type { InspectedDiscordAccount } from "jarvis/plugin-sdk/discord";

type InspectDiscordAccount = typeof import("jarvis/plugin-sdk/discord").inspectDiscordAccount;

export function inspectDiscordAccount(
  ...args: Parameters<InspectDiscordAccount>
): ReturnType<InspectDiscordAccount> {
  return inspectDiscordAccountImpl(...args);
}
