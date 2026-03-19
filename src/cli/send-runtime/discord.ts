import { sendMessageDiscord as sendMessageDiscordImpl } from "jarvis/plugin-sdk/discord";

type RuntimeSend = {
  sendMessage: typeof import("jarvis/plugin-sdk/discord").sendMessageDiscord;
};

export const runtimeSend = {
  sendMessage: sendMessageDiscordImpl,
} satisfies RuntimeSend;
