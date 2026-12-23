# Changelog

All ZStream versions are built on [Fermata Media Player](https://github.com/AndreyPavlenko/Fermata) by
Andrey Pavlenko. APK downloads are on the [Releases page](https://github.com/lelelolo/ZStream/releases).

## v2.0.3-zs6 (2026-12-23)

Based on **Fermata 2.0.3** by Andrey Pavlenko. Builds zs2 to zs5 were test versions and weren't published.

- **New icon, ZStream Phone (yellow):** shows your whole phone **beside Waze or Google Maps**.
- **New icon, FS ZStream Phone (green):** shows your whole phone in **full screen**. **FS** means Full Screen.
  - With both, you don't choose an app on the phone first, and you can change apps from the car screen.
  - Everything on the phone can be seen in the car, notifications too. To show only one app, use ZStream Mirror.
- **ZStream Mirror, no more frozen picture:** when the shared app is hidden on the phone, the car now shows a message.
  Tap it to bring the app back.
- **Fill no longer cuts off the video:** a normal (16:9) video now reaches both sides of the screen and stays
  complete. Before, Fill could cut off a large part of it, mostly in split screen.
- **Full-screen icons in split screen:** the picture now uses only the part of the screen that you can see, instead of
  going under the other app.
- **Switching icons:** sharing carries on when you go to Waze and come back.
- **Closed the app list by mistake?** Tap the car screen, and the phone shows "Choose app to share" again. You don't have
  to reconnect Android Auto any more.
- **Guide:** a new section for each way to use ZStream, in English and Traditional Chinese.

You can install this over v2.0.3-zs1 with KingInstaller. Your settings are kept.

## v2.0.3-zs1 (2026-12-22)

Based on **Fermata 2.0.3** by Andrey Pavlenko.

First public ZStream release.

- **Mirror, Fill / Fit button:** tap the car screen to show the toolbar, then tap the left button.
  - **Fill** zooms in so the picture fills the whole area with no black bars. The left and right edges of the
    phone picture are cut off.
  - **Fit** shows the whole phone picture, with black bars.
  - Your choice is remembered.
- **Mirror:** messages such as "Unlock your phone…" now stay inside the visible area in Fill mode.
- **Update notice:** ZStream now checks this repository for new versions, at most once a day, when you open it on
  the phone. It only opens the download page; you install updates with KingInstaller.
  - Fermata's own updater has been removed from ZStream. It would have offered to download the original Fermata
    app, which is a different app.
- **New version numbers:** `2.0.3-zs1`, internal version code 26901.
  - This installs over earlier private ZStream builds (version 2.0.3, code 269) without uninstalling.
- **About screen:** a line under Fermata's About text says this is the ZStream edition and links here.
- **Guides:** step-by-step install, usage and troubleshooting guides, with screenshots for every step.
