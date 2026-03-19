import { sendMessageWhatsApp as sendMessageWhatsAppImpl } from "jarvis/plugin-sdk/whatsapp";

type RuntimeSend = {
  sendMessage: typeof import("jarvis/plugin-sdk/whatsapp").sendMessageWhatsApp;
};

export const runtimeSend = {
  sendMessage: sendMessageWhatsAppImpl,
} satisfies RuntimeSend;
