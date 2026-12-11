# scala-native-gradle-example

Hello world [Scala Native](https://scala-native.org) project built with Gradle, with MUnit tests.

Uses the community plugin [`org.podval.tools.scala`](https://github.com/dubinsky/scalajs-gradle)
(Scala Native has no official Gradle plugin).

## Requirements

- Java 25+ for the Gradle daemon (required by the plugin). `gradle/gradle-daemon-jvm.properties`
  makes Gradle pick a local JDK 25 automatically.
- clang/LLVM on `PATH`.

## Usage

```sh
./gradlew run    # prints "Hello, Scala Native!"
./gradlew test   # runs MUnit tests as a native binary
```

The backend is selected in `gradle.properties` (`org.podval.tools.backend=native`);
it cannot be set from `build.gradle`.

## Known issue

Plugin 2.3.1 fails to link Scala Native binaries with
`NoClassDefFoundError: org/scalajs/linker/interface/LinkingException`, because the Scala Native
link code references a Scala.js class. `build.gradle` works around it by adding
`org.scala-js:scalajs-linker-interface_2.13` to the buildscript classpath. Remove that block once
the plugin is fixed.
