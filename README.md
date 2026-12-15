# Nexus
 
A tiny, always-dark Android browser built on the system WebView.
It is controlled by `/commands` typed in the address bar, it keeps no history, and it **wipes all of its data when you close it**.
 
| | |
|---|---|
| Package | `min.browser` |
| Version | 2.11 (versionCode 112) |
| Android | 7.0+ (minSdk 24), built for API 32 |
| APK size | about 56 KB (about 100 KB installed) |
| Permissions | `INTERNET` only |
| Built for | low storage, low RAM, low data |
 
> ⚠️ Hobby project, provided as is. Some features send data to third-party services, the wipe on close is best-effort, Don't use it for banking or sensitive accounts
 
---
 
## Install
 
1. Download `MiniBrowser-Nexus-2_11.apk` from the [Releases](../../releases) page.
2. Open it on your phone and allow "install from this source" when Android asks.
3. Open **Nexus**. Optional: set it as your default browser in Android settings (it handles `http`/`https` links and local `.html` files).
 
Verify the download if you like (SHA-256 is also in the release notes):
 
```
sha256sum MiniBrowser-Nexus-2_11.apk
```
 
Nexus needs a working **Android System WebView** (or Chrome as WebView provider). Keep it updated through Play Store or your device's app store. Several features need a fairly recent WebView, see [Compatibility](#compatibility).
 
---
 
## Using it
 
### Address bar
 
| You type | What happens |
|---|---|
| `example.com` or `https://...` | opens the site (bare domains open over https) |
| `http://...` | opens over plain http (cleartext is allowed) |
| anything else | searches **Brave Search** |
| `/command` | runs a command (see below) |
 
### Commands
 
| Command | Does |
|---|---|
| `/help` | list of commands |
| `/t` | new tab |
| `/1` ... `/9` | switch to tab 1-9 |
| `/x` | close the tab; on the last tab it closes the app and **wipes data** |
| `/0` | home page |
| `/f` | forward (back is the Android back button) |
| `/reload` | reload the page |
| `/d` | desktop mode on/off (desktop user agent, 1024 px wide viewport) |
| `/data` | megabytes downloaded by the app since it started |
| `/w text` | search Wikipedia |
| `/y text` | search YouTube |
| `/h` | hide the address bar (touch the very top edge of the screen to bring it back) |
| `/full` | fullscreen on/off (hides status and navigation bars) |
| `/copy` | copy the current address |
| `/pdf` | open Android's print dialog, choose "Save as PDF" |
| `/lock` | screen lock on/off: blocks screenshots, screen recording and the preview in the recents screen |
| `/n` | notifications on/off. `/n some text` posts a text note as a notification |
| `/tr [lang]` | translate the page. `/tr` alone translates to **Arabic** (`ar`). Use `/tr tr` for Turkish, `/tr en` for English, `/tr off` to stop |
| `/song name` | plays a 30-second iTunes preview. `/song` alone plays a random Serial Experiments Lain track, `/song stop` stops |
| `/ad` | ad blocker on/off (see below) |
| `/wired` | Lain's Wired: chat, `draw`, `math`, `guess`, `chess` and a few things she does not mention (see Easter eggs) |
 
Long-press an image for: **Open**, **Download**, **Yandex** and **Lens** (reverse image search).
 
### Ad blocker (`/ad`)
 
Off by default and downloads nothing until you switch it on. The first time, it fetches EasyList, EasyPrivacy and Peter Lowe's list, shows "ready", and then blocks ad requests, redirects, overlays and YouTube ads. The lists live in RAM only, they are downloaded again the next time the app starts and you turn it on.
 
### Always-on family filter
 
This cannot be switched off:
- Brave Search is set to strict safe search. Google, Bing and DuckDuckGo searches get their safe-search flag added automatically.
- Addresses that match a list of adult words are replaced by a picture instead of loading.
- `/song` refuses the same words.
 
---
 
## Privacy: what is wiped, and what is not
 
