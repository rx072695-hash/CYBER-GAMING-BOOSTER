# CYBER GAMING BOOSTER (Kotlin / Android Studio)

A beginner-friendly Android gaming companion starter project.

## Open and build
1. Install Android Studio (current stable) and Android SDK Platform 35.
2. Extract this ZIP.
3. In Android Studio choose **Open** and select the `CyberGamingBooster` folder.
4. Allow Gradle sync to finish.
5. Connect an Android device with USB debugging enabled, or create an emulator.
6. Press **Run**.

The project uses Android Gradle Plugin 8.7.3, Kotlin 2.0.21, compileSdk 35 and minSdk 23.
A Gradle wrapper is not included; Android Studio can use its configured Gradle installation or generate a wrapper.

## Feature status and Android limitations
- Performance Boost: reads approximate RAM/device status. Third-party apps cannot safely overclock CPU/GPU, force refresh rate, or guarantee more FPS.
- Background App Monitor: opens Android Usage Access settings. Usage data should only be read after explicit user permission; OEM restrictions vary.
- Gaming Focus / DND: requests Notification Policy Access and can enable Priority DND after permission.
- Call & Notification Filter: opens system notification settings. Android does not grant ordinary apps blanket control to block every call.
- Touch Control Overlay: floating shortcut overlay. It cannot change touchscreen hardware sampling or inject game input.
- Display Controls: opens system display settings.
- Screen Overlay: uses the user-approved overlay permission and a simple floating panel.
- Screen Capture: requests Android MediaProjection consent. Actual recording/encoding is intentionally not implemented in this starter.
- Voice Changer: informational placeholder. Android apps cannot globally reroute processed microphone audio into unrelated games through normal public APIs.
- Esports Mode: starter profile and session UI; no hidden game modifications.

## Safety
This app does not modify game files, bypass anti-cheat, automate gameplay, or collect data in the background. DND and overlay permissions are optional and can be revoked in Android Settings.

## Next development steps
1. Implement a foreground MediaProjection recording service with notification and user-visible stop control.
2. Add a privacy-first UsageStats dashboard after checking `AppOpsManager` permission.
3. Add a proper draggable overlay with a close affordance.
4. Add a local microphone effects demo that records/plays back only inside this app (with runtime microphone permission), not into third-party games.
5. Add tests, accessibility labels, and OEM-device testing.
