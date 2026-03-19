package ai.jarvis.app.node

import ai.jarvis.app.protocol.JARVISCalendarCommand
import ai.jarvis.app.protocol.JARVISCanvasA2UICommand
import ai.jarvis.app.protocol.JARVISCanvasCommand
import ai.jarvis.app.protocol.JARVISCameraCommand
import ai.jarvis.app.protocol.JARVISCapability
import ai.jarvis.app.protocol.JARVISCallLogCommand
import ai.jarvis.app.protocol.JARVISContactsCommand
import ai.jarvis.app.protocol.JARVISDeviceCommand
import ai.jarvis.app.protocol.JARVISLocationCommand
import ai.jarvis.app.protocol.JARVISMotionCommand
import ai.jarvis.app.protocol.JARVISNotificationsCommand
import ai.jarvis.app.protocol.JARVISPhotosCommand
import ai.jarvis.app.protocol.JARVISSmsCommand
import ai.jarvis.app.protocol.JARVISSystemCommand

data class NodeRuntimeFlags(
  val cameraEnabled: Boolean,
  val locationEnabled: Boolean,
  val smsAvailable: Boolean,
  val voiceWakeEnabled: Boolean,
  val motionActivityAvailable: Boolean,
  val motionPedometerAvailable: Boolean,
  val debugBuild: Boolean,
)

enum class InvokeCommandAvailability {
  Always,
  CameraEnabled,
  LocationEnabled,
  SmsAvailable,
  MotionActivityAvailable,
  MotionPedometerAvailable,
  DebugBuild,
}

enum class NodeCapabilityAvailability {
  Always,
  CameraEnabled,
  LocationEnabled,
  SmsAvailable,
  VoiceWakeEnabled,
  MotionAvailable,
}

data class NodeCapabilitySpec(
  val name: String,
  val availability: NodeCapabilityAvailability = NodeCapabilityAvailability.Always,
)

data class InvokeCommandSpec(
  val name: String,
  val requiresForeground: Boolean = false,
  val availability: InvokeCommandAvailability = InvokeCommandAvailability.Always,
)

object InvokeCommandRegistry {
  val capabilityManifest: List<NodeCapabilitySpec> =
    listOf(
      NodeCapabilitySpec(name = JARVISCapability.Canvas.rawValue),
      NodeCapabilitySpec(name = JARVISCapability.Device.rawValue),
      NodeCapabilitySpec(name = JARVISCapability.Notifications.rawValue),
      NodeCapabilitySpec(name = JARVISCapability.System.rawValue),
      NodeCapabilitySpec(
        name = JARVISCapability.Camera.rawValue,
        availability = NodeCapabilityAvailability.CameraEnabled,
      ),
      NodeCapabilitySpec(
        name = JARVISCapability.Sms.rawValue,
        availability = NodeCapabilityAvailability.SmsAvailable,
      ),
      NodeCapabilitySpec(
        name = JARVISCapability.VoiceWake.rawValue,
        availability = NodeCapabilityAvailability.VoiceWakeEnabled,
      ),
      NodeCapabilitySpec(
        name = JARVISCapability.Location.rawValue,
        availability = NodeCapabilityAvailability.LocationEnabled,
      ),
      NodeCapabilitySpec(name = JARVISCapability.Photos.rawValue),
      NodeCapabilitySpec(name = JARVISCapability.Contacts.rawValue),
      NodeCapabilitySpec(name = JARVISCapability.Calendar.rawValue),
      NodeCapabilitySpec(
        name = JARVISCapability.Motion.rawValue,
        availability = NodeCapabilityAvailability.MotionAvailable,
      ),
      NodeCapabilitySpec(name = JARVISCapability.CallLog.rawValue),
    )

