# KALI CLIENT 1.0.0

A small, real Fabric client mod foundation for Minecraft Java 1.21.11 / Java 21.
Included and implemented: Fabric client entrypoint, persistent JSON settings, startup/shutdown saving, and a crimson-accent watermark/FPS/coordinates HUD.

This is **not** the full feature list from the larger design brief yet. No combat automation, hidden base scanning, exploit modules, or server-protection bypasses are included.

## Build
1. Install a 64-bit JDK 21 and Gradle 8.10+.
2. Open this directory in IntelliJ IDEA (Gradle project) or run `gradle build`.
3. The mod JAR will be at `build/libs/kali-client-1.0.0.jar`.
4. Install Fabric Loader for Minecraft 1.21.11 and Fabric API, then place the JAR in `.minecraft/mods`.

Settings are stored in `.minecraft/config/kali-client.json`.
