import { createNonExitingRuntime, type RuntimeEnv } from "jarvis/plugin-sdk/runtime-env";
import { normalizeStringEntries } from "jarvis/plugin-sdk/text-runtime";
import type { MonitorIMessageOpts } from "./types.js";

export function resolveRuntime(opts: MonitorIMessageOpts): RuntimeEnv {
  return opts.runtime ?? createNonExitingRuntime();
}

export function normalizeAllowList(list?: Array<string | number>) {
  return normalizeStringEntries(list);
}
