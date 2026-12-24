# HUD Bridge

Shows Google Maps and Waze directions on a **WiiYii C1** car head-up display, from an Android phone, over Bluetooth LE. It also works when Waze or Google Maps is on the car screen through Android Auto.

A personal project, built by Yuval with Claude (Anthropic's AI) as the coding partner. It is not affiliated with WiiYii, AvaShield, Google or Waze.

<img src="docs/images/app-main-screen.jpg" alt="HUD Bridge main screen with a live preview of what the HUD shows" width="280">

## What it does

- Sends the turn arrow, distance to the turn, arrival time and road name to the HUD, about once a second.
- Reads the next turn from whichever source is available:

| Source | How it is read |
|---|---|
| Google Maps | Navigation notification text, with the arrow matched by icon fingerprint |
| Waze in the background | Navigation notification |
| Waze on the phone screen | Accessibility screenshot of the turn banner, then on-device text recognition |
| Waze on Android Auto | Screenshot of the car display through [Shizuku](https://shizuku.rikka.app/), then on-device text and arrow recognition |

## What is in this repo

| Path | What it is |
|---|---|
| [`app/`](app) | Original Kotlin source, **version 0.4**. Notifications only: no screen reading and no Android Auto |
| [`reference/decompiled-0.23/`](reference/decompiled-0.23) | The current app, **version 0.23**, decompiled to Java. For reading, not for building |
| [`docs/protocol.md`](docs/protocol.md) | The HUD's Bluetooth protocol |
| [`tools/aa-probe.sh`](tools/aa-probe.sh) | Script that lists and captures the Android Auto displays |

**Why the gap?** The Kotlin source for versions 0.5 to 0.21 was lost. Versions 0.22 and 0.23 are small patches to the compiled app. The way forward is to port the 0.23 logic back onto the 0.4 project.

## Building 0.4

Open the folder in Android Studio and let it sync. It needs Android 13 or later on the phone. There is no Gradle wrapper in the repo yet; run `gradle wrapper` once to create it.

1. Force-stop or uninstall the stock WiiYii app. Two apps cannot hold the HUD at once.
2. Install, then tap "1. Grant Bluetooth and start" and "2. Open notification access".
3. Power the HUD and wait for `HUD: READY`.
4. Tap "Send test". The HUD should show a right arrow and 250 m.

## Known limits

- The HUD's font has no Hebrew, so Hebrew road names do not show.
- The HUD has no roundabout drawings. The app sends a plain arrow plus text such as `RBT EXIT 2`.
- Google Maps gives no remaining trip distance.
- Reading Waze on Android Auto depends on how Android Auto names its displays, and an update can break it. Shizuku must be started again after every phone restart.
- Tested on one phone (Pixel 10 Pro XL, Android 16) and the WiiYii C1.

## Safety

Set it up while parked. Test new HUD messages on a desk with USB power, never while driving.

## License

Copyright (c) 2026 Yuval Pecht. Released under the [GNU General Public License v3.0](LICENSE), with an [additional permission](LICENSE-EXCEPTION.md) to combine it with Google ML Kit. It comes with no warranty.
