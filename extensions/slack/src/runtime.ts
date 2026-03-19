import type { PluginRuntime } from "jarvis/plugin-sdk/core";
import { createPluginRuntimeStore } from "jarvis/plugin-sdk/runtime-store";

const { setRuntime: setSlackRuntime, getRuntime: getSlackRuntime } =
  createPluginRuntimeStore<PluginRuntime>("Slack runtime not initialized");
export { getSlackRuntime, setSlackRuntime };
