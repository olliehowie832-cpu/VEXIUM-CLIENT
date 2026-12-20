# VEXIUM CLIENT — Fabric source project

Target: Minecraft Java 1.21.11, Fabric Loader, Java 21.

## Included in this source milestone

- Fabric client entrypoint and mod metadata.
- Right Shift keybind to open/close the VEXIUM screen.
- Dark modern-panel interface with category navigation.
- Five selectable accent themes: Purple, Ice, Blood, Nature and Gold.
- Theme persistence in `config/vexium.json`.
- Honest placeholder screens for categories whose gameplay modules have not been implemented.

## Not included / not claimed to work

This is not a finished ghost/cheat client. There are no working combat cheats, reach changes,
aim assistance, anti-cheat bypasses, stealth mechanisms, freecam, ESP, dropdown GUI, custom
textures, or gameplay automation in this milestone. No client can honestly be guaranteed
"undetectable" on multiplayer servers; detection depends on the server and its anti-cheat.

The project has not been compiled or launched in Minecraft in this environment. Build and
runtime verification are still required before treating the output as a working mod.

## Build

Install a JDK 21 and Gradle 9.x, then run from this folder:

```bash
gradle build
```

The remapped Fabric mod JAR should be generated under `build/libs/`. Install Fabric Loader
and the matching Fabric API for Minecraft 1.21.11, then place the JAR in the instance's
`mods` folder. Check `latest.log` if the game fails to start.
