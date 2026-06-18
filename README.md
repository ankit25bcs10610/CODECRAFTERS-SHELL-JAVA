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

---

## Usage Examples

Run the shell and interact with it like a normal terminal. Example session (user input follows the prompt):

```sh
$ echo hello world
hello world
$ invalid_command
invalid_command: command not found
$ ls | wc -l
42
$ exit
```

Notes:
- Pipelines combine builtins and external commands where supported.
- Redirections `>`, `>>`, `2>` and `2>>` behave like typical POSIX shells.

## Design Notes

- Input handling: the shell reads input character-by-character and echoes each character to ensure correct behavior when running under PTYs and automated test harnesses.
- Parsing: supports single/double quoting and backslash escaping. The parser recognizes pipeline and redirection tokens and preserves quoted whitespace.
- Builtins: implemented in-process to allow piping between builtins and external commands.
- Job control: background jobs are tracked in-memory and reported via `jobs`.

## Testing

Local sanity checks use the included run script and manual PTY testing. To quickly validate prompt/echo behavior you can run:

```sh
javac -d /tmp/codecrafters-test src/main/java/Main.java
python3 - <<'PY'
import os, pty, subprocess, select, time
master, slave = pty.openpty()
p = subprocess.Popen(['java','-cp','/tmp/codecrafters-test','Main'], stdin=slave, stdout=slave, stderr=slave)
os.close(slave)
os.write(master, b'echo \n')
time.sleep(0.1)
out = os.read(master, 4096)
print(out.decode('utf-8', 'replace'))
PY
```

## Contact

If you have questions or want feedback on your solution, open an issue or contact the author via the CodeCrafters profile.

