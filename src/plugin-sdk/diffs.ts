// Narrow plugin-sdk surface for the bundled diffs plugin.
// Keep this list additive and scoped to symbols used under extensions/diffs.

export type { JARVISConfig } from "../config/config.js";
export { resolvePreferredJARVISTmpDir } from "../infra/tmp-jarvis-dir.js";
export type {
  AnyAgentTool,
  JARVISPluginApi,
  JARVISPluginConfigSchema,
  PluginLogger,
} from "../plugins/types.js";
