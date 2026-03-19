import type { JARVISConfig } from "../../config/types.js";

export type DirectoryConfigParams = {
  cfg: JARVISConfig;
  accountId?: string | null;
  query?: string | null;
  limit?: number | null;
};
