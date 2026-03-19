import { listSkillCommandsForAgents as listSkillCommandsForAgentsImpl } from "jarvis/plugin-sdk/reply-runtime";

type ListSkillCommandsForAgents =
  typeof import("jarvis/plugin-sdk/reply-runtime").listSkillCommandsForAgents;

export function listSkillCommandsForAgents(
  ...args: Parameters<ListSkillCommandsForAgents>
): ReturnType<ListSkillCommandsForAgents> {
  return listSkillCommandsForAgentsImpl(...args);
}
