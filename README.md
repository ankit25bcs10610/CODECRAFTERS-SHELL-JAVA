[![progress-banner](https://backend.codecrafters.io/progress/shell/5a8d1f4f-ea9e-41fb-a59b-dd95a4eed81d)](https://app.codecrafters.io/users/ankit25bcs10610?r=2qF)

# CodeCrafters Shell — Java Solution

This repository contains a Java implementation for the "Build Your Own Shell" challenge on CodeCrafters. The program is a minimal POSIX-style shell designed to parse and execute commands, support common builtins, redirection, pipelines, and basic job control.

## Features

- Interactive prompt with proper PTY echoing
- Builtin commands: `echo`, `type`, `pwd`, `cd`, `jobs`, `exit`
- Support for command parsing with quoting and escaping
- Output and error redirection (`>`, `>>`, `2>`, `2>>`)
- Pipelines (`|`) and mixed builtin/external pipelines
- Background job execution with job listing

## Prerequisites

- Java (JDK 17 or later recommended)
- Maven (for packaging locally and for CodeCrafters remote build)

## Build (local)

Build a runnable JAR locally with Maven:

```sh
./your_program.sh
```

This script compiles and packages the project into `/tmp/codecrafters-build-shell-java/codecrafters-shell.jar`.

## Run (local)

Run the packaged jar directly:

```sh
java --enable-native-access=ALL-UNNAMED --enable-preview -jar /tmp/codecrafters-build-shell-java/codecrafters-shell.jar
```

Or run the compiled classes for quick iteration:

```sh
javac -d /tmp/codecrafters-test src/main/java/Main.java
java -cp /tmp/codecrafters-test Main
```

## Project Layout

- `src/main/java/Main.java` — Program entry point and shell implementation
- `.codecrafters/compile.sh` — Remote compile script used by CodeCrafters
- `.codecrafters/run.sh` — Remote run script used by CodeCrafters
- `your_program.sh` — Local helper script to compile & run the project

## Submitting to CodeCrafters

Once you're satisfied with your implementation, submit the solution for evaluation:

```sh
codecrafters submit
```

Test output will be streamed to your terminal by the platform.

## Contributing

This repository is intended as a challenge workspace. If you want to experiment, please keep changes isolated to your fork and test locally before submitting.

## License

This project contains practice code for educational use. See the original CodeCrafters challenge terms for usage details.
