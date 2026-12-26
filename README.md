# XrayRestore 1.0.0 for Minecraft 26.4.1

Standalone NeoForge 26.4.1 client mixin addon.

It cancels `LevelExtractor.getViewBlockingStateAndPos` (called directly by 26.4.1 `extractPlayerState`), so a camera inside a solid block no longer gets the view-blocking state. This restores the old camera-inside-block see-through effect used by Tweakeroo Free Camera without modifying Tweakeroo.

Target: Minecraft 26.4.1, NeoForge 26.4.1.5-beta, Java 25. Not runtime-tested by the builder.

Note: this is a client-side x-ray-style tweak; do not use it where the server rules prohibit it.
