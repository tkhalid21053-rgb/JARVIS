import { buildChannelConfigSchema, TelegramConfigSchema } from "jarvis/plugin-sdk/telegram-core";

export const TelegramChannelConfigSchema = buildChannelConfigSchema(TelegramConfigSchema);