  val all: List<InvokeCommandSpec> =
    listOf(
      InvokeCommandSpec(
        name = JARVISCanvasCommand.Present.rawValue,
        requiresForeground = true,
      ),
      InvokeCommandSpec(
        name = JARVISCanvasCommand.Hide.rawValue,
        requiresForeground = true,
      ),
      InvokeCommandSpec(
        name = JARVISCanvasCommand.Navigate.rawValue,
        requiresForeground = true,
      ),
      InvokeCommandSpec(
        name = JARVISCanvasCommand.Eval.rawValue,
        requiresForeground = true,
      ),
      InvokeCommandSpec(
        name = JARVISCanvasCommand.Snapshot.rawValue,
        requiresForeground = true,
      ),
      InvokeCommandSpec(
        name = JARVISCanvasA2UICommand.Push.rawValue,
        requiresForeground = true,
      ),
      InvokeCommandSpec(
        name = JARVISCanvasA2UICommand.PushJSONL.rawValue,
        requiresForeground = true,
      ),
      InvokeCommandSpec(
        name = JARVISCanvasA2UICommand.Reset.rawValue,
        requiresForeground = true,
      ),
      InvokeCommandSpec(
        name = JARVISSystemCommand.Notify.rawValue,
      ),
      InvokeCommandSpec(
        name = JARVISCameraCommand.List.rawValue,
        requiresForeground = true,
        availability = InvokeCommandAvailability.CameraEnabled,
      ),
      InvokeCommandSpec(
        name = JARVISCameraCommand.Snap.rawValue,
        requiresForeground = true,
        availability = InvokeCommandAvailability.CameraEnabled,
      ),
      InvokeCommandSpec(
        name = JARVISCameraCommand.Clip.rawValue,
        requiresForeground = true,
        availability = InvokeCommandAvailability.CameraEnabled,
      ),
      InvokeCommandSpec(
        name = JARVISLocationCommand.Get.rawValue,
        availability = InvokeCommandAvailability.LocationEnabled,
      ),
      InvokeCommandSpec(
        name = JARVISDeviceCommand.Status.rawValue,
      ),
      InvokeCommandSpec(
        name = JARVISDeviceCommand.Info.rawValue,
      ),
      InvokeCommandSpec(
        name = JARVISDeviceCommand.Permissions.rawValue,
      ),
      InvokeCommandSpec(
        name = JARVISDeviceCommand.Health.rawValue,
      ),
      InvokeCommandSpec(
        name = JARVISNotificationsCommand.List.rawValue,
      ),
      InvokeCommandSpec(
        name = JARVISNotificationsCommand.Actions.rawValue,
      ),
      InvokeCommandSpec(
        name = JARVISPhotosCommand.Latest.rawValue,
      ),
      InvokeCommandSpec(
        name = JARVISContactsCommand.Search.rawValue,
      ),
      InvokeCommandSpec(
        name = JARVISContactsCommand.Add.rawValue,
      ),
      InvokeCommandSpec(
        name = JARVISCalendarCommand.Events.rawValue,
      ),
      InvokeCommandSpec(
        name = JARVISCalendarCommand.Add.rawValue,
      ),
      InvokeCommandSpec(
        name = JARVISMotionCommand.Activity.rawValue,
        availability = InvokeCommandAvailability.MotionActivityAvailable,
      ),
      InvokeCommandSpec(
        name = JARVISMotionCommand.Pedometer.rawValue,
        availability = InvokeCommandAvailability.MotionPedometerAvailable,
      ),
      InvokeCommandSpec(
        name = JARVISSmsCommand.Send.rawValue,
        availability = InvokeCommandAvailability.SmsAvailable,
      ),
      InvokeCommandSpec(
        name = JARVISCallLogCommand.Search.rawValue,
      ),
      InvokeCommandSpec(
        name = "debug.logs",
        availability = InvokeCommandAvailability.DebugBuild,
      ),
      InvokeCommandSpec(
        name = "debug.ed25519",
        availability = InvokeCommandAvailability.DebugBuild,
      ),
    )

  private val byNameInternal: Map<String, InvokeCommandSpec> = all.associateBy { it.name }

  fun find(command: String): InvokeCommandSpec? = byNameInternal[command]

  fun advertisedCapabilities(flags: NodeRuntimeFlags): List<String> {
    return capabilityManifest
      .filter { spec ->
        when (spec.availability) {
          NodeCapabilityAvailability.Always -> true
          NodeCapabilityAvailability.CameraEnabled -> flags.cameraEnabled
          NodeCapabilityAvailability.LocationEnabled -> flags.locationEnabled
          NodeCapabilityAvailability.SmsAvailable -> flags.smsAvailable
          NodeCapabilityAvailability.VoiceWakeEnabled -> flags.voiceWakeEnabled
          NodeCapabilityAvailability.MotionAvailable -> flags.motionActivityAvailable || flags.motionPedometerAvailable
        }
      }
      .map { it.name }
  }

  fun advertisedCommands(flags: NodeRuntimeFlags): List<String> {
    return all
      .filter { spec ->
        when (spec.availability) {
          InvokeCommandAvailability.Always -> true
          InvokeCommandAvailability.CameraEnabled -> flags.cameraEnabled
          InvokeCommandAvailability.LocationEnabled -> flags.locationEnabled
          InvokeCommandAvailability.SmsAvailable -> flags.smsAvailable
          InvokeCommandAvailability.MotionActivityAvailable -> flags.motionActivityAvailable
          InvokeCommandAvailability.MotionPedometerAvailable -> flags.motionPedometerAvailable
          InvokeCommandAvailability.DebugBuild -> flags.debugBuild
        }
      }
      .map { it.name }
  }
}
