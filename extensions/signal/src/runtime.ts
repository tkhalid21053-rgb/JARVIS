import type { PluginRuntime } from "jarvis/plugin-sdk/core";
import { createPluginRuntimeStore } from "jarvis/plugin-sdk/runtime-store";

const { setRuntime: setSignalRuntime, getRuntime: getSignalRuntime } =
  createPluginRuntimeStore<PluginRuntime>("Signal runtime not initialized");
export { getSignalRuntime, setSignalRuntime };