**Wiped:** cache, cookies, local storage and everything else in the app's data, when you:
- press back on the last tab, or use `/x` on the last tab,
- swipe Nexus away from the recents screen,
- or when the app starts again after it was killed (a safety net: caches and WebView data are cleaned before the first page loads).
 
Backgrounding Nexus (home button, switching apps) does **not** wipe anything.
 
**Not private:** Nexus is not a VPN. Your network, the sites you visit and the services below still see your traffic. Google Safe Browsing is switched **off** in the manifest to save data, so there are no phishing/malware warnings. Be careful on unknown sites.
 
### Where it connects
 
| Feature | Host | When |
|---|---|---|
| Search | `search.brave.com` | text typed in the address bar |
| `/w` | `en.m.wikipedia.org` | when used |
| `/y` | `m.youtube.com` | when used |
| `/ad` | `easylist.to`, `pgl.yoyo.org` | when first switched on |
| `/song` | `itunes.apple.com` and Apple's preview servers | when used |
| `/tr` | `translate.googleapis.com` | sends the page text to Google while translate is on |
| `/wired` chat and `draw` | `text.pollinations.ai`, `image.pollinations.ai` | when you talk to Lain |
| `/wired` `chess` | `cdn.jsdelivr.net` (chess.js and Stockfish) | when you start a game |
| `/wired` pictures | `i.pinimg.com`, `img.youtube.com` | when a picture is shown |
| long-press image search | `yandex.com`, `lens.google.com` | when chosen |
 
If one of these services is down or changes, only that feature stops working. The browser itself keeps working.
 
---
 
## 🥚 Easter eggs
 
Nexus has hidden things. Hints first, answers hidden underneath (click to open). Try to find them yourself.
 
### Egg 1: inside the /wired
 
Open `/wired`. Lain's `help` lists only a few games: `draw clear math guess chess`.
There is one more thing she will not list. Think about the command every Linux user types to get into another computer. Type it, and then find the way in.
 

### Egg 2: the command that is not in `/help`
 
`/help` lists the commands. One more exists that it does not list. It is the name of the girl in the wire, with a slash in front.
 

### Egg 3: she notices when you leave
 
If a `/wired` tab is open and you leave it, Lain notices.
 
<details>
<summary><b>note</b></summary>
 
make sure /n is on and it must take a long time around 1 hour
 
</details>
 
### Egg 4: beat the machine
 
In `/wired`, type `chess`. You play **black** against Stockfish (about 2 seconds per move). Stockfish is loaded from the internet the first time. Winning gets a reaction.
 
<details>
<summary><b>note</b></summary>
 
no hat but i meant that unless magnus carlsen want to beat our little lain
 
</details>
 
### Other things in `/wired`
 
`draw some words` (AI picture, safe mode), `math` (3 lives, add and multiply), `guess` (number from 1 to 99, answers up or down), and free chat with Lain. Chat has a cooldown of about 40 seconds between messages. If the AI service is busy she says `...busy`.
 
---
 
## 🥚 `/navi`: a computer inside the browser
 
Hidden command. Opens a tiny **8086 PC emulator** (about 2.5 KB of JavaScript, `navi/emu.js`) running a 512-byte boot sector called **TinyTUI** (`navi/tinytui.s`, first disk sectors in `navi/disk.bin`).
 
The input box is a password field on purpose (no autocomplete, no suggestion bar). Type directly, then Enter.
 
| You type | Does |
|---|---|
| `2+3*4` | calculator, evaluated **left to right** (so this gives 20) |
| `e 90 C3` then `g` | enter hex machine code, then run it |
| `w1` / `r1` | write / read disk sector 1 |
| `s` | serial mode. Leave it with the backtick key |
 
The emulator only implements the instructions TinyTUI needs plus the common ones, so other programs may not run.
 
To rebuild the page after changing the emulator: `cd navi && python3 mk.py`, then paste the output into the `/navi` string in `M.java`. If the Python package `zopfli` is installed it is used for smaller output, otherwise plain zlib.
 
---

## About / Disclaimer

