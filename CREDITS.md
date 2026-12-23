# Credits

## Fermata Media Player: the app ZStream is made from

- **Author:** Andrey Pavlenko ([@AndreyPavlenko](https://github.com/AndreyPavlenko))
- **Project:** https://github.com/AndreyPavlenko/Fermata
- **Licence:** GPL-3.0

ZStream is a modified build of Fermata. The media player, the add-ons (YouTube, web browser and others), the
Android Auto integration and the screen mirroring all come from Fermata. The Fermata name and icon belong to
their author. The original README is kept in [docs/FERMATA_README.md](docs/FERMATA_README.md), and Fermata's
own About screen inside the app is unchanged.

If you like ZStream, please consider supporting Fermata's author (the donation links are in the
[original README](docs/FERMATA_README.md#donation)).

## KingInstaller: used to install ZStream

- **Author:** fcaronte
- **Project:** https://github.com/fcaronte/KingInstaller
- **Licence:** GPL-3.0

The install guide uses KingInstaller so that Android Auto accepts ZStream. KingInstaller is a separate app
and is not part of ZStream.

## The Zeekr owners' community in Singapore: where this started

My sincere thanks to the Zeekr owners' community in Singapore. It was through fellow owners there that I
discovered Fermata Media Player, and learned that installing it with KingInstaller is what lets Android Auto
accept it. ZStream would not exist without the testing and know-how they generously shared.

This project is my way of giving back: a ready-to-install build and a step-by-step guide, so that more
owners can enjoy the same setup with less trial and error.

## What ZStream adds on top of Fermata 2.0.3

- **Package name:** `me.aap.fermata.auto.ZStream`, with the app name "ZStream Auto", so it installs next to Fermata.
- **Whole-phone icons:** "ZStream Phone" (beside Waze or Google Maps) and "FS ZStream Phone" (full screen) show the
  whole phone. Fermata's own Mirror icons show one app on Android 14 and newer.
- **Fill / Fit button:** the picture can use the full width of the car's screen area without cutting off a 16:9
  video, or show the whole phone picture with black bars. Your choice is remembered for each icon.
- **Split screen:** the full-screen icons use only the part of the car screen that isn't covered.
- **Messages:** when the shared app is hidden on the phone, the car shows a message, and one tap brings the app
  back. All messages stay inside the visible area.
- **Update notice:** checks this repository's releases and opens the download page. It never downloads or
  installs anything by itself.
- **Version numbers:** `2.0.3-zs6` means Fermata 2.0.3 plus ZStream build 6.
- **About screen:** one extra line under Fermata's About text says this is the ZStream edition.
- **Guides:** the install, usage and troubleshooting guide on the [main page](README.md), in English and
  [繁體中文](README.zh-TW.md).

The source code for all of these changes is in this repository, as the GPL-3.0 requires.

## Not affiliated

ZStream is an independent community build. It is not made, endorsed or supported by Zeekr (including
Zeekr's distributors), Google or Fermata's author. The community thanked above is a group of owners, not
the company. Zeekr, Android and Android Auto are trademarks of their owners.
