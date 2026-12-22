# ChatMotion development notes

Target platform: Minecraft 26.2, Fabric Loader 0.20.1+, Java 25.

The project is intentionally client-side. The first milestone is a reliable launchable Fabric mod; subsequent milestones add the settings interface, chat presentation, message actions, and animation.

## Build verification

GitHub Actions runs `gradle --no-daemon build` on pushes to `main`. A release JAR is not considered ready until this workflow succeeds and the artifact is available.
