# APD Macro Helper (Android source project)

A small Android AccessibilityService demo that repeats a tap at one screen coordinate. It is **not** an Anime Pixel Defense integration, does not read game state, does not activate skills intelligently, and does not bypass Roblox protections.

## Build
1. Install Android Studio on a computer.
2. Open this folder (`APDMacroHelper`) in Android Studio.
3. Let Gradle sync. If prompted, install Android SDK Platform 35 and a compatible JDK.
4. Choose **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
5. Android Studio will show the generated APK location.

## Use
1. Install the APK on your Android phone.
2. Open it and tap **Enable Accessibility Service**.
3. Enable **APD Macro Tap Helper** in Android Accessibility settings.
4. Return to the app, enter X/Y screen coordinates, interval, and repeat count.
5. Start or stop the tap sequence.

Coordinates are absolute screen pixels. Test in a harmless app first. A macro may tap the wrong item after screen rotation, resolution changes, popups, or UI movement. Use only if the game and Roblox rules allow it. No ban-free guarantee is possible.

## Current limitations
- One repeated tap location only; no multi-step recorder, floating overlay, auto-farm logic, or game-aware auto-skill detection.
- The service must be enabled manually by the device owner.
- Android Studio is required to compile the installable APK; this source archive is not itself an APK.
