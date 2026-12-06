> **[Mochi Compose 0.1.391 is available](https://github.com/aliencodingjava/mochi-compose/releases/tag/v0.1.391).** Download the signed APK or ZIP and see the glass slider comparison.

<div align="center">

# Mochi Compose — Multilingual Edition

**Version 0.1.385 — fixes and refinements**

English · Español · 简体中文 · Native Jetpack Compose

[![Download APK](https://img.shields.io/badge/Download-Android_APK-0099FF?style=for-the-badge&logo=android&logoColor=white)](https://github.com/aliencodingjava/mochi-compose/releases/download/v0.1.385/Mochi-v0.1.385.apk)
[![Download ZIP](https://img.shields.io/badge/Download-ZIP-555555?style=for-the-badge)](https://github.com/aliencodingjava/mochi-compose/releases/download/v0.1.385/Mochi-v0.1.385.zip)

</div>

## What's fixed

### Appearance and color modes
- Apply the active Mochi color scheme to the root and Theme page backgrounds to address mismatched light backgrounds when the app is set to Dark and Android is set to Light.
- The existing Mochi, iOS, Nothing and Studio appearance choices and theme transitions are preserved.

### Toolbar settings
- Floating controls only, Top bar style and Blur Effects now share one Toolbar section.
- Top bar style is disabled while floating controls are enabled or blur is disabled; the previous selection is retained.
- Search indexes the new Toolbar section, and the What's New shortcut opens the related settings.

### Performance and accessibility of examples
- What's New uses a lazy list with individually composed feature rows and stable keys instead of an eager scrolling column.
- Retains the pinned sheet header, scroll-edge treatment, feature navigation and developer guidance.

### Date picker documentation
- English and Simplified Chinese picker references now explain locale-dependent date column order, including Day–Month–Year for day-first locales such as Spanish.
- These documentation and lazy-list changes address the two P1 findings on [upstream PR #5](https://github.com/feice11/mochi-compose/pull/5).

## Install or update

Download the APK directly, or extract the same APK from the ZIP asset. If you already installed the permanently signed 0.1.384 edition, install 0.1.385 over it without uninstalling. Older builds signed with temporary keys may require a one-time uninstall after backing up important data.

## Explore the previous feature showcase

The complete [0.1.384 feature gallery](https://github.com/aliencodingjava/mochi-compose/releases/tag/v0.1.384) contains seven screenshots covering themes, search, the catalog, adaptive buttons, shape morphing, glass sliders and What's New. These are screenshots from 384, not new verification screenshots for 385.

## Verification and status

- [Signed build 385](https://github.com/aliencodingjava/mochi-compose/actions/runs/47555617726): release compilation and permanent signing-certificate verification passed.
- [Full CI](https://github.com/aliencodingjava/mochi-compose/actions/runs/47555617710): did not pass. Full automated verification and on-device acceptance of these fixes remain outstanding.
- The new fixes are in the fork preview branch; upstream review of the new revision is pending.

This is an independent community preview, not an official upstream release.

## Credits

Thanks to [feice11/mochi-compose](https://github.com/feice11/mochi-compose) and its contributors for the original Mochi components. Localization and demo refinements by [aliencodingjava](https://github.com/aliencodingjava).

[Original project](https://github.com/feice11/mochi-compose) · [Previous release](https://github.com/aliencodingjava/mochi-compose/releases/tag/v0.1.384)
