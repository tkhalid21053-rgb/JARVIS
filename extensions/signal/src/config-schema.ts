import { buildChannelConfigSchema, SignalConfigSchema } from "jarvis/plugin-sdk/signal-core";

export const SignalChannelConfigSchema = buildChannelConfigSchema(SignalConfigSchema);
