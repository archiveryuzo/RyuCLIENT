# Build notes

The project targets Minecraft 1.21.11 using official Mojang mappings, Fabric Loom's remapping plugin, Fabric Loader 0.18.1, Fabric API 0.141.1+1.21.11, and Java 21.

Run `gradle build` in an environment with Java 21 and Gradle 9.2.1 or use the included GitHub Actions workflow. The remapped mod JAR is produced under `build/libs/`.

If the build fails after a future Minecraft or Fabric update, check the version properties in `gradle.properties` against the official Fabric 1.21.11 docs before changing dependencies.
