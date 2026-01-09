# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

StarCraft Dictionary is an Android application built with Kotlin and Jetpack Compose. It uses Material Design 3 with dynamic color support (Android 12+).

## Build Commands

```bash
# Build the project
./gradlew build

# Build debug APK
./gradlew assembleDebug

# Build release APK
./gradlew assembleRelease

# Run unit tests
./gradlew test

# Run instrumented tests (requires device/emulator)
./gradlew connectedAndroidTest

# Run lint checks
./gradlew lint
```

## Architecture

- **Single Activity Pattern**: `MainActivity` is the sole entry point, using Compose for all UI
- **UI Framework**: Jetpack Compose with Material3
- **Build System**: Gradle with Kotlin DSL and version catalog (`gradle/libs.versions.toml`)

### Source Structure

```
app/src/main/java/kr/yunseok/starcraftdictionary/
├── MainActivity.kt          # App entry point
└── ui/theme/                 # Theme configuration (colors, typography, Material3 theme)
```

## Key Configuration

- **Package**: `kr.yunseok.starcraftdictionary`
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 36
- **Kotlin JVM Target**: 11
