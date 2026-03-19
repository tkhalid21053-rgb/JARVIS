import { sendMessageSlack as sendMessageSlackImpl } from "jarvis/plugin-sdk/slack";

type RuntimeSend = {
  sendMessage: typeof import("jarvis/plugin-sdk/slack").sendMessageSlack;
};

export const runtimeSend = {
  sendMessage: sendMessageSlackImpl,
} satisfies RuntimeSend;
