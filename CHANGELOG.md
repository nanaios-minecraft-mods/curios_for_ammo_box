# Changelog

<!--
「## <バージョン>」の節が、そのバージョンの更新履歴として Modrinth・CurseForge・GitHub Releases に
公開されます（.github/workflows/publish.yml）。見出しは gradle.properties の mod_version と同じ文字列に
してください。リリースするときは「## Unreleased」をそのバージョンに書き換えます。
1.2.0 までの履歴は Modrinth・CurseForge の各バージョンのページにあります。
-->

## 1.2.3

- Ammo unloaded from a gun (TaCZ 1.2.0+) is now also returned to ammo boxes in curio slots.
- Fixed the HUD ammo count counting ammo in curio slots twice when TACZ-addon 1.2.0 is installed. TACZ-addon already adds curio slot ammo to the count by itself.
- Confirmed compatibility with TaCZ 1.2.0-hotfix2 (development environment now builds against it).
- The version number jumps from 1.2.1 to 1.2.3 to match the Minecraft 1.20.1 version, which has the same fixes.


## 1.2.1

- Now supports the official TaCZ release for NeoForge 1.21.1 (TaCZ 1.2.0). Thanks to mas6y6 ([#7](https://github.com/nanaios/curios_for_ammo_box/pull/7))!
- Fixed a crash on startup with TaCZ 1.2.0.
- TaCZ 1.2.0 or later is now required, so the unofficial TaCZ 1.21.1 NeoForge port is no longer supported. If you stay on the unofficial port, keep using version 1.2.0 of this mod.
