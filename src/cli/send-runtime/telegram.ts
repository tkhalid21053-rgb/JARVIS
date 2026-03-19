import { sendMessageTelegram as sendMessageTelegramImpl } from "jarvis/plugin-sdk/telegram";

type RuntimeSend = {
  sendMessage: typeof import("jarvis/plugin-sdk/telegram").sendMessageTelegram;
};

export const runtimeSend = {
  sendMessage: sendMessageTelegramImpl,
} satisfies RuntimeSend;
