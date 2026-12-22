**English** | [繁體中文](README.zh-TW.md)

# ZStream

> **ZStream is an unofficial Android Auto edition of [Fermata Media Player](https://github.com/AndreyPavlenko/Fermata)
> by [Andrey Pavlenko](https://github.com/AndreyPavlenko).**
>
> Almost everything in this app is Fermata's work: the media player, the Android Auto integration and the
> screen mirroring. ZStream only adds a few small changes for Zeekr head units, plus a step-by-step guide.
> Like Fermata, ZStream is free and open source under the [GPL-3.0 licence](LICENSE).
>
> ZStream is **not affiliated with Zeekr, Google or Fermata's author**. Please report ZStream problems
> [here](https://github.com/lelelolo/ZStream/issues), not to the Fermata project.

[![Download the latest APK](https://img.shields.io/github/v/release/lelelolo/ZStream?label=Download%20APK&logo=github&style=for-the-badge)](https://github.com/lelelolo/ZStream/releases/latest)

## What it does

ZStream puts an app from your phone (for example YouTube) on your car's Android Auto screen.
It was tested on a **Zeekr 7X** with a Samsung Galaxy phone on Android 17 (One UI 9).

After installing, you get three icons in Android Auto:

| Icon | What it does |
|---|---|
| **ZStream Mirror** (orange) | Shows one phone app in the Android Auto split screen, next to your map. |
| **FS ZStream Mirror** | The same, but full screen. |
| **ZStream Auto** | Fermata's own car screen, with its built-in YouTube and web browser. *Experimental:* on the Zeekr it has shown a black screen before. If that happens, use the Mirror icons. |

The Mirror icons show **one phone app at a time**. To show a different app, start the Mirror again and pick
the other app.

## ⚠️ Safety first

Watch video only when the car is **parked**, or let a **passenger** use it. Your car may block video while
driving. That is a safety feature, so don't try to get around it. Always follow your local laws.

## Contents

- **[Install ZStream](#install-zstream)** (about 20 minutes, once)
  1. [What you need](#1-what-you-need)
  2. [Download ZStream](#2-download-zstream)
  3. [Download KingInstaller](#3-download-kinginstaller)
  4. [Pause Play Protect](#4-pause-play-protect-for-a-few-minutes)
  5. [Samsung only: pause Auto Blocker](#5-samsung-only-pause-auto-blocker)
  6. [Install KingInstaller](#6-install-kinginstaller)
  7. [Install ZStream with KingInstaller](#7-install-zstream-with-kinginstaller)
  8. [Check that it worked](#8-check-that-it-worked)
  9. [Switch Play Protect and Auto Blocker back on](#9-switch-play-protect-and-auto-blocker-back-on)
  10. [Give ZStream its permissions](#10-give-zstream-its-permissions)
  11. [Set up Android Auto](#11-set-up-android-auto)
- **[Use it in the car](#use-it-in-the-car)**: [start a mirror](#start-a-mirror) ·
  [the buttons](#the-buttons-on-the-car-screen) · [switch app](#switch-to-another-app) · [stop](#stop) · [tips](#tips)
- **[Updating](#updating)**
- **[Troubleshooting](#troubleshooting)**
- **[About ZStream](#about-zstream)**: changes, building, credits

---

## Install ZStream

This guide is written for people who have never installed an app from outside the Play Store.
It takes about **20 minutes**. Do it at home on Wi-Fi, not in the car.

> **Why so many steps?** Android Auto only shows apps that came from the Play Store. ZStream isn't on the
> Play Store, so we use a free helper app called **KingInstaller**. It installs ZStream so that Android Auto
> accepts it. Some of Android's safety features have to be paused for a few minutes while you install it.
> You switch them back on at the end.

Menu names below are from a **Samsung** phone (One UI). Other phones use very similar names, and the
pictures come from a plain Android phone, so yours may look a little different.
A red box in a picture shows what to tap.

On the phone, ZStream's app name is **ZStream Auto**. Look for that name in Settings.

### 1. What you need

- An Android phone with **Android 9 or newer** (64-bit; almost every phone made since 2019). It was tested on Android 17.
- **Android Auto** working with your car already (wired or wireless).
- About **200 MB** of free space.
- A Wi-Fi connection (the ZStream file is about 124 MB).

### 2. Download ZStream

1. On your phone, open this link in Chrome:
   **https://github.com/lelelolo/ZStream/releases/latest**
2. Scroll down to **Assets** and tap **`ZStream-…-arm64.apk`**, for example `ZStream-2.0.3-zs1-arm64.apk`.
3. If Chrome warns that *"this type of file can harm your device"*, tap **Download anyway**.
   The file goes into your phone's **Downloads** folder.

### 3. Download KingInstaller

1. Open **https://github.com/fcaronte/KingInstaller/releases/latest**
2. Under **Assets**, tap **`KingInstaller-v….apk`** (it is small, about 3 MB).
   Tap **Download anyway** if Chrome asks.

KingInstaller is a free, open-source app made by fcaronte. ZStream's author didn't make it.
This guide was tested with KingInstaller **v2.6.3**.

### 4. Pause Play Protect (for a few minutes)

Play Protect can block or remove apps that don't come from the Play Store.

1. Open the **Play Store** app.
2. Tap your **profile picture** (top right), then **Play Protect**.
3. Tap the **⚙ gear** (top right).

   ![Play Protect page, gear at top right](docs/images/install-04a-play-protect.png)

4. Turn **off** **Scan apps with Play Protect**.

   ![Scan apps with Play Protect switch](docs/images/install-04b-play-protect-settings.png)

5. Android asks *"Turn off app scanning?"*. Tap **Turn off**.

   ![Turn off app scanning](docs/images/install-04c-play-protect-turn-off.png)

You will turn this back on in [step 9](#9-switch-play-protect-and-auto-blocker-back-on).

### 5. Samsung only: pause Auto Blocker

Newer Samsung phones have **Auto Blocker**, which blocks every app from outside the official stores.

1. Open **Settings** › **Security and privacy** › **Auto Blocker**.
2. Turn it **off**.

   ![Auto Blocker switch](docs/images/install-05-auto-blocker.png)

If your phone has no Auto Blocker, skip this step.

### 6. Install KingInstaller

1. Open the **My Files** app (Samsung) or **Files** app, then **Downloads**.
2. Tap **`KingInstaller-v….apk`**.
3. The first time, Android says your phone *"isn't allowed to install unknown apps from this source"*.
   Tap **Settings**.

   ![Not allowed to install unknown apps](docs/images/install-06a-unknown-prompt.png)

4. Turn on **Allow from this source**, then go **back**. The page names the app you opened the file
   with (My Files, Files, Chrome or Download Manager).

   ![Allow from this source](docs/images/install-06b-allow-source.png)

5. Android asks *"Do you want to install this app?"*. Tap **Install**. When it finishes, tap **Open**.

   ![Install KingInstaller](docs/images/install-06c-install.png)

### 7. Install ZStream with KingInstaller

This is the important step. Use KingInstaller, **not** the Files app. If you install ZStream by tapping the
file in Files, Android Auto won't show it.

![KingInstaller main screen](docs/images/install-07a-kinginstaller.png)

The numbers in the picture match the steps below.

1. Open **KingInstaller**.
2. Tap **Select APK to install:** ①. In the list, tap **`ZStream-…-arm64.apk`**. If you don't see it,
   open **Downloads** from the ☰ menu. The file name now shows under the button.

   ![Pick the ZStream file](docs/images/install-07b-pick-apk.png)

3. Under **Installation Method**, leave **Root** and **Shizuku** both **off** ②.
4. Tap **Install as king** ③.
5. The first time, Android opens **Install unknown apps** for KingInstaller. Turn on
   **Allow from this source**, go **back**, then tap **Install as king** again.

   ![Allow KingInstaller to install apps](docs/images/install-07c-allow-kinginstaller.png)

6. Android asks *"ZStream Auto. Do you want to install this app?"*. Tap **Install**.
   If an older ZStream is already on the phone, Android asks about an **update** instead. Tap **Update**.

   ![Install ZStream Auto](docs/images/install-07d-confirm.png)

7. Wait about a minute. The file is big. Android tells you when the app is installed.

**If KingInstaller shows red text.** After the install, KingInstaller shows a message under
*Welcome to Installer!*. If it is red and says **"might NOT be AA compatible"**, the method didn't work on
your phone:

![KingInstaller warning: might NOT be AA compatible](docs/images/install-07e-kinginstaller-warning.png)

Uninstall ZStream Auto, then follow the **Shizuku** method in the
[KingInstaller instructions](https://github.com/fcaronte/KingInstaller#readme).
The normal method above worked on the Samsung phone ZStream was tested with.

### 8. Check that it worked

1. Open **Settings** › **Apps** › **ZStream Auto**.
2. Scroll to the bottom. Under **App details in store** it must say
   **"App installed from Google Play Store"**.

If it says *"Package installer"* or something else, Android Auto won't show ZStream. Uninstall ZStream Auto
and do [step 7](#7-install-zstream-with-kinginstaller) again.

### 9. Switch Play Protect and Auto Blocker back on

- **Play Store** › profile picture › **Play Protect** › ⚙ › turn **on** "Scan apps with Play Protect".
- **Samsung:** **Settings** › **Security and privacy** › **Auto Blocker** › turn it **on**.

Play Protect may warn you about ZStream later, because it doesn't know the app. If it does, choose to
**keep** the app. Don't tap **Uninstall**.

### 10. Give ZStream its permissions

ZStream needs four permissions to mirror your phone to the car. Do this now, at home. If you skip it, the
phone opens these pages one by one the first time you start a Mirror in the car.

#### 10a. Allow restricted settings (needed for Accessibility)

Android hides some settings from apps that didn't come from an app store. Your phone may not do this. If
it doesn't, go straight to [10b](#10b-accessibility).

1. Open **Settings** › **Accessibility** › **Installed apps** (other phones: **Downloaded apps**) ›
   **ZStream Auto**, and try to turn it on.
2. If Android shows **"Restricted setting"** or **"App was denied access"**, tap **OK** or **Close**.

   ![App was denied access](docs/images/install-10a-denied.png)

3. Open **Settings** › **Apps** › **ZStream Auto**, tap **⋮** (top right), then
   **Allow restricted settings**. Confirm with your PIN or fingerprint.

   ![Allow restricted settings](docs/images/install-10a-allow-restricted.png)

#### 10b. Accessibility

ZStream uses Accessibility to tap the **Start now** button for you when you start a Mirror, and to send
your taps on the car screen to the phone. That includes the Home and Back buttons.

1. **Settings** › **Accessibility** › **Installed apps** (other phones: **Downloaded apps**) ›
   **ZStream Auto**.
2. Turn on **Use ZStream Auto**.

   ![Use ZStream Auto](docs/images/install-10b-accessibility.png)

3. Android warns that this gives the app **full control of your device**. It shows this warning for
   every Accessibility app. Tap **Allow**.

   ![Allow full control](docs/images/install-10b-accessibility-allow.png)

> Android may switch this off again after you update ZStream, or after ZStream is force-stopped. If the
> mirror doesn't start, check this setting first.

#### 10c. Appear on top

**Settings** › **Apps** › **ZStream Auto** › **Appear on top** › **on**.
Other phones call this *Display over other apps*.

![Allow display over other apps](docs/images/install-10c-display-over-apps.png)

#### 10d. Change system settings

ZStream turns the phone sideways while mirroring, so the car gets a wide picture. It puts the setting back
when you stop.

**Settings** › **Apps** › **ZStream Auto** › **Change system settings** › **on**.
Other phones call this *Modify system settings*.

![Allow modifying system settings](docs/images/install-10d-modify-system-settings.png)

### 11. Set up Android Auto

#### 11a. Show the ZStream icons in the car

1. Open **Settings** › **Connected devices** › **Android Auto**.
   On other phones, search Settings for *Android Auto*.
2. Tap **Customise Launcher**.
3. Tick **FS ZStream Mirror**, **ZStream Auto** and **ZStream Mirror**.
   You can drag them higher in the list so they come first in the car.

   ![ZStream icons in Customise Launcher](docs/images/install-11a-aa-launcher.png)

If the three ZStream icons are in this list, **everything is installed correctly**. 🎉

#### 11b. Only if the icons are missing: Unknown sources

On the tested phone this wasn't needed. Do it only if the ZStream icons are missing from
Customise Launcher or from the car screen.

1. In the Android Auto settings, scroll to the bottom and tap **Version** **10 times**.
   When asked *"Allow development settings?"*, tap **OK**.

   ![Android Auto version](docs/images/install-11b-aa-version.png)

2. Tap **⋮** (top right) › **Developer settings**.

   ![Developer settings in the ⋮ menu](docs/images/install-11b-aa-menu.png)

3. Scroll down and tick **Unknown sources**.

   ![Unknown sources](docs/images/install-11c-aa-unknown-sources.png)

4. Go back to **Customise Launcher** and tick the ZStream icons.

Still missing? Check [step 8](#8-check-that-it-worked), then see [Troubleshooting](#troubleshooting).

---

## Use it in the car

### Start a mirror

1. Connect your phone to the car as usual, so Android Auto starts.
2. **Unlock your phone.** Android Auto can't start a mirror while the phone is locked.
3. On the car screen, open the Android Auto app list and tap **ZStream Mirror** (orange icon, shows next to
   your map) or **FS ZStream Mirror** (full screen).

   ![ZStream icons on the car screen](docs/images/using-01-car-icons.png)

   *The map in these pictures is a made-up placeholder, and other apps are hidden.*

4. On the **phone**, Android shows **Choose app to share**. Tap the app you want on the car screen,
   for example YouTube.
   - Some phones first ask whether to share **one app** or the **entire screen**. If ZStream's
     Accessibility permission is on, ZStream answers that question for you.
   - If nothing appears on the phone, check that it is unlocked and the screen is on.
   - ⚠️ **Don't close this list without picking an app** (for example with the Back button). ZStream
     can't show it again until Android Auto reconnects. If it happens, see
     [Troubleshooting](#troubleshooting).

   ![Share screen question on the phone](docs/images/using-02-share-question.png)

   *The open-app previews in this picture are mock-ups.*

5. The phone turns sideways and the app appears on the car screen. Now you can control it from the car's
   touch screen.
   - If the car screen stays **black**, look at the phone. ZStream may have opened its own list of apps
     on top. Tap your app in that list (for example YouTube), and it appears in the car.

> ⚠️ **Keep the shared app open on the phone.** Android only sends the picture while the app is visible on the
> phone. If you minimise it, go to the home screen or open another app over it, the picture in the car
> **freezes**. Open the app on the phone again and the picture continues. This is how Android's single-app
> sharing works. It isn't a fault in your car or phone.

> The very first time, the phone may open the permission pages from
> [step 10](#10-give-zstream-its-permissions) one by one. Turn each one on, then go back.

### The buttons on the car screen

In **ZStream Mirror**, tap an empty (black) part of the car screen to show the buttons. They hide again
after 5 seconds.

![Fill/Fit, Home and Back buttons](docs/images/using-03-toolbar.png)

| Button | What it does |
|---|---|
| ① **Fill / Fit** | **Fill** zooms in so the picture fills the space, and the left and right edges are cut off. **Fit** shows the whole phone picture, with black bars. ZStream remembers your choice. |
| ② **Home** | Opens ZStream's list of apps on the phone. Press it again, or hold it, for the phone's home screen. ⚠️ Both cover the app you shared, so the car picture freezes until you open that app on the phone again. |
| ③ **Back** | Same as the phone's back button. Use this one to move around in the app. On the app's first page, Back can close the app, and then the picture freezes too. |

### Switch to another app

ZStream mirrors **one app at a time**. To show a different app:

1. On the **phone**, stop the current share. Pull down the notification panel and tap **Stop** on the
   screen-sharing notice, or tap the sharing icon in the status bar.
2. On the **car screen**, tap another Android Auto icon (for example your map), then tap **ZStream Mirror**
   again.
3. Pick the new app on the phone.

### Stop

Unplug the phone. To stop without unplugging, tap **Stop** on the phone's screen-sharing notice.
When sharing stops, ZStream puts the phone's screen rotation back to how it was.

### Tips

- **Keep the phone unlocked** when you start a mirror. Once it is running, ZStream keeps the screen awake.
- **Samsung Flow / Link to Windows:** close them before you start. They take over screen sharing, and the car
  screen goes black.
- **Mobile data:** streaming video uses your phone's mobile data.

---

## Updating

When a new version comes out, ZStream tells you the next time you open it on your phone (it checks at most
once a day). The message looks like this:

> **Update**
>
> ZStream v2.0.4-zs2 is available.
>
> Tap OK to open the download page. Install the new APK with KingInstaller, the same way as the first time,
> so Android Auto keeps showing ZStream.

*(The version number is only an example.)*

1. Tap **OK**. The download page opens.
2. Download the new **`ZStream-…-arm64.apk`**, like in [step 2](#2-download-zstream).
3. Pause Play Protect (and Auto Blocker on Samsung) again: [steps 4–5](#4-pause-play-protect-for-a-few-minutes).
4. Install it with **KingInstaller**, exactly like [step 7](#7-install-zstream-with-kinginstaller).
   Android asks about an **update**: tap **Update**. You **don't** need to uninstall first, and your
   settings are kept.
5. Switch Play Protect and Auto Blocker back on.
6. **Check Accessibility:** after an update Android sometimes turns ZStream's Accessibility off. Open
   **Settings** › **Accessibility** › **Installed apps** › **ZStream Auto** and turn it on again if needed.

> **Important:** always update with **KingInstaller**. If you tap the APK and install it with Android's normal
> installer, Android Auto stops showing ZStream. If that happens, install the same APK again with KingInstaller.

ZStream never downloads or installs anything by itself. To turn the update check off: open ZStream on the
phone › **Settings** › **Other** › switch off **Check for updates on startup**.

---

## Troubleshooting

**I closed "Choose app to share" by mistake, or the car says "Screen capture request rejected"**
- ZStream can't show the list again on the same connection.
- Fastest fix: disconnect Android Auto and connect again. Unplug the phone's cable and plug it back in
  (wireless Android Auto: turn the phone's Bluetooth off and on). Then tap **ZStream Mirror** again, and
  the list comes back.
- Don't force-stop ZStream to fix this. See the next item.

**The picture in the car freezes**
- The app you shared was minimised or covered on the phone. Open it on the phone again (recent apps button, then
  tap the app), and the picture continues. See [Keep the shared app open](#start-a-mirror).
- Don't lock the phone while mirroring. Locking it can stop the sharing. If that happens, unlock the phone and
  start the Mirror again.

**The mirror doesn't start, or taps on the car screen do nothing**
- Check that ZStream Auto's **Accessibility** is still on. Android can switch it off after an update, or
  after ZStream is force-stopped (**Settings** › **Apps** › **ZStream Auto** › **Force stop**). Turn it
  back on ([step 10b](#10b-accessibility)).
- Then disconnect Android Auto, connect again, and start the Mirror again.
- Make sure the phone is unlocked when you start the Mirror.

**The ZStream icons aren't in Android Auto (Customise Launcher)**
- ZStream must be installed with KingInstaller. Check [step 8](#8-check-that-it-worked):
  it must say *"App installed from Google Play Store"*. If not, uninstall ZStream Auto and install it again
  with KingInstaller.
- Tick **Unknown sources** in Android Auto's Developer settings ([step 11b](#11b-only-if-the-icons-are-missing-unknown-sources)).
- Restart the phone, then check again.

**"App not installed" when updating**
- Your ZStream came from a different build, signed with a different key. Uninstall ZStream Auto, then install
  the new APK with KingInstaller. You will need to redo [step 10](#10-give-zstream-its-permissions)
  and [step 11](#11-set-up-android-auto).

**The car shows "Unlock the phone and grant the requested permissions"**
- Unlock the phone and look at it. Either a permission page or the "share" question is waiting for you.

  ![Unlock the phone message on the car screen](docs/images/using-05-unlock-message.png)

**The car screen is black**
- Look at the phone. If it shows ZStream's list of apps, tap the app you shared.
- Close Samsung Flow / Link to Windows, if they are running.
- If you used **ZStream Auto**: it is experimental and can show a black screen on some cars. Use
  **ZStream Mirror** instead.
- Start the Mirror again.

**The share question isn't answered automatically**
- ZStream's Accessibility permission is off, which often happens after an update or a force stop. Turn it back on
  ([step 10b](#10b-accessibility)).
- Make sure the phone screen is on and unlocked.

**I can't turn on Accessibility: "Restricted setting" or "App was denied access"**
- Do [step 10a](#10a-allow-restricted-settings-needed-for-accessibility) first.

**The phone stays sideways after using ZStream**
- Pull down the quick panel and tap **Auto rotate** (or **Portrait**) to put it back.

**Something else?** Open an issue: https://github.com/lelelolo/ZStream/issues. Say which phone, Android
version and car you have.

---

## About ZStream

### What ZStream changes compared with Fermata

- Its own package name (`me.aap.fermata.auto.ZStream`), so it installs **next to** Fermata instead of replacing it.
- Mirror: a **Fill / Fit** button, so the phone picture can fill the car screen without black bars.
- Mirror: messages such as "Unlock your phone…" stay inside the visible part of the screen.
- The update notice points at this repository and only opens the download page.
- This beginner guide for installing with KingInstaller, so Android Auto shows the app.

The full list is in [CREDITS.md](CREDITS.md) and the [changelog](releases/CHANGELOG.md).
Older versions and checksums: [Downloads](releases/README.md).

### Building it yourself

The steps are the same as for Fermata; see the [original Fermata README](docs/FERMATA_README.md).
The ZStream release APK is built with:

```bash
./gradlew fermata:packageAutoReleaseUniversalApk -PABI=arm64-v8a -PAPP_ID_SFX=.ZStream
```

The APK appears in `fermata/build/outputs/apk_from_bundle/autoRelease/`. If `local.properties` doesn't name a
signing key, the build creates one for you. An APK you build yourself is signed with **your** key, so it can't
update the official ZStream APK. Uninstall ZStream first, then install your own build with KingInstaller.

### Credits and licence

- **[Fermata Media Player](https://github.com/AndreyPavlenko/Fermata)** by Andrey Pavlenko, GPL-3.0. ZStream
  is built on it. If you like the app, please consider supporting Fermata's author (the donation links are in
  the [original README](docs/FERMATA_README.md#donation)).
- **[KingInstaller](https://github.com/fcaronte/KingInstaller)** by fcaronte, GPL-3.0. It is used in the
  install guide, but it is not part of ZStream.
- **The Zeekr owners' community in Singapore.** It was through fellow owners there that I discovered Fermata
  Media Player, and learned that installing it with KingInstaller is what lets Android Auto accept it. ZStream
  builds on what they tested and generously shared. Thank you.

More details are in [CREDITS.md](CREDITS.md). Licence: [GPL-3.0](LICENSE).
