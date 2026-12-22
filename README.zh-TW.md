[English](README.md) | **繁體中文**

# ZStream

> **ZStream 是 [Fermata Media Player](https://github.com/AndreyPavlenko/Fermata)（作者：[Andrey Pavlenko](https://github.com/AndreyPavlenko)）的非官方 Android Auto 版本。**
>
> 這個 App 幾乎所有功能都來自 Fermata：媒體播放器、Android Auto 整合，以及螢幕鏡像。ZStream 只針對 Zeekr
> 車機做了少量修改，並附上一步一步的安裝教學。ZStream 和 Fermata 一樣，是以 [GPL-3.0 授權](LICENSE)釋出的免費開源軟體。
>
> ZStream **與 Zeekr、Google 及 Fermata 的作者均無關聯**。ZStream 的問題請在[這裡](https://github.com/lelelolo/ZStream/issues)回報，不要回報給 Fermata 專案。

[![下載最新版 APK](https://img.shields.io/github/v/release/lelelolo/ZStream?label=%E4%B8%8B%E8%BC%89%20APK&logo=github&style=for-the-badge)](https://github.com/lelelolo/ZStream/releases/latest)

## 功能簡介

ZStream 可以把手機上的 App（例如 YouTube）顯示在車上的 Android Auto 螢幕。已在 **Zeekr 7X** 搭配 Samsung Galaxy 手機（Android 17、One UI 9）上測試。

安裝後，Android Auto 會出現三個圖示：

| 圖示 | 功能 |
|---|---|
| **ZStream Mirror**（橘色） | 在 Android Auto 分割畫面中顯示一個手機 App，旁邊是您的地圖。 |
| **FS ZStream Mirror** | 同上，但為全螢幕。 |
| **ZStream Auto** | Fermata 本身的車用畫面，內建 YouTube 和網頁瀏覽器。*實驗性功能：* 在 Zeekr 上曾出現黑畫面；如果遇到，請改用 Mirror 圖示。 |

Mirror 圖示**一次只顯示一個手機 App**。要換成其他 App，請重新開啟 Mirror，再選擇另一個 App。

## ⚠️ 安全第一

請只在**停車時**觀看影片，或交給**乘客**操作。行駛中車輛可能會封鎖影片，這是安全功能，請勿嘗試繞過。請務必遵守當地法規。

## 目錄

- **[安裝 ZStream](#安裝-zstream)**（約 20 分鐘，只需做一次）
  1. [準備事項](#1-準備事項)
  2. [下載 ZStream](#2-下載-zstream)
  3. [下載 KingInstaller](#3-下載-kinginstaller)
  4. [暫時關閉 Play Protect](#4-暫時關閉-play-protect)
  5. [僅限 Samsung：暫時關閉 Auto Blocker](#5-僅限-samsung暫時關閉-auto-blocker)
  6. [安裝 KingInstaller](#6-安裝-kinginstaller)
  7. [用 KingInstaller 安裝 ZStream](#7-用-kinginstaller-安裝-zstream)
  8. [確認安裝成功](#8-確認安裝成功)
  9. [重新開啟 Play Protect 和 Auto Blocker](#9-重新開啟-play-protect-和-auto-blocker)
  10. [授予 ZStream 權限](#10-授予-zstream-權限)
  11. [設定 Android Auto](#11-設定-android-auto)
- **[在車上使用](#在車上使用)**：[開始鏡像](#開始鏡像) · [車上螢幕的按鈕](#車上螢幕的按鈕) ·
  [切換 App](#切換到其他-app) · [停止](#停止) · [小提示](#小提示)
- **[更新](#更新)**
- **[疑難排解](#疑難排解)**
- **[關於 ZStream](#關於-zstream)**：差異、自行建置、致謝

---

## 安裝 ZStream

這份教學是寫給從未在 Play 商店以外安裝過 App 的人。大約需要 **20 分鐘**。請在家裡連上 Wi-Fi 進行，不要在車上做。

> **為什麼步驟這麼多？** Android Auto 只會顯示從 Play 商店安裝的 App。ZStream 不在 Play 商店上，所以我們使用一個免費的輔助 App：**KingInstaller**。它安裝 ZStream 的方式能讓 Android Auto 接受它。安裝時需要暫時關閉 Android
> 的部分安全功能幾分鐘，最後再重新開啟。

**關於選單名稱：** 截圖來自英文介面的手機，所以下面的按鈕和選單名稱會先寫英文（和截圖相同），括號內是常見的中文名稱。中文名稱會因手機品牌和系統版本而略有不同。如果找不到某個選單，可以在「設定」頂部的搜尋欄輸入關鍵字（例如「協助工具」或「Accessibility」）。

選單路徑以 **Samsung** 手機（One UI）為準，其他手機的名稱也很相近。截圖來自一般 Android 手機，所以您的畫面可能略有不同。截圖中的紅框表示要點按的地方。

ZStream 在手機上的 App 名稱是 **ZStream Auto**，在「設定」中請找這個名稱。ZStream 本身的選單和大部分訊息會依手機語言顯示中文或英文，但三個圖示的名稱一律是英文。

### 1. 準備事項

- 一支 **Android 9 或以上**的手機（64 位元；2019 年後推出的手機幾乎都是）。已在 Android 17 上測試。
- **Android Auto** 已經可以和您的車正常連線（有線或無線皆可）。
- 約 **200 MB** 的可用空間。
- Wi-Fi 連線（ZStream 安裝檔約 124 MB）。

### 2. 下載 ZStream

1. 在手機上用 Chrome 開啟這個連結：
   **https://github.com/lelelolo/ZStream/releases/latest**
2. 往下捲動到 **Assets**，點按 **`ZStream-…-arm64.apk`**，例如 `ZStream-2.0.3-zs1-arm64.apk`。
3. 如果 Chrome 警告 *"this type of file can harm your device"*（這類檔案可能會損害裝置），點按 **Download anyway**（仍要下載）。檔案會存到手機的 **Downloads**（下載）資料夾。

### 3. 下載 KingInstaller

1. 開啟 **https://github.com/fcaronte/KingInstaller/releases/latest**
2. 在 **Assets** 下點按 **`KingInstaller-v….apk`**（檔案很小，約 3 MB）。如果 Chrome 詢問，點按 **Download anyway**（仍要下載）。

KingInstaller 是由 fcaronte 製作的免費開源 App，並不是 ZStream 的作者製作的。本教學使用 KingInstaller **v2.6.3** 測試。

### 4. 暫時關閉 Play Protect

Play Protect（Play 安全防護）可能會封鎖或移除不是從 Play 商店安裝的 App。

1. 開啟 **Play Store**（Play 商店）App。
2. 點按右上角的**個人資料相片**，再點按 **Play Protect**（Play 安全防護）。
3. 點按右上角的 **⚙ 齒輪**。

   ![Play Protect 頁面，右上角的齒輪](docs/images/install-04a-play-protect.png)

4. **關閉** **Scan apps with Play Protect**（使用 Play 安全防護掃描應用程式）。

   ![Scan apps with Play Protect 開關](docs/images/install-04b-play-protect-settings.png)

5. Android 會詢問 *"Turn off app scanning?"*（要關閉應用程式掃描嗎？），點按 **Turn off**（關閉）。

   ![關閉應用程式掃描](docs/images/install-04c-play-protect-turn-off.png)

您會在[第 9 步](#9-重新開啟-play-protect-和-auto-blocker)把它重新開啟。

### 5. 僅限 Samsung：暫時關閉 Auto Blocker

較新的 Samsung 手機有 **Auto Blocker**（自動封鎖程式），會封鎖所有不是來自官方商店的 App。

1. 開啟 **Settings**（設定）› **Security and privacy**（安全性與隱私）› **Auto Blocker**（自動封鎖程式）。
2. 將它**關閉**。

   ![Auto Blocker 開關](docs/images/install-05-auto-blocker.png)

如果您的手機沒有 Auto Blocker，請略過這一步。

### 6. 安裝 KingInstaller

1. 開啟 **My Files**（我的檔案，Samsung）或 **Files**（檔案）App，再開啟 **Downloads**（下載）。
2. 點按 **`KingInstaller-v….apk`**。
3. 第一次安裝時，Android 會說您的手機 *"isn't allowed to install unknown apps from this source"*
   （目前不允許安裝此來源的不明應用程式）。點按 **Settings**（設定）。

   ![不允許安裝不明應用程式](docs/images/install-06a-unknown-prompt.png)

4. 開啟 **Allow from this source**（允許此來源的應用程式），然後**返回**。這個頁面會顯示您用來開啟檔案的 App
   （我的檔案、檔案、Chrome 或 Download Manager）。

   ![允許此來源的應用程式](docs/images/install-06b-allow-source.png)

5. Android 詢問 *"Do you want to install this app?"*（要安裝這個應用程式嗎？），點按 **Install**（安裝）。完成後點按 **Open**（開啟）。

   ![安裝 KingInstaller](docs/images/install-06c-install.png)

### 7. 用 KingInstaller 安裝 ZStream

這是最重要的一步。請使用 KingInstaller，**不要**用檔案 App 安裝。如果直接在檔案 App 中點按 ZStream 安裝檔來安裝，
Android Auto 就不會顯示它。

![KingInstaller 主畫面](docs/images/install-07a-kinginstaller.png)

截圖中的數字對應下面的步驟。

1. 開啟 **KingInstaller**。
2. 點按 **Select APK to install:**（選擇要安裝的 APK）①。在清單中點按 **`ZStream-…-arm64.apk`**。如果沒看到，從 ☰ 選單開啟 **Downloads**（下載）。選好後，檔案名稱會顯示在按鈕下方。

   ![選擇 ZStream 安裝檔](docs/images/install-07b-pick-apk.png)

3. 在 **Installation Method**（安裝方式）下，**Root** 和 **Shizuku** 都保持**關閉** ②。
4. 點按 **Install as king** ③。
5. 第一次使用時，Android 會為 KingInstaller 開啟 **Install unknown apps**（安裝不明應用程式）頁面。開啟 **Allow from this source**（允許此來源的應用程式），**返回**，再點按一次 **Install as king**。

   ![允許 KingInstaller 安裝應用程式](docs/images/install-07c-allow-kinginstaller.png)

6. Android 詢問 *"ZStream Auto. Do you want to install this app?"*（要安裝這個應用程式嗎？），點按 **Install**（安裝）。如果手機上已經有舊版 ZStream，Android 會改為詢問是否要**更新**，請點按 **Update**（更新）。

   ![安裝 ZStream Auto](docs/images/install-07d-confirm.png)

7. 等大約一分鐘，因為檔案比較大。安裝完成時 Android 會通知您。

**如果 KingInstaller 顯示紅色文字：** 安裝後，KingInstaller 會在 *Welcome to Installer!* 下方顯示一段訊息。如果是紅字並寫著 **"might NOT be AA compatible"**（可能與 Android Auto 不相容），表示這個方式在您的手機上無效：

![KingInstaller 警告：might NOT be AA compatible](docs/images/install-07e-kinginstaller-warning.png)

請解除安裝 ZStream Auto，然後依照 [KingInstaller 說明](https://github.com/fcaronte/KingInstaller#readme)（英文）中的
**Shizuku** 方式安裝。上面的一般方式在 ZStream 測試用的 Samsung 手機上是有效的。

### 8. 確認安裝成功

1. 開啟 **Settings**（設定）› **Apps**（應用程式）› **ZStream Auto**。
2. 捲動到最下方。在 **App details in store**（商店中的應用程式詳細資料）下方必須顯示
   **"App installed from Google Play Store"**（從 Google Play 商店安裝的應用程式）。

如果顯示 *"Package installer"*（套件安裝程式）或其他來源，Android Auto 就不會顯示 ZStream。請解除安裝 ZStream Auto，再重做[第 7 步](#7-用-kinginstaller-安裝-zstream)。

### 9. 重新開啟 Play Protect 和 Auto Blocker

- **Play Store**（Play 商店）› 個人資料相片 › **Play Protect** › ⚙ › **開啟** "Scan apps with Play Protect"。
- **Samsung：** **Settings**（設定）› **Security and privacy**（安全性與隱私）› **Auto Blocker** › **開啟**。

之後 Play Protect 可能會因為不認識 ZStream 而發出警告。如果出現，請選擇**保留**這個 App，不要點按 **Uninstall**（解除安裝）。

### 10. 授予 ZStream 權限

ZStream 需要四項權限，才能把手機畫面鏡像到車上。請現在就在家裡設定好。如果略過，第一次在車上開啟 Mirror 時，手機會逐一開啟這些設定頁面。

#### 10a. 允許受限制的設定（協助工具需要）

Android 會對不是從應用程式商店安裝的 App 隱藏某些設定。您的手機不一定會這樣；如果沒有，請直接跳到 [10b](#10b-協助工具)。

1. 開啟 **Settings**（設定）› **Accessibility**（協助工具／無障礙設定）› **Installed apps**（已安裝的應用程式；其他手機：**Downloaded apps** 已下載的應用程式）› **ZStream Auto**，試著把它開啟。
2. 如果 Android 顯示 **"Restricted setting"**（受限制的設定）或 **"App was denied access"**（應用程式遭拒絕存取），點按 **OK** 或 **Close**（關閉）。

   ![App was denied access（應用程式遭拒絕存取）](docs/images/install-10a-denied.png)

3. 開啟 **Settings**（設定）› **Apps**（應用程式）› **ZStream Auto**，點按右上角的 **⋮**，再點按
   **Allow restricted settings**（允許受限制的設定）。用 PIN 碼或指紋確認。

   ![允許受限制的設定](docs/images/install-10a-allow-restricted.png)

#### 10b. 協助工具

開啟 Mirror 時，ZStream 會用協助工具權限替您點按 **Start now**（立即開始）按鈕，並把您在車上螢幕的點按動作傳送到手機，包括 Home（主畫面）和 Back（返回）按鈕。

1. **Settings**（設定）› **Accessibility**（協助工具／無障礙設定）› **Installed apps**（已安裝的應用程式；其他手機：**Downloaded apps**）› **ZStream Auto**。
2. 開啟 **Use ZStream Auto**（使用 ZStream Auto）。

   ![使用 ZStream Auto](docs/images/install-10b-accessibility.png)

3. Android 會警告這會讓 App **完全控制您的裝置**（full control of your device）。每個協助工具 App 都會出現這個警告。點按 **Allow**（允許）。

   ![允許完全控制](docs/images/install-10b-accessibility-allow.png)

> 更新 ZStream 或強制停止 ZStream 後，Android 可能會再次關閉這項設定。如果 Mirror 無法啟動，請先檢查這裡。

#### 10c. 顯示在上層

**Settings**（設定）› **Apps**（應用程式）› **ZStream Auto** › **Appear on top**（顯示在上層）› **開啟**。其他手機稱為 *Display over other apps*（顯示在其他應用程式上層）。

![允許顯示在其他應用程式上層](docs/images/install-10c-display-over-apps.png)

#### 10d. 修改系統設定

鏡像時 ZStream 會把手機轉成橫向，讓車上得到寬螢幕畫面；停止時會把設定還原。

**Settings**（設定）› **Apps**（應用程式）› **ZStream Auto** › **Change system settings**（變更系統設定）› **開啟**。其他手機稱為 *Modify system settings*（修改系統設定）。

![允許修改系統設定](docs/images/install-10d-modify-system-settings.png)

### 11. 設定 Android Auto

#### 11a. 在車上顯示 ZStream 圖示

1. 開啟 **Settings**（設定）› **Connected devices**（連接的裝置）› **Android Auto**。其他手機可以在「設定」中搜尋 *Android Auto*。
2. 點按 **Customise Launcher**（自訂啟動器）。
3. 勾選 **FS ZStream Mirror**、**ZStream Auto** 和 **ZStream Mirror**。可以把它們拖曳到清單前面，讓它們在車上排在前面。

   ![自訂啟動器中的 ZStream 圖示](docs/images/install-11a-aa-launcher.png)

如果這個清單中有三個 ZStream 圖示，就表示**全部安裝正確**。🎉

#### 11b. 只在圖示沒出現時：未知來源

在測試用的手機上不需要這一步。只有當「自訂啟動器」或車上螢幕找不到 ZStream 圖示時才需要。

1. 在 Android Auto 設定中，捲動到最下方，點按 **Version**（版本）**10 次**。出現 *"Allow development settings?"*（允許開發設定？）時，點按 **OK**。

   ![Android Auto 版本](docs/images/install-11b-aa-version.png)

2. 點按右上角的 **⋮** › **Developer settings**（開發人員設定）。

   ![⋮ 選單中的開發人員設定](docs/images/install-11b-aa-menu.png)

3. 往下捲動，勾選 **Unknown sources**（未知來源）。

   ![未知來源](docs/images/install-11c-aa-unknown-sources.png)

4. 回到 **Customise Launcher**（自訂啟動器），勾選 ZStream 圖示。

還是沒有？請檢查[第 8 步](#8-確認安裝成功)，再參考[疑難排解](#疑難排解)。

---

## 在車上使用

### 開始鏡像

1. 像平常一樣把手機連接到車上，讓 Android Auto 啟動。
2. **解鎖手機。** 手機鎖定時，Android Auto 無法開始鏡像。
3. 在車上螢幕開啟 Android Auto 的 App 清單，點按 **ZStream Mirror**（橘色圖示，顯示在地圖旁邊）或
   **FS ZStream Mirror**（全螢幕）。

   ![車上螢幕的 ZStream 圖示](docs/images/using-01-car-icons.png)

   *截圖中的地圖是虛構的示意圖，其他 App 已被遮住。*

4. Android 會在**手機**上顯示 **Choose app to share**（選擇要分享的 App）。點按您想在車上螢幕顯示的 App，例如 YouTube。
   - 有些手機會先詢問要分享**單一 App** 還是**整個螢幕**。如果 ZStream 的協助工具權限已開啟，ZStream 會替您回答。
   - 如果手機上沒有出現任何畫面，請確認手機已解鎖而且螢幕亮著。
   - ⚠️ **不要在還沒選 App 時就關閉這個清單**（例如按返回鍵）。在 Android Auto 重新連線之前，ZStream 無法再次顯示它。如果發生了，請參考[疑難排解](#疑難排解)。

   ![手機上的分享畫面](docs/images/using-02-share-question.png)

   *截圖上方開啟中的 App 預覽畫面為示意圖。*

5. 手機會轉成橫向，App 會出現在車上螢幕。現在您可以用車上的觸控螢幕操作它。
   - 如果車上螢幕一直是**黑的**，請看看手機。ZStream 可能在最上層開啟了它自己的 App 清單。在清單中點按您的 App（例如 YouTube），它就會出現在車上。

> ⚠️ **請讓分享中的 App 在手機上保持開啟。** 只有當 App 顯示在手機螢幕上時，Android 才會傳送畫面。如果您把它縮到背景、回到主畫面，或開啟其他 App 蓋住它，車上的畫面就會**停住不動**。在手機上重新開啟該 App，畫面就會繼續。這是 Android「分享單一 App」的運作方式，不是您的車或手機故障。

> 第一次使用時，手機可能會逐一開啟[第 10 步](#10-授予-zstream-權限)的權限頁面。逐一開啟後返回即可。

### 車上螢幕的按鈕

在 **ZStream Mirror** 中，點按車上螢幕的空白（黑色）區域即可顯示按鈕，5 秒後會自動隱藏。

![Fill/Fit、Home 和 Back 按鈕](docs/images/using-03-toolbar.png)

| 按鈕 | 功能 |
|---|---|
| ① **Fill / Fit**（填滿／完整顯示） | **Fill** 會放大畫面以填滿空間，左右兩邊會被裁掉。**Fit** 會顯示完整的手機畫面，但有黑邊。ZStream 會記住您的選擇。 |
| ② **Home**（主畫面） | 在手機上開啟 ZStream 的 App 清單。再按一次或長按，可回到手機主畫面。⚠️ 兩者都會蓋住您分享的 App，車上的畫面會停住，直到您在手機上重新開啟該 App。 |
| ③ **Back**（返回） | 等同手機的返回鍵。在 App 內切換頁面時請用這個按鈕。在 App 的第一頁按返回可能會關閉 App，畫面也會因此停住。 |

### 切換到其他 App

ZStream **一次只能鏡像一個 App**。要顯示其他 App：

1. 在**手機**上停止目前的分享：拉下通知面板，在螢幕分享通知上點按 **Stop**（停止），或點按狀態列中的分享圖示。
2. 在**車上螢幕**點按另一個 Android Auto 圖示（例如地圖），再點按一次 **ZStream Mirror**。
3. 在手機上選擇新的 App。

### 停止

拔掉手機即可。若不想拔線，可以在手機的螢幕分享通知上點按 **Stop**（停止）。分享停止後，ZStream 會把手機的螢幕旋轉設定還原。

### 小提示

- 開始鏡像時**保持手機解鎖**。鏡像開始後，ZStream 會讓螢幕保持亮著。
- **Samsung Flow / Link to Windows（連結至 Windows）：** 開始前請先關閉。它們會搶走螢幕分享，導致車上螢幕變黑。
- **行動數據：** 串流影片會使用手機的行動數據。

---

## 更新

有新版本時，下次您在手機上開啟 ZStream，它就會通知您（最多每天檢查一次）。訊息內容如下（即使手機設為中文，這則訊息也只有英文）：

> **Update**（更新）
>
> ZStream v2.0.4-zs2 is available.
>
> Tap OK to open the download page. Install the new APK with KingInstaller, the same way as the first time,
> so Android Auto keeps showing ZStream.

意思是：「ZStream v2.0.4-zs2 已推出。點按 OK 開啟下載頁面。請用 KingInstaller 安裝新的 APK，方式和第一次相同，這樣 Android Auto 才會繼續顯示 ZStream。」*（版本號碼僅為範例。）*

1. 點按 **OK**，會開啟下載頁面。
2. 下載新的 **`ZStream-…-arm64.apk`**，方式同[第 2 步](#2-下載-zstream)。
3. 再次暫時關閉 Play Protect（Samsung 手機還有 Auto Blocker）：[第 4–5 步](#4-暫時關閉-play-protect)。
4. 用 **KingInstaller** 安裝，方式和[第 7 步](#7-用-kinginstaller-安裝-zstream)完全相同。
   Android 會詢問是否要**更新**，點按 **Update**（更新）。**不需要**先解除安裝，您的設定也會保留。
5. 重新開啟 Play Protect 和 Auto Blocker。
6. **檢查協助工具：** 更新後，Android 有時會關閉 ZStream 的協助工具權限。開啟 **Settings**（設定）›
   **Accessibility**（協助工具）› **Installed apps**（已安裝的應用程式）› **ZStream Auto**，如有需要請重新開啟。

> **重要：** 一定要用 **KingInstaller** 更新。如果直接點按 APK、用 Android 的一般安裝程式安裝，Android Auto 就不會再顯示
> ZStream。萬一發生，請用 KingInstaller 再安裝一次同一個 APK。

ZStream 不會自行下載或安裝任何東西。要關閉更新檢查：在手機上開啟 ZStream › **Settings**（設定）› **Other**（其他）›
關閉 **Check for updates on startup**（啟動時檢查更新）。

---

## 疑難排解

**不小心關閉了 "Choose app to share"（選擇要分享的 App），或車上顯示 "Screen capture request rejected"（中文介面：「無法取得螢幕截圖權限」）**
- 在同一次連線中，ZStream 無法再次顯示這個清單。
- 最快的解決方法：中斷 Android Auto 再重新連線。拔掉手機的傳輸線再插回去（無線 Android Auto：把手機的藍牙關閉再開啟）。然後再點按一次 **ZStream Mirror**，清單就會再出現。
- 不要用強制停止 ZStream 的方式解決，原因請見下一項。

**車上的畫面停住不動**
- 您分享的 App 在手機上被縮到背景或被其他畫面蓋住了。在手機上重新開啟它（按「最近使用的應用程式」按鈕，再點按該 App），畫面就會繼續。請參考[讓分享中的 App 保持開啟](#開始鏡像)。
- 鏡像時不要鎖定手機，鎖定可能會停止分享。如果發生了，請解鎖手機，再重新開啟 Mirror。

**Mirror 無法啟動，或在車上螢幕點按沒有反應**
- 檢查 ZStream Auto 的**協助工具**是否仍然開啟。更新後，或 ZStream 被強制停止後（**Settings**（設定）› **Apps**（應用程式）›
  **ZStream Auto** › **Force stop**（強制停止）），Android 可能會把它關閉。請重新開啟（[第 10b 步](#10b-協助工具)）。
- 然後中斷 Android Auto、重新連線，再開啟一次 Mirror。
- 開啟 Mirror 時，請確認手機已解鎖。

**Android Auto 中沒有 ZStream 圖示（自訂啟動器）**
- ZStream 必須用 KingInstaller 安裝。請檢查[第 8 步](#8-確認安裝成功)：必須顯示 *"App installed from Google Play Store"*。如果不是，請解除安裝 ZStream Auto，再用 KingInstaller 重新安裝。
- 在 Android Auto 的開發人員設定中勾選 **Unknown sources**（未知來源）（[第 11b 步](#11b-只在圖示沒出現時未知來源)）。
- 重新啟動手機後再檢查一次。

**更新時顯示 "App not installed"（未安裝應用程式）**
- 您的 ZStream 來自不同的建置版本，是用不同的金鑰簽署的。請解除安裝 ZStream Auto，再用 KingInstaller 安裝新的 APK。您需要重做[第 10 步](#10-授予-zstream-權限)和[第 11 步](#11-設定-android-auto)。

**車上顯示 "Unlock the phone and grant the requested permissions"（中文介面：「請解鎖手機並同意需要的權限」）**
- 解鎖手機並查看畫面。手機上可能有權限頁面或「分享」問題正在等您回應。

  ![車上螢幕的解鎖手機訊息](docs/images/using-05-unlock-message.png)

**車上螢幕是黑的**
- 看看手機。如果手機顯示 ZStream 的 App 清單，點按您分享的 App。
- 如果 Samsung Flow / Link to Windows 正在執行，請關閉。
- 如果您用的是 **ZStream Auto**：它是實驗性功能，在部分車款上可能會顯示黑畫面。請改用 **ZStream Mirror**。
- 重新開啟 Mirror。

**分享問題沒有被自動回答**
- ZStream 的協助工具權限已關閉，這常在更新或強制停止後發生。請重新開啟（[第 10b 步](#10b-協助工具)）。
- 確認手機螢幕亮著而且已解鎖。

**無法開啟協助工具，顯示 "Restricted setting" 或 "App was denied access"**
- 請先完成[第 10a 步](#10a-允許受限制的設定協助工具需要)。

**用完 ZStream 後，手機一直是橫向**
- 拉下快速設定面板，點按 **Auto rotate**（自動旋轉）或 **Portrait**（直向）即可恢復。

**其他問題？** 請到 https://github.com/lelelolo/ZStream/issues 提出 issue（中文或英文都可以），並註明您的手機型號、
Android 版本和車款。

---

## 關於 ZStream

### ZStream 與 Fermata 的差異

- 使用自己的套件名稱（`me.aap.fermata.auto.ZStream`），所以會安裝在 Fermata **旁邊**，而不是取代它。
- Mirror：新增 **Fill / Fit** 按鈕，讓手機畫面可以填滿車上螢幕、沒有黑邊。
- Mirror：像 "Unlock your phone…" 這類訊息會保持在螢幕的可見範圍內。
- 更新通知指向這個 GitHub 專案，而且只會開啟下載頁面。
- 這份新手教學，說明如何用 KingInstaller 安裝，讓 Android Auto 顯示這個 App。

完整清單請見 [CREDITS.md](CREDITS.md) 和[更新紀錄](releases/CHANGELOG.md)（英文）。舊版本與檢查碼：[下載說明](releases/README.md)（英文）。

### 自行建置

步驟與 Fermata 相同，請參考[原始 Fermata README](docs/FERMATA_README.md)（英文）。ZStream 正式版 APK 的建置指令：

```bash
./gradlew fermata:packageAutoReleaseUniversalApk -PABI=arm64-v8a -PAPP_ID_SFX=.ZStream
```

APK 會產生在 `fermata/build/outputs/apk_from_bundle/autoRelease/`。如果 `local.properties` 中沒有指定簽署金鑰，建置過程會自動產生一個。您自行建置的 APK 會使用**您自己的**金鑰簽署，因此無法更新官方的 ZStream APK。請先解除安裝 ZStream，再用 KingInstaller 安裝您自己建置的版本。

### 致謝與授權

- **[Fermata Media Player](https://github.com/AndreyPavlenko/Fermata)**，作者 Andrey Pavlenko，GPL-3.0 授權。
  ZStream 以它為基礎。如果您喜歡這個 App，請考慮支持 Fermata 的作者（贊助連結在[原始 README](docs/FERMATA_README.md#donation) 中）。
- **[KingInstaller](https://github.com/fcaronte/KingInstaller)**，作者 fcaronte，GPL-3.0 授權。本教學用它來安裝 ZStream，但它不是 ZStream 的一部分。
- **新加坡的 Zeekr 車主社群。** 我是透過那裡的車主朋友認識了 Fermata Media Player，也從他們那裡學到用 KingInstaller 安裝，才能讓 Android Auto 接受它。ZStream 建立在他們親自測試並慷慨分享的經驗之上。衷心感謝。

更多細節請見 [CREDITS.md](CREDITS.md)（英文）。授權：[GPL-3.0](LICENSE)。
