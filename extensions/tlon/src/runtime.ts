import type { PluginRuntime } from "jarvis/plugin-sdk/plugin-runtime";
import { createPluginRuntimeStore } from "jarvis/plugin-sdk/runtime-store";

const { setRuntime: setTlonRuntime, getRuntime: getTlonRuntime } =
  createPluginRuntimeStore<PluginRuntime>("Tlon runtime not initialized");
export { getTlonRuntime, setTlonRuntime };
