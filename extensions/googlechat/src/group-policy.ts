import { resolveChannelGroupRequireMention } from "jarvis/plugin-sdk/channel-policy";
import type { JARVISConfig } from "jarvis/plugin-sdk/core";

type GoogleChatGroupContext = {
  cfg: JARVISConfig;
  accountId?: string | null;
  groupId?: string | null;
};

export function resolveGoogleChatGroupRequireMention(params: GoogleChatGroupContext): boolean {
  return resolveChannelGroupRequireMention({
    cfg: params.cfg,
    channel: "googlechat",
    groupId: params.groupId,
    accountId: params.accountId,
  });
}
