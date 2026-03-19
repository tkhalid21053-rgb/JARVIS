import {
  buildHuggingfaceModelDefinition,
  HUGGINGFACE_BASE_URL,
  HUGGINGFACE_MODEL_CATALOG,
} from "jarvis/plugin-sdk/provider-models";
import {
  applyProviderConfigWithModelCatalogPreset,
  type JARVISConfig,
} from "jarvis/plugin-sdk/provider-onboard";

export const HUGGINGFACE_DEFAULT_MODEL_REF = "huggingface/deepseek-ai/DeepSeek-R1";

function applyHuggingfacePreset(cfg: JARVISConfig, primaryModelRef?: string): JARVISConfig {
  return applyProviderConfigWithModelCatalogPreset(cfg, {
    providerId: "huggingface",
    api: "openai-completions",
    baseUrl: HUGGINGFACE_BASE_URL,
    catalogModels: HUGGINGFACE_MODEL_CATALOG.map(buildHuggingfaceModelDefinition),
    aliases: [{ modelRef: HUGGINGFACE_DEFAULT_MODEL_REF, alias: "Hugging Face" }],
    primaryModelRef,
  });
}

export function applyHuggingfaceProviderConfig(cfg: JARVISConfig): JARVISConfig {
  return applyHuggingfacePreset(cfg);
}

export function applyHuggingfaceConfig(cfg: JARVISConfig): JARVISConfig {
  return applyHuggingfacePreset(cfg, HUGGINGFACE_DEFAULT_MODEL_REF);
}
