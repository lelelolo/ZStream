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

## The three Android Auto icons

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

## Get started

1. **[Install ZStream](docs/INSTALL.md)**: takes about 20 minutes and is written for first-time Android users.
2. **[Use it in the car](docs/USING.md)**: also covers updating and troubleshooting.
3. **[Downloads and changelog](releases/README.md)**

## Quick fixes

- **Closed the "Choose app to share" list by mistake?** The car shows *"Screen capture request rejected"*,
  and ZStream can't ask again on the same connection. Disconnect Android Auto and connect again (unplug the
  cable and plug it back in), then tap **ZStream Mirror** again.
- **Mirror doesn't start, or nothing answers the share question?** Check that ZStream Auto's
  **Accessibility** is still on ([how](docs/INSTALL.md#b-accessibility)). Android can switch it off after an
  update or after a force stop.

More fixes: [Troubleshooting](docs/USING.md#troubleshooting).

## Updates

When you open ZStream on your phone, it checks this page for a new version, at most once a day. If there
is one, ZStream shows a message and opens the download page. Then install the update with KingInstaller,
exactly like the first time. ZStream never installs anything by itself. You can turn the check off in
ZStream's settings.

## What ZStream changes compared with Fermata

- Its own package name (`me.aap.fermata.auto.ZStream`), so it installs **next to** Fermata instead of replacing it.
- Mirror: a **Fill / Fit** button, so the phone picture can fill the car screen without black bars.
- Mirror: messages such as "Unlock your phone…" stay inside the visible part of the screen.
- The update notice points at this repository and only opens the download page.
- A beginner guide for installing with KingInstaller, so Android Auto shows the app.

The full list is in [CREDITS.md](CREDITS.md) and the [changelog](releases/CHANGELOG.md).

## Building it yourself

The steps are the same as for Fermata; see the [original Fermata README](docs/FERMATA_README.md).
The ZStream release APK is built with:

```bash
./gradlew fermata:packageAutoReleaseUniversalApk -PABI=arm64-v8a -PAPP_ID_SFX=.ZStream
```

The APK appears in `fermata/build/outputs/apk_from_bundle/autoRelease/`. If `local.properties` doesn't name a
signing key, the build creates one for you. An APK you build yourself is signed with **your** key, so it can't
update the official ZStream APK. Uninstall ZStream first, then install your own build with KingInstaller.

## Credits and licence

- **[Fermata Media Player](https://github.com/AndreyPavlenko/Fermata)** by Andrey Pavlenko, GPL-3.0. ZStream
  is built on it. If you like the app, please consider supporting Fermata's author (the donation links are in
  the [original README](docs/FERMATA_README.md#donation)).
- **[KingInstaller](https://github.com/fcaronte/KingInstaller)** by fcaronte, GPL-3.0. It is used in the
  install guide, but it is not part of ZStream.
- **The Zeekr owners' community in Singapore.** It was through fellow owners there that I discovered Fermata
  Media Player, and learned that installing it with KingInstaller is what lets Android Auto accept it. ZStream
  builds on what they tested and generously shared. Thank you.

More details are in [CREDITS.md](CREDITS.md). Licence: [GPL-3.0](LICENSE).
