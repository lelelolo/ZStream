# Installing ZStream: step by step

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

**Contents**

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

---

## 1. What you need

- An Android phone with **Android 9 or newer** (64-bit; almost every phone made since 2019). It was tested on Android 17.
- **Android Auto** working with your car already (wired or wireless).
- About **200 MB** of free space.
- A Wi-Fi connection (the ZStream file is about 124 MB).

## 2. Download ZStream

1. On your phone, open this link in Chrome:
   **https://github.com/lelelolo/ZStream/releases/latest**
2. Scroll down to **Assets** and tap **`ZStream-…-arm64.apk`**, for example `ZStream-2.0.3-zs1-arm64.apk`.
3. If Chrome warns that *"this type of file can harm your device"*, tap **Download anyway**.
   The file goes into your phone's **Downloads** folder.

## 3. Download KingInstaller

1. Open **https://github.com/fcaronte/KingInstaller/releases/latest**
2. Under **Assets**, tap **`KingInstaller-v….apk`** (it is small, about 3 MB).
   Tap **Download anyway** if Chrome asks.

KingInstaller is a free, open-source app made by fcaronte. ZStream's author didn't make it.
This guide was tested with KingInstaller **v2.6.3**.

## 4. Pause Play Protect (for a few minutes)

Play Protect can block or remove apps that don't come from the Play Store.

1. Open the **Play Store** app.
2. Tap your **profile picture** (top right), then **Play Protect**.
3. Tap the **⚙ gear** (top right).

   ![Play Protect page, gear at top right](images/install-04a-play-protect.png)

4. Turn **off** **Scan apps with Play Protect**.

   ![Scan apps with Play Protect switch](images/install-04b-play-protect-settings.png)

5. Android asks *"Turn off app scanning?"*. Tap **Turn off**.

   ![Turn off app scanning](images/install-04c-play-protect-turn-off.png)

