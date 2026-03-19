import type { PluginRuntime } from "jarvis/plugin-sdk/core";
import { createPluginRuntimeStore } from "jarvis/plugin-sdk/runtime-store";

const { setRuntime: setIMessageRuntime, getRuntime: getIMessageRuntime } =
  createPluginRuntimeStore<PluginRuntime>("iMessage runtime not initialized");
export { getIMessageRuntime, setIMessageRuntime };
