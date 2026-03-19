import { afterEach, describe, expect, it, vi } from "vitest";

type LoggerModule = typeof import("./logger.js");

const originalGetBuiltinModule = (
  process as NodeJS.Process & { getBuiltinModule?: (id: string) => unknown }
).getBuiltinModule;

async function importBrowserSafeLogger(params?: {
  resolvePreferredJARVISTmpDir?: ReturnType<typeof vi.fn>;
}): Promise<{
  module: LoggerModule;
  resolvePreferredJARVISTmpDir: ReturnType<typeof vi.fn>;
}> {
  vi.resetModules();
  const resolvePreferredJARVISTmpDir =
    params?.resolvePreferredJARVISTmpDir ??
    vi.fn(() => {
      throw new Error("resolvePreferredJARVISTmpDir should not run during browser-safe import");
    });

  vi.doMock("../infra/tmp-jarvis-dir.js", async () => {
    const actual = await vi.importActual<typeof import("../infra/tmp-jarvis-dir.js")>(
      "../infra/tmp-jarvis-dir.js",
    );
    return {
      ...actual,
      resolvePreferredJARVISTmpDir,
    };
  });

  Object.defineProperty(process, "getBuiltinModule", {
    configurable: true,
    value: undefined,
  });

  const module = await import("./logger.js");
  return { module, resolvePreferredJARVISTmpDir };
}

describe("logging/logger browser-safe import", () => {
  afterEach(() => {
    vi.resetModules();
    vi.doUnmock("../infra/tmp-jarvis-dir.js");
    Object.defineProperty(process, "getBuiltinModule", {
      configurable: true,
      value: originalGetBuiltinModule,
    });
  });

  it("does not resolve the preferred temp dir at import time when node fs is unavailable", async () => {
    const { module, resolvePreferredJARVISTmpDir } = await importBrowserSafeLogger();

    expect(resolvePreferredJARVISTmpDir).not.toHaveBeenCalled();
    expect(module.DEFAULT_LOG_DIR).toBe("/tmp/jarvis");
    expect(module.DEFAULT_LOG_FILE).toBe("/tmp/jarvis/jarvis.log");
  });

  it("disables file logging when imported in a browser-like environment", async () => {
    const { module, resolvePreferredJARVISTmpDir } = await importBrowserSafeLogger();

    expect(module.getResolvedLoggerSettings()).toMatchObject({
      level: "silent",
      file: "/tmp/jarvis/jarvis.log",
    });
    expect(module.isFileLogLevelEnabled("info")).toBe(false);
    expect(() => module.getLogger().info("browser-safe")).not.toThrow();
    expect(resolvePreferredJARVISTmpDir).not.toHaveBeenCalled();
  });
});
