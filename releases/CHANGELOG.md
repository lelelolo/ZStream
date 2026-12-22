# Changelog

All ZStream versions are built on [Fermata Media Player](https://github.com/AndreyPavlenko/Fermata) by
Andrey Pavlenko. APK downloads are on the [Releases page](https://github.com/lelelolo/ZStream/releases).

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
