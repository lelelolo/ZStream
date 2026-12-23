# Downloads

The ZStream APK files are on the **[Releases page](https://github.com/lelelolo/ZStream/releases/latest)**.
They aren't stored in this folder, because each APK is about 124 MB, more than GitHub allows inside a
repository. This folder only has the [changelog](CHANGELOG.md).

## Which file do I download?

On the Releases page, open **Assets** under the newest release and tap:

```
ZStream-<version>-arm64.apk        for example ZStream-2.0.3-zs6-arm64.apk
```

This file works on any 64-bit Android phone (almost every phone made since 2019).
Don't download "Source code (zip)" unless you want to build the app yourself.

Then follow the **[install guide](../README.md#install-zstream)** ([繁體中文](../README.zh-TW.md#安裝-zstream)).
If ZStream is already installed, follow [Updating](../README.md#updating) ([繁體中文](../README.zh-TW.md#更新)) instead.

## Version numbers

`2.0.3-zs6` means **Fermata 2.0.3** plus **ZStream build 6**. A higher number is newer. Older versions stay
on the Releases page.

## Check the download (optional)

Each release also has a file called `SHA256SUMS.txt`. To check that your APK downloaded completely and
wasn't changed:

- **Windows:** `certutil -hashfile ZStream-2.0.3-zs6-arm64.apk SHA256`
- **macOS / Linux:** `shasum -a 256 ZStream-2.0.3-zs6-arm64.apk`

The result must match the line in `SHA256SUMS.txt`.

Every official ZStream APK is signed with the same certificate. Its SHA-256 fingerprint is:

```
6b:d0:55:ae:ed:bc:13:a6:7b:05:31:0f:1e:3f:e0:f1:aa:1d:d6:90:e1:b7:c2:63:7a:a5:d3:1e:a1:ba:91:0e
```

(Check it with Android's `apksigner verify --print-certs <file>`.) An APK signed with a different
certificate isn't from this project, and it can't update an installed ZStream.
