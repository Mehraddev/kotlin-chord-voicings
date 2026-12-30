# Kotlin Chord Voicings

A Kotlin Multiplatform extraction of Campfire's `libs/chordpro` module. It includes ChordPro parsing and data models,
chord-name parsing, instrument tuning models, and playable chord voicings, with no production runtime dependencies.

The library provides voicing data, not a UI renderer. Use the returned fret/key positions to draw diagrams in your app.

## Platforms

- Android (JVM artifact)
- iOS (device and simulator)
- JVM (desktop)
- Kotlin/Wasm (browser)

## Add as a dependency

The library is distributed through JitPack. In your project's `settings.gradle.kts`, add JitPack to the repositories
where dependencies are resolved:

```kotlin
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven("https://jitpack.io")
    }
}
```

Then add the dependency to the shared source set of your Kotlin Multiplatform module:

```kotlin
kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation("com.github.Mehraddev:kotlin-chord-voicings:0.1.0")
        }
    }
}
```

For an Android-only app, add the same coordinate to the app module's `dependencies` block:

```kotlin
dependencies {
    implementation("com.github.Mehraddev:kotlin-chord-voicings:0.1.0")
}
```

If the artifact has not been built by JitPack yet, open
[the JitPack build page](https://jitpack.io/#Mehraddev/kotlin-chord-voicings/0.1.0) and request the `0.1.0` build.

## Basic use

```kotlin
import com.pandulapeter.campfire.chordpro.chords.ChordProChords
import com.pandulapeter.campfire.chordpro.model.ChordTuning
import com.pandulapeter.campfire.chordpro.voicings.ChordVoicings

val chord = requireNotNull(ChordProChords.parse("C"))
val preferredShape = ChordVoicings.default(chord, ChordTuning.GUITAR)
val everyShape = ChordVoicings.all(chord, ChordTuning.GUITAR)
```

`ChordVoicing.Fretted` contains one fret value per string (`null` means muted); `ChordVoicing.Keys` contains keyboard
notes. The tables include common shapes for supported instruments and tunings, with a bounded search for additional
fretted voicings. See the [`ChordVoicings` API](src/commonMain/kotlin/com/pandulapeter/campfire/chordpro/voicings/ChordVoicings.kt).

## License and attribution

This library is derived from Campfire by Péter Pandula and is distributed under the
[Mozilla Public License 2.0](LICENSE). Modifications to MPL-covered source files remain under the MPL; see the license
for the terms. Campfire's name and branding are not included.
