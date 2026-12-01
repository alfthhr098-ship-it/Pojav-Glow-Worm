<h1 align="center">FrostLauncher</h1>

FrostLauncher is a Minecraft: Java Edition launcher for Android with a landscape-only, cyan-and-white glass interface.

It is a fork of [Pojav Glow·Worm](https://github.com/Vera-Firefly/Pojav-Glow-Worm) by Vera-Firefly, which in turn is a fork of
[PojavLauncher](https://github.com/PojavLauncherTeam/PojavLauncher). All launcher, runtime and renderer work belongs to those projects and their
contributors; this fork replaces the user interface and branding.

## What changed

- New glass UI (cyan/white palette, translucent panels, rounded corners) for the home screen, settings, dialogs and version screens
- Landscape-locked launcher screen with a side navigation panel
- Smooth transitions between screens, staggered menu entrance, press feedback on buttons, slow ambient background motion
- Requests the highest refresh rate the display offers, up to 120 Hz (Android does not allow apps to force a fixed rate)
- Own application id (`com.frostlauncher.app`) so it installs next to the original launcher
- Built-in updater disabled (it pointed at the upstream project's releases)

## Building

APKs are built by GitHub Actions (`Actions` tab → `Android CI` → `Run workflow`). Download the `FrostLauncher-debug-<arch>` artifact
(`arm64` for most phones) and extract the APK from it.

To build locally, follow the upstream instructions for the JRE and LWJGL components, then run:

```
./gradlew app:assembleDebug -Darch=arm64
```

## License

FrostLauncher is licensed under [GNU GPLv3](LICENSE), like the project it is based on. If you distribute builds, keep the credits and make the
source code (including your changes) available.

Third-party components and their licenses are listed in the upstream project's README and in the in-app About page.
