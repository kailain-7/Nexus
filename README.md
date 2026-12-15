# Nexus

A tiny, always-dark Android browser on the system WebView (package `min.browser`, minSdk 24, targetSdk 32).
It opens any http/https link, is controlled by `/` commands typed in the address bar, and wipes all of
its data when closed (back button, `/x`, swipe from recents). Backgrounding it does not wipe anything.

Installed size is about 100 KB. Built for low storage, low RAM and low data.

## Address bar
- A link or domain opens over https. Other text is searched on Brave Search.
- `/command` runs a command. `/help` lists them.

## Commands
`/t` new tab, `/1`-`/9` switch tab, `/x` close tab or app, `/0` home, `/f` forward, `/reload`, `/d` desktop mode,
`/data` MB used, `/w text` Wikipedia, `/y text` YouTube, `/h` hide bar, `/full`, `/copy` copy address,
`/pdf`, `/lock`, `/n` toggle notification (`/n text` for a text note), `/tr [lang]` translate page,
`/song name` play a preview, `/ad` ad blocker on/off, `/wired` Lain's Wired.

`/ad` is off by default and downloads nothing until switched on. Then it fetches EasyList, EasyPrivacy and
Peter Lowe's list once, shows "ready", and blocks ad requests, redirects, overlays and YouTube ads.

## /wired
Lain chat, `draw`, `math`, `guess`, `chess` (you are black against Stockfish)

## /navi
Hidden command. Opens a tiny 8086 emulator (about 2.5 KB of JavaScript, in `navi/emu.js`) running the
512-byte TinyTUI boot sector (`navi/tinytui.s`, first sectors in `navi/disk.bin`). Type a calculation like
`2+3*4` (evaluated left to right), `e 90 C3` then `g` to run hex machine code, `w1` / `r1` for the disk, and
`s` for serial (leave it with the backtick key). The emulator covers only the instructions the OS needs plus
the common ones, so other programs may not run. `navi/mk.py` rebuilds the page: run `python3 mk.py` and paste
the output into the `/navi` string in `M.java`.

## Build
Needs a JDK, aapt, dalvik-exchange (dx), zipalign, apksigner and an `android.jar`
(set `ANDROID_JAR`, API 23+). ProGuard is used if installed. Run `sh build.sh`; output is `out/MiniBrowser.apk`.
`classes.dex` is stored uncompressed on purpose: it gives a smaller installed size.
The build creates `key.jks` if missing. Never commit it.
