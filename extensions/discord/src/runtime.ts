import type { PluginRuntime } from "jarvis/plugin-sdk/core";
import { createPluginRuntimeStore } from "jarvis/plugin-sdk/runtime-store";

const { setRuntime: setDiscordRuntime, getRuntime: getDiscordRuntime } =
  createPluginRuntimeStore<PluginRuntime>("Discord runtime not initialized");
export { getDiscordRuntime, setDiscordRuntime };
