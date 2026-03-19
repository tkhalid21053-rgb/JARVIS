package ai.jarvis.app.node

import ai.jarvis.app.protocol.JARVISCalendarCommand
import ai.jarvis.app.protocol.JARVISCameraCommand
import ai.jarvis.app.protocol.JARVISCallLogCommand
import ai.jarvis.app.protocol.JARVISCapability
import ai.jarvis.app.protocol.JARVISContactsCommand
import ai.jarvis.app.protocol.JARVISDeviceCommand
import ai.jarvis.app.protocol.JARVISLocationCommand
import ai.jarvis.app.protocol.JARVISMotionCommand
import ai.jarvis.app.protocol.JARVISNotificationsCommand
import ai.jarvis.app.protocol.JARVISPhotosCommand
import ai.jarvis.app.protocol.JARVISSmsCommand
import ai.jarvis.app.protocol.JARVISSystemCommand
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class InvokeCommandRegistryTest {
  private val coreCapabilities =
    setOf(
      JARVISCapability.Canvas.rawValue,
      JARVISCapability.Device.rawValue,
      JARVISCapability.Notifications.rawValue,
      JARVISCapability.System.rawValue,
      JARVISCapability.Photos.rawValue,
      JARVISCapability.Contacts.rawValue,
      JARVISCapability.Calendar.rawValue,
      JARVISCapability.CallLog.rawValue,
    )

  private val optionalCapabilities =
    setOf(
      JARVISCapability.Camera.rawValue,
      JARVISCapability.Location.rawValue,
      JARVISCapability.Sms.rawValue,
      JARVISCapability.VoiceWake.rawValue,
      JARVISCapability.Motion.rawValue,
    )

  private val coreCommands =
    setOf(
      JARVISDeviceCommand.Status.rawValue,
      JARVISDeviceCommand.Info.rawValue,
      JARVISDeviceCommand.Permissions.rawValue,
      JARVISDeviceCommand.Health.rawValue,
      JARVISNotificationsCommand.List.rawValue,
      JARVISNotificationsCommand.Actions.rawValue,
      JARVISSystemCommand.Notify.rawValue,
      JARVISPhotosCommand.Latest.rawValue,
      JARVISContactsCommand.Search.rawValue,
      JARVISContactsCommand.Add.rawValue,
      JARVISCalendarCommand.Events.rawValue,
      JARVISCalendarCommand.Add.rawValue,
      JARVISCallLogCommand.Search.rawValue,
    )

  private val optionalCommands =
    setOf(
      JARVISCameraCommand.Snap.rawValue,
      JARVISCameraCommand.Clip.rawValue,
      JARVISCameraCommand.List.rawValue,
      JARVISLocationCommand.Get.rawValue,
      JARVISMotionCommand.Activity.rawValue,
      JARVISMotionCommand.Pedometer.rawValue,
      JARVISSmsCommand.Send.rawValue,
    )

  private val debugCommands = setOf("debug.logs", "debug.ed25519")

  @Test
  fun advertisedCapabilities_respectsFeatureAvailability() {
    val capabilities = InvokeCommandRegistry.advertisedCapabilities(defaultFlags())

    assertContainsAll(capabilities, coreCapabilities)
    assertMissingAll(capabilities, optionalCapabilities)
  }

  @Test
  fun advertisedCapabilities_includesFeatureCapabilitiesWhenEnabled() {
    val capabilities =
      InvokeCommandRegistry.advertisedCapabilities(
        defaultFlags(
          cameraEnabled = true,
          locationEnabled = true,
          smsAvailable = true,
          voiceWakeEnabled = true,
          motionActivityAvailable = true,
          motionPedometerAvailable = true,
        ),
      )

    assertContainsAll(capabilities, coreCapabilities + optionalCapabilities)
  }

  @Test
  fun advertisedCommands_respectsFeatureAvailability() {
    val commands = InvokeCommandRegistry.advertisedCommands(defaultFlags())

    assertContainsAll(commands, coreCommands)
    assertMissingAll(commands, optionalCommands + debugCommands)
  }

  @Test
  fun advertisedCommands_includesFeatureCommandsWhenEnabled() {
    val commands =
      InvokeCommandRegistry.advertisedCommands(
        defaultFlags(
          cameraEnabled = true,
          locationEnabled = true,
          smsAvailable = true,
          motionActivityAvailable = true,
          motionPedometerAvailable = true,
          debugBuild = true,
        ),
      )

    assertContainsAll(commands, coreCommands + optionalCommands + debugCommands)
  }

  @Test
  fun advertisedCommands_onlyIncludesSupportedMotionCommands() {
    val commands =
      InvokeCommandRegistry.advertisedCommands(
        NodeRuntimeFlags(
          cameraEnabled = false,
          locationEnabled = false,
          smsAvailable = false,
          voiceWakeEnabled = false,
          motionActivityAvailable = true,
          motionPedometerAvailable = false,
          debugBuild = false,
        ),
      )

    assertTrue(commands.contains(JARVISMotionCommand.Activity.rawValue))
    assertFalse(commands.contains(JARVISMotionCommand.Pedometer.rawValue))
  }

  private fun defaultFlags(
    cameraEnabled: Boolean = false,
    locationEnabled: Boolean = false,
    smsAvailable: Boolean = false,
    voiceWakeEnabled: Boolean = false,
    motionActivityAvailable: Boolean = false,
    motionPedometerAvailable: Boolean = false,
    debugBuild: Boolean = false,
  ): NodeRuntimeFlags =
    NodeRuntimeFlags(
      cameraEnabled = cameraEnabled,
      locationEnabled = locationEnabled,
      smsAvailable = smsAvailable,
      voiceWakeEnabled = voiceWakeEnabled,
      motionActivityAvailable = motionActivityAvailable,
      motionPedometerAvailable = motionPedometerAvailable,
      debugBuild = debugBuild,
    )

  private fun assertContainsAll(actual: List<String>, expected: Set<String>) {
    expected.forEach { value -> assertTrue(actual.contains(value)) }
  }

  private fun assertMissingAll(actual: List<String>, forbidden: Set<String>) {
    forbidden.forEach { value -> assertFalse(actual.contains(value)) }
  }
}
