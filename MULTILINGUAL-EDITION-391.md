# Mochi Compose 0.1.391

The iOS-style glass slider now keeps its rounded thumb visible at both ends. Drag to 91% and the blue fill ends at the center of the glass. At 100%, the whole rail is blue and the glass extends about 20 dp beyond its rounded end.

**[Download the Android APK](https://github.com/aliencodingjava/mochi-compose/releases/download/v0.1.391/Mochi-v0.1.391.apk)** · **[Download the ZIP](https://github.com/aliencodingjava/mochi-compose/releases/download/v0.1.391/Mochi-v0.1.391.zip)**

![Mochi and Kyant slider thumbs at 91% and 100% on the same dark background](https://github.com/aliencodingjava/mochi-compose/releases/download/v0.1.391/Mochi-v0.1.391-slider-comparison.png)

## Try the slider

Choose the iOS theme, enable Liquid Glass and select Refraction. Open **Slider → Haptic Strength**. Hold the thumb and drag it to either end, or tap the exposed rail to choose a value. At rest the thumb is 40 × 24 dp. Holding it enlarges it to 60 × 36 dp and refracts the rail with a 10 dp lens height and 14 dp refraction amount.

The comparison above uses native Android 15 test renders of Mochi and Kyant’s catalog slider on matching dark surfaces. The blue fill ended at the same pixel in both samples at each value. The endpoint and drag checks also covered right-to-left layouts.

## Button groups

Open the Button Group Playground to try two or four round buttons or pills. Adjust neck thickness, connection reach, spacing and button dimensions. Hold a button to see the connection, then use **Copy Code** to reuse your configuration in a Compose app.

## Switches and navigation

In the iOS theme, hold a glass switch to see its green track through the enlarged thumb. Opening **About → What’s New** and following a feature link now shows the destination without leaving a blank white screen.

## Install or update

Open the APK on your Android device. For the ZIP download, extract it first and open the APK inside. Android can update an earlier edition signed with the same key. The demo includes English, Español and 简体中文.

Built from [the tested source](https://github.com/aliencodingjava/mochi-compose/commit/f8896f2c25ca7e95d0429535cc50df37d321db3c). [Signed build and CI checks](https://github.com/aliencodingjava/mochi-compose/actions/runs/47661677975) · [Previous release](https://github.com/aliencodingjava/mochi-compose/releases/tag/v0.1.385) · [Earlier screenshot gallery](https://github.com/aliencodingjava/mochi-compose/releases/tag/v0.1.384)

This community edition is based on [Mochi Compose by feice11 and contributors](https://github.com/feice11/mochi-compose). The glass slider comparison uses [Kyant’s AndroidLiquidGlass catalog](https://github.com/Kyant0/AndroidLiquidGlass/blob/e09a0cb02de6d566c9de0070fcd3329d759ea005/app/src/commonMain/kotlin/com/kyant/backdrop/catalog/components/LiquidSlider.kt).