**Nexus is a fan-made homage to *Serial Experiments Lain* (1998).**

The `/wired` page, "Copland OS", Lain's chat ，navi and the other hidden things are inspired by that anime and its story. They try to feel like a simulation of the Wired, the story's world where the network and reality blur together.

**Everything is fiction and made only for fun.**
- No real server, computer or person is attacked or accessed.
- The simulated Linux shell and the 8086 emulator in `/navi` are toys. They only exist inside the browser page.

This is an unofficial fan project. It is not affiliated with, endorsed by, or connected to the creators, studios or rights holders of *Serial Experiments Lain*. All names, characters and related material belong to their respective owners. Pictures, songs and AI replies are loaded from third-party services and belong to them.

---

## Compatibility
 
The short version (full list with devices in the release note:
 
| Android | Status |
|---|---|
| 7.0 - 7.1 | Runs. Needs an updated WebView. Downloads and notification channels behave differently, see notes. |
| 8.0 - 9 | Runs. **Downloads to the Downloads folder can fail** (no storage permission declared). |
| 10 - 12 | Best tested range for this design (built for API 32). |
| 13 and up | Runs. Notification permission prompt appears. Background timers and swipe-wipe are less reliable. |
 
Features that need a recent WebView (Chrome 80 or newer): the home page art and `/navi` (they use `DecompressionStream`). If those show blank, update Android System WebView.
 
> These notes come from reading the source code, not from testing on every device. If something does not work on your phone, please open an issue with your device, Android version and WebView version.
 
---
 
## Not included (on purpose)
 
No history, no bookmarks, no saved passwords or autofill, no extensions, no popups or new-window pages, no JavaScript `prompt()` dialogs (`alert` and `confirm` work), no download list screen (downloads go to the system Downloads folder with Android's own download manager).
 
---
 
## Build
 
Needs a JDK, `aapt`, `dalvik-exchange` (`dx`), `zipalign`, `apksigner` and an `android.jar` (API 23 or newer; set `ANDROID_JAR`). ProGuard is used if it is installed.
 
```sh
sh build.sh
# output: out/MiniBrowser.apk
```
 
- `classes.dex` is stored **uncompressed** on purpose: smaller installed size, and `resources.arsc` must be stored for targetSdk 30+.
- The APK is signed with **v2 only** (`--min-sdk-version 24`), which is why Android 7.0 is the minimum.
- If `key.jks` does not exist, the build creates one with the default password `android`. **Never commit it.** Keep your own key safe: an APK signed with a different key cannot update an installed one.
 
### Project layout
 
```
Nexus/
├── src/min/browser/
│   ├── M.java            main activity: tabs, commands, ad blocker, /wired, /navi, /0 pages
│   └── W.java            tiny service: wipes data when the app is swiped away
├── navi/                 8086 emulator + TinyTUI boot sector (see /navi)
│   ├── emu.js
│   ├── tinytui.s
│   ├── disk.bin
│   └── mk.py
├── res/drawable-nodpi/   app icon (i.png) and notification icon (s.png)
├── AndroidManifest.xml
├── build.sh
└── rules.pro             ProGuard rules
```
 
---
 
## Known issues and notes for contributors
 
- `registerReceiver` is called without an export flag and is never unregistered. It is fine at targetSdk 32 but will crash on Android 14+ if targetSdk is raised to 34 or more.
- `configChanges` does not include `uiMode`, `density`, `fontScale` or `locale`. Changing dark mode, font size or display size can restart the activity and you lose your tabs.
- Raising `targetSdk` needs: edge-to-edge insets handling (35+), `OnBackPressedCallback` instead of `onBackPressed` (36), a runtime notification permission (33+).
- Not covered by tests. Pull requests that add device reports are very welcome.

---

## License

Nexus is open source under the [MIT License](LICENSE).

You are welcome to fork it, copy it, change it and build your own version, for free, including for your own projects. The only thing I ask is to keep the copyright notice and the license text with your copy. If you make something cool from it, I would love to see it!
