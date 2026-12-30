# XrayRestore 2.0.0 (Masa-style, Minecraft 26.4.1)

A Masa-style NeoForge client tweak mod built on Mafglib/MaLiLib.

## Features

- **Block see-through (camera inside block)** — restores the old behavior when Tweakeroo Free Camera (or any camera) enters a solid block. Can be toggled under `XrayRestore Configs → Enable Block See-Through (Xray)`.
- **Auto Reconnect** — when the vanilla DisconnectedScreen appears after a server disconnect, waits the configured number of seconds and reconnects to the last server. Toggle and interval (1–300 s) are configurable.
- **Config screen** — a Mafglib config screen (also wired as the mod's NeoForge config screen). Config is saved to `config/xrayrestore.json`.

## Mafglib layout

- package `fi.dy.masa.xrayrestore`
- `InitHandler` registers configs, screen factory, and client tick handler with Mafglib
- `Configs` uses `ConfigBoolean` / `ConfigInteger`
- `GuiConfigs extends GuiConfigsBase`; `ModMenuImpl` registers `IConfigScreenFactory`
- Mixins: `LevelExtractorMixin`, `MinecraftMixin`, `ClientPacketListenerMixin`

## Target
Minecraft 26.4.1 / NeoForge 26.4.1.5-beta / Java 25. Depends on Mafglib 0.6.4+mc26.4.1. Not runtime-tested by the builder.
