import { buildChannelConfigSchema, SlackConfigSchema } from "jarvis/plugin-sdk/slack-core";

export const SlackChannelConfigSchema = buildChannelConfigSchema(SlackConfigSchema);