You will turn this back on in [step 9](#9-switch-play-protect-and-auto-blocker-back-on).

## 5. Samsung only: pause Auto Blocker

Newer Samsung phones have **Auto Blocker**, which blocks every app from outside the official stores.

1. Open **Settings** › **Security and privacy** › **Auto Blocker**.
2. Turn it **off**.

   ![Auto Blocker switch](images/install-05-auto-blocker.png)

If your phone has no Auto Blocker, skip this step.

## 6. Install KingInstaller

1. Open the **My Files** app (Samsung) or **Files** app, then **Downloads**.
2. Tap **`KingInstaller-v….apk`**.
3. The first time, Android says your phone *"isn't allowed to install unknown apps from this source"*.
   Tap **Settings**.

   ![Not allowed to install unknown apps](images/install-06a-unknown-prompt.png)

4. Turn on **Allow from this source**, then go **back**. The page names the app you opened the file
   with (My Files, Files, Chrome or Download Manager).

   ![Allow from this source](images/install-06b-allow-source.png)

5. Android asks *"Do you want to install this app?"*. Tap **Install**. When it finishes, tap **Open**.

   ![Install KingInstaller](images/install-06c-install.png)

## 7. Install ZStream with KingInstaller

This is the important step. Use KingInstaller, **not** the Files app. If you install ZStream by tapping the
file in Files, Android Auto won't show it.

![KingInstaller main screen](images/install-07a-kinginstaller.png)

The numbers in the picture match the steps below.

1. Open **KingInstaller**.
2. Tap **Select APK to install:** ①. In the list, tap **`ZStream-…-arm64.apk`**. If you don't see it,
   open **Downloads** from the ☰ menu. The file name now shows under the button.

   ![Pick the ZStream file](images/install-07b-pick-apk.png)

3. Under **Installation Method**, leave **Root** and **Shizuku** both **off** ②.
4. Tap **Install as king** ③.
5. The first time, Android opens **Install unknown apps** for KingInstaller. Turn on
   **Allow from this source**, go **back**, then tap **Install as king** again.

   ![Allow KingInstaller to install apps](images/install-07c-allow-kinginstaller.png)

6. Android asks *"ZStream Auto. Do you want to install this app?"*. Tap **Install**.
   If an older ZStream is already on the phone, Android asks about an **update** instead. Tap **Update**.

   ![Install ZStream Auto](images/install-07d-confirm.png)

7. Wait about a minute. The file is big. Android tells you when the app is installed.

**If KingInstaller shows red text.** After the install, KingInstaller shows a message under
*Welcome to Installer!*. If it is red and says **"might NOT be AA compatible"**, the method didn't work on
your phone:

![KingInstaller warning: might NOT be AA compatible](images/install-07e-kinginstaller-warning.png)

Uninstall ZStream Auto, then follow the **Shizuku** method in the
[KingInstaller instructions](https://github.com/fcaronte/KingInstaller#readme).
The normal method above worked on the Samsung phone ZStream was tested with.

## 8. Check that it worked

1. Open **Settings** › **Apps** › **ZStream Auto**.
2. Scroll to the bottom. Under **App details in store** it must say
   **"App installed from Google Play Store"**.

If it says *"Package installer"* or something else, Android Auto won't show ZStream. Uninstall ZStream Auto
and do [step 7](#7-install-zstream-with-kinginstaller) again.

## 9. Switch Play Protect and Auto Blocker back on

- **Play Store** › profile picture › **Play Protect** › ⚙ › turn **on** "Scan apps with Play Protect".
- **Samsung:** **Settings** › **Security and privacy** › **Auto Blocker** › turn it **on**.

Play Protect may warn you about ZStream later, because it doesn't know the app. If it does, choose to
**keep** the app. Don't tap **Uninstall**.

## 10. Give ZStream its permissions

ZStream needs four permissions to mirror your phone to the car. Do this now, at home. If you skip it, the
phone opens these pages one by one the first time you start a Mirror in the car.

### a) Allow restricted settings (needed for Accessibility)

Android hides some settings from apps that didn't come from an app store. Your phone may not do this. If
it doesn't, go straight to [b)](#b-accessibility).

1. Open **Settings** › **Accessibility** › **Installed apps** (other phones: **Downloaded apps**) ›
   **ZStream Auto**, and try to turn it on.
2. If Android shows **"Restricted setting"** or **"App was denied access"**, tap **OK** or **Close**.

   ![App was denied access](images/install-10a-denied.png)

3. Open **Settings** › **Apps** › **ZStream Auto**, tap **⋮** (top right), then
   **Allow restricted settings**. Confirm with your PIN or fingerprint.

   ![Allow restricted settings](images/install-10a-allow-restricted.png)

### b) Accessibility

ZStream uses Accessibility to tap the **Start now** button for you when you start a Mirror, and to send
your taps on the car screen to the phone. That includes the Home and Back buttons.

1. **Settings** › **Accessibility** › **Installed apps** (other phones: **Downloaded apps**) ›
   **ZStream Auto**.
2. Turn on **Use ZStream Auto**.

   ![Use ZStream Auto](images/install-10b-accessibility.png)

3. Android warns that this gives the app **full control of your device**. It shows this warning for
   every Accessibility app. Tap **Allow**.

   ![Allow full control](images/install-10b-accessibility-allow.png)

> Android may switch this off again after you update ZStream. If the car shows the phone's
> *"share screen"* question and nobody answers it, check this setting.

### c) Appear on top

**Settings** › **Apps** › **ZStream Auto** › **Appear on top** › **on**.
Other phones call this *Display over other apps*.

![Allow display over other apps](images/install-10c-display-over-apps.png)

### d) Change system settings

ZStream turns the phone sideways while mirroring, so the car gets a wide picture. It puts the setting back
when you stop.

**Settings** › **Apps** › **ZStream Auto** › **Change system settings** › **on**.
Other phones call this *Modify system settings*.

![Allow modifying system settings](images/install-10d-modify-system-settings.png)

## 11. Set up Android Auto

### a) Show the ZStream icons in the car

1. Open **Settings** › **Connected devices** › **Android Auto**.
   On other phones, search Settings for *Android Auto*.
2. Tap **Customise Launcher**.
3. Tick **FS ZStream Mirror**, **ZStream Auto** and **ZStream Mirror**.
   You can drag them higher in the list so they come first in the car.

   ![ZStream icons in Customise Launcher](images/install-11a-aa-launcher.png)

If the three ZStream icons are in this list, **everything is installed correctly**. 🎉

### b) Only if the icons are missing: Unknown sources

On the tested phone this wasn't needed. Do it only if the ZStream icons are missing from
Customise Launcher or from the car screen.

1. In the Android Auto settings, scroll to the bottom and tap **Version** **10 times**.
   When asked *"Allow development settings?"*, tap **OK**.

   ![Android Auto version](images/install-11b-aa-version.png)

2. Tap **⋮** (top right) › **Developer settings**.

   ![Developer settings in the ⋮ menu](images/install-11b-aa-menu.png)

3. Scroll down and tick **Unknown sources**.

   ![Unknown sources](images/install-11c-aa-unknown-sources.png)

4. Go back to **Customise Launcher** and tick the ZStream icons.

Still missing? Check [step 8](#8-check-that-it-worked), then see [Troubleshooting](USING.md#troubleshooting).

---

**Next:** [Using ZStream in the car →](USING.md)
