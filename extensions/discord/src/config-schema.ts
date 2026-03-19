import { buildChannelConfigSchema, DiscordConfigSchema } from "jarvis/plugin-sdk/discord-core";

export const DiscordChannelConfigSchema = buildChannelConfigSchema(DiscordConfigSchema);
