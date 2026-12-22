# Using ZStream in the car

> ⚠️ **Safety:** watch video only when the car is **parked**, or let a **passenger** use it. The car may block
> video while you drive. That is a safety feature, so don't try to get around it.

**Contents:** [Start a mirror](#start-a-mirror) · [The buttons on the car screen](#the-buttons-on-the-car-screen) ·
[Switch to another app](#switch-to-another-app) · [Stop](#stop) · [Tips](#tips) · [Updating](#updating) ·
[Troubleshooting](#troubleshooting)

## Start a mirror

1. Connect your phone to the car as usual, so Android Auto starts.
2. **Unlock your phone.** Android Auto can't start a mirror while the phone is locked.
3. On the car screen, open the Android Auto app list and tap **ZStream Mirror** (orange icon, shows next to
   your map) or **FS ZStream Mirror** (full screen).

   ![ZStream icons on the car screen](images/using-01-car-icons.png)

   *The map in these pictures is a made-up placeholder, and other apps are hidden.*

4. On the **phone**, Android shows **Choose app to share**. Tap the app you want on the car screen,
   for example YouTube.
   - Some phones first ask whether to share **one app** or the **entire screen**. If ZStream's
     Accessibility permission is on, ZStream answers that question for you.
   - If nothing appears on the phone, check that it is unlocked and the screen is on.
   - ⚠️ **Don't close this list without picking an app** (for example with the Back button). ZStream
     can't show it again until Android Auto reconnects. If it happens, see
     [Troubleshooting](#troubleshooting).

   ![Share screen question on the phone](images/using-02-share-question.png)

   *The open-app previews in this picture are mock-ups.*

5. The phone turns sideways and the app appears on the car screen. Now you can control it from the car's
   touch screen.
   - If the car screen stays **black**, look at the phone. ZStream may have opened its own list of apps
     on top. Tap your app in that list (for example YouTube), and it appears in the car.

> The very first time, the phone may open the permission pages from
> [Install step 10](INSTALL.md#10-give-zstream-its-permissions) one by one. Turn each one on, then go back.

## The buttons on the car screen

In **ZStream Mirror**, tap an empty (black) part of the car screen to show the buttons. They hide again
after 5 seconds.

![Fill/Fit, Home and Back buttons](images/using-03-toolbar.png)

| Button | What it does |
|---|---|
| ① **Fill / Fit** | **Fill** zooms in so the picture fills the space, and the left and right edges are cut off. **Fit** shows the whole phone picture, with black bars. ZStream remembers your choice. |
| ② **Home** | Opens ZStream's list of apps on the phone. Press it again, or hold it, for the phone's home screen. The car only shows the app you shared, so you will mostly use Back. |
| ③ **Back** | Same as the phone's back button. |

## Switch to another app

ZStream mirrors **one app at a time**. To show a different app:

1. On the **phone**, stop the current share. Pull down the notification panel and tap **Stop** on the
   screen-sharing notice, or tap the sharing icon in the status bar.
2. On the **car screen**, tap another Android Auto icon (for example your map), then tap **ZStream Mirror**
   again.
3. Pick the new app on the phone.

## Stop

Unplug the phone. To stop without unplugging, tap **Stop** on the phone's screen-sharing notice.
When sharing stops, ZStream puts the phone's screen rotation back to how it was.

## Tips

- **Keep the phone unlocked** when you start a mirror. Once it is running, ZStream keeps the screen awake.
- **Samsung Flow / Link to Windows:** close them before you start. They take over screen sharing, and the car
  screen goes black.
- **Mobile data:** streaming video uses your phone's mobile data.

## Updating

When a new version comes out, ZStream tells you the next time you open it on your phone (it checks at most
once a day):

![Update notice](images/using-04-update-notice.png)

1. Tap **OK**. The download page opens.
2. Download the new **`ZStream-…-arm64.apk`**, like in [Install step 2](INSTALL.md#2-download-zstream).
3. Pause Play Protect (and Auto Blocker on Samsung) again: [Install steps 4–5](INSTALL.md#4-pause-play-protect-for-a-few-minutes).
4. Install it with **KingInstaller**, exactly like [Install step 7](INSTALL.md#7-install-zstream-with-kinginstaller).
   Android asks about an **update**: tap **Update**. You **don't** need to uninstall first, and your
   settings are kept.
5. Switch Play Protect and Auto Blocker back on.
6. **Check Accessibility:** after an update Android sometimes turns ZStream's Accessibility off. Open
   **Settings** › **Accessibility** › **Installed apps** › **ZStream Auto** and turn it on again if needed.

> **Important:** always update with **KingInstaller**. If you tap the APK and install it with Android's normal
> installer, Android Auto stops showing ZStream. If that happens, install the same APK again with KingInstaller.

To turn the update check off: open ZStream on the phone › **Settings** › **Other** › switch off
**Check for updates on startup**.

## Troubleshooting

**The ZStream icons aren't in Android Auto (Customise Launcher)**
- ZStream must be installed with KingInstaller. Check [Install step 8](INSTALL.md#8-check-that-it-worked):
  it must say *"App installed from Google Play Store"*. If not, uninstall ZStream Auto and install it again
  with KingInstaller.
- Tick **Unknown sources** in Android Auto's Developer settings ([Install step 11b](INSTALL.md#b-only-if-the-icons-are-missing-unknown-sources)).
- Restart the phone, then check again.

**"App not installed" when updating**
- Your ZStream came from a different build, signed with a different key. Uninstall ZStream Auto, then install
  the new APK with KingInstaller. You will need to redo [step 10](INSTALL.md#10-give-zstream-its-permissions)
  and [step 11](INSTALL.md#11-set-up-android-auto).

**The car shows "Unlock the phone and grant the requested permissions"**
- Unlock the phone and look at it. Either a permission page or the "share" question is waiting for you.

  ![Unlock the phone message on the car screen](images/using-05-unlock-message.png)

**I closed "Choose app to share" by mistake, or the car says "Screen capture request rejected"**
- ZStream can't show the list again on the same connection.
- Fastest fix: disconnect Android Auto and connect again. Unplug the phone's cable and plug it back in
  (wireless Android Auto: turn the phone's Bluetooth off and on). Then tap **ZStream Mirror** again, and
  the list comes back.
- Don't force-stop ZStream to fix this. See the next item.

**The mirror doesn't start, or taps on the car screen do nothing**
- Check that ZStream Auto's **Accessibility** is still on. Android can switch it off after an update, or
  after ZStream is force-stopped (**Settings** › **Apps** › **ZStream Auto** › **Force stop**). Turn it
  back on ([Install step 10b](INSTALL.md#b-accessibility)).
- Then disconnect Android Auto, connect again, and start the Mirror again.
- Make sure the phone is unlocked when you start the Mirror.

**The car screen is black**
- Look at the phone. If it shows ZStream's list of apps, tap the app you shared.
- Close Samsung Flow / Link to Windows, if they are running.
- If you used **ZStream Auto**: it is experimental and can show a black screen on some cars. Use
  **ZStream Mirror** instead.
- Start the Mirror again.

**The share question isn't answered automatically**
- ZStream's Accessibility permission is off, which often happens after an update or a force stop. Turn it back on
  ([Install step 10b](INSTALL.md#b-accessibility)).
- Make sure the phone screen is on and unlocked.

**I can't turn on Accessibility: "Restricted setting" or "App was denied access"**
- Do [Install step 10a](INSTALL.md#a-allow-restricted-settings-needed-for-accessibility) first.

**The phone stays sideways after using ZStream**
- Pull down the quick panel and tap **Auto rotate** (or **Portrait**) to put it back.

**Something else?** Open an issue: https://github.com/lelelolo/ZStream/issues. Say which phone, Android
version and car you have.
