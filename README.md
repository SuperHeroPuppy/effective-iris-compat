# Effective Iris Compat

A client-side Fabric addon for Minecraft 1.20.1 that addresses [Effective issue #274](https://github.com/Ladysnake/Effective/issues/274).

Lodestone 1.20.1-1.6.2.3f-fabric checks Iris's global shader toggle even when Iris is using its vanilla rendering pipeline. This addon makes Lodestone use `IrisApi.isShaderPackInUse()` to select the appropriate render path.

## Installation

Install the JAR alongside Effective 2.3.2, Iris 1.7.6, Sodium 0.5.13, and their normal dependencies for Minecraft 1.20.1. Remove earlier development builds of this addon first, including the experimental build also named 1.0.0. No configuration changes are needed. Removing the addon reverts the change.

The game log reports the shader toggle, active pipeline, and selected Lodestone path when that state changes.

## Build

Use JDK 17 or newer. From the repository root:

```powershell
.\gradlew.bat build
```

On macOS or Linux, run `./gradlew build`. The wrapper downloads Gradle on first use. The finished mod is `build/libs/effective-iris-compat-1.0.0-mc1.20.1.jar`.

`build` also runs the JUnit test, which checks six simulated shader states and transitions. Gradle compiles against minimal Iris and Mixin API declarations in `tools/compile-stubs`; these classes are excluded from the mod JAR. The installed mods provide them at runtime.

## Verification

The shader-toggle-on, no-pack case was confirmed in game in the prior development revision. Active shader pack compatibility still needs visual testing. The Gradle build and simulation do not launch Minecraft.
