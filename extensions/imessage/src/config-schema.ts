import { buildChannelConfigSchema, IMessageConfigSchema } from "jarvis/plugin-sdk/imessage-core";

export const IMessageChannelConfigSchema = buildChannelConfigSchema(IMessageConfigSchema);
