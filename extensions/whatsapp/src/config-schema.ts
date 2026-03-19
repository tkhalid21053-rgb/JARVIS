import { buildChannelConfigSchema, WhatsAppConfigSchema } from "jarvis/plugin-sdk/whatsapp-core";

export const WhatsAppChannelConfigSchema = buildChannelConfigSchema(WhatsAppConfigSchema);
