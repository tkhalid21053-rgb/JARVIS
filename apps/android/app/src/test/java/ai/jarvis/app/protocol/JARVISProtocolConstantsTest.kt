package ai.jarvis.app.protocol

import org.junit.Assert.assertEquals
import org.junit.Test

class JARVISProtocolConstantsTest {
  @Test
  fun canvasCommandsUseStableStrings() {
    assertEquals("canvas.present", JARVISCanvasCommand.Present.rawValue)
    assertEquals("canvas.hide", JARVISCanvasCommand.Hide.rawValue)
    assertEquals("canvas.navigate", JARVISCanvasCommand.Navigate.rawValue)
    assertEquals("canvas.eval", JARVISCanvasCommand.Eval.rawValue)
    assertEquals("canvas.snapshot", JARVISCanvasCommand.Snapshot.rawValue)
  }

  @Test
  fun a2uiCommandsUseStableStrings() {
    assertEquals("canvas.a2ui.push", JARVISCanvasA2UICommand.Push.rawValue)
    assertEquals("canvas.a2ui.pushJSONL", JARVISCanvasA2UICommand.PushJSONL.rawValue)
    assertEquals("canvas.a2ui.reset", JARVISCanvasA2UICommand.Reset.rawValue)
  }

  @Test
  fun capabilitiesUseStableStrings() {
    assertEquals("canvas", JARVISCapability.Canvas.rawValue)
    assertEquals("camera", JARVISCapability.Camera.rawValue)
    assertEquals("voiceWake", JARVISCapability.VoiceWake.rawValue)
    assertEquals("location", JARVISCapability.Location.rawValue)
    assertEquals("sms", JARVISCapability.Sms.rawValue)
    assertEquals("device", JARVISCapability.Device.rawValue)
    assertEquals("notifications", JARVISCapability.Notifications.rawValue)
    assertEquals("system", JARVISCapability.System.rawValue)
    assertEquals("photos", JARVISCapability.Photos.rawValue)
    assertEquals("contacts", JARVISCapability.Contacts.rawValue)
    assertEquals("calendar", JARVISCapability.Calendar.rawValue)
    assertEquals("motion", JARVISCapability.Motion.rawValue)
    assertEquals("callLog", JARVISCapability.CallLog.rawValue)
  }

  @Test
  fun cameraCommandsUseStableStrings() {
    assertEquals("camera.list", JARVISCameraCommand.List.rawValue)
    assertEquals("camera.snap", JARVISCameraCommand.Snap.rawValue)
    assertEquals("camera.clip", JARVISCameraCommand.Clip.rawValue)
  }

  @Test
  fun notificationsCommandsUseStableStrings() {
    assertEquals("notifications.list", JARVISNotificationsCommand.List.rawValue)
    assertEquals("notifications.actions", JARVISNotificationsCommand.Actions.rawValue)
  }

  @Test
  fun deviceCommandsUseStableStrings() {
    assertEquals("device.status", JARVISDeviceCommand.Status.rawValue)
    assertEquals("device.info", JARVISDeviceCommand.Info.rawValue)
    assertEquals("device.permissions", JARVISDeviceCommand.Permissions.rawValue)
    assertEquals("device.health", JARVISDeviceCommand.Health.rawValue)
  }

  @Test
  fun systemCommandsUseStableStrings() {
    assertEquals("system.notify", JARVISSystemCommand.Notify.rawValue)
  }

  @Test
  fun photosCommandsUseStableStrings() {
    assertEquals("photos.latest", JARVISPhotosCommand.Latest.rawValue)
  }

  @Test
  fun contactsCommandsUseStableStrings() {
    assertEquals("contacts.search", JARVISContactsCommand.Search.rawValue)
    assertEquals("contacts.add", JARVISContactsCommand.Add.rawValue)
  }

  @Test
  fun calendarCommandsUseStableStrings() {
    assertEquals("calendar.events", JARVISCalendarCommand.Events.rawValue)
    assertEquals("calendar.add", JARVISCalendarCommand.Add.rawValue)
  }

  @Test
  fun motionCommandsUseStableStrings() {
    assertEquals("motion.activity", JARVISMotionCommand.Activity.rawValue)
    assertEquals("motion.pedometer", JARVISMotionCommand.Pedometer.rawValue)
  }

  @Test
  fun callLogCommandsUseStableStrings() {
    assertEquals("callLog.search", JARVISCallLogCommand.Search.rawValue)
  }
}
