# Development Tools — CLI, Git and Java Toolchain

This appendix covers supporting theory present in the PL1 course's introductory development-tools pages. It is included separately because CLI and Git are not Java-language features. Assignment-specific setup, paths, submission steps and tasks are omitted.

## 1. Java toolchain and editor

The course introduces a command-line terminal, Git, the Java Development Kit, and Visual Studio Code. They serve different responsibilities:

| Tool | Purpose |
| --- | --- |
| Terminal / shell | Execute commands, navigate files and run programs |
| JDK | Compile and run Java; tools such as javac and java |
| Git | Track changes in source files and exchange commits |
| VS Code and Java extension | Edit, compile/run via tooling, debug |

For current Java work, install an appropriate JDK (Java 25 for the course examples), ensure the tools are on PATH, and verify `java --version` and `javac --version`. Installation differs between operating systems and JDK distributions; use the vendor's instructions.

Linux/macOS terminals use a Unix-oriented shell; Windows Terminal can host Command Prompt, PowerShell, WSL, etc. Commands depend on the shell, not simply the terminal application.

## 2. CLI command reference

| Action | Linux/macOS shell | Windows Command Prompt |
| --- | --- | --- |
| Current directory | pwd | cd |
| List contents | ls | dir |
| List hidden/details | ls -la | dir /a |
| Change directory | cd folder | cd folder |
| Parent directory | cd .. | cd .. |
| Home directory | cd ~ | cd /d "%USERPROFILE%" |
| Create directory | mkdir folder | mkdir folder |
| Create empty file | touch file.txt | type nul > file.txt (overwrites if exists) |
| Copy file | cp a.txt b.txt | copy a.txt b.txt |
| Move / rename | mv a.txt b.txt | move a.txt b.txt |
| Delete file | rm file.txt | del file.txt |
| Open current folder in VS Code | code . | code . |

Deletion through shell commands may bypass ordinary Trash/Recycle Bin; inspect the path before running deletion commands. Copying, moving and redirection can overwrite files. Use quoting for paths with spaces.

For archive handling, use a zip/unzip tool on Unix-like systems:

```bash
zip -r archive.zip java
unzip archive.zip
```

In PowerShell:

```powershell
Compress-Archive -Path java -DestinationPath archive.zip
Expand-Archive -Path archive.zip -DestinationPath .
```

The exact availability of commands depends on installed software.

## 3. Compile and run Java from the terminal

```bash
java --version
javac --version
javac Main.java
java Main
# Single-file source mode:
java Main.java
```

Execute in the intended working directory. For how the two workflows differ and when to recompile, see [Introduction to Java](../../01_basics/introduction.md), section 1.1.

## 4. Git workflow

Git tracks snapshots of the project. A remote is a repository accessible through a network service (in the course, GitLab is used). Git can work locally without a remote.

```text
Working tree → git add → staging area → git commit → local history
                                         local commits → git push → remote
```

| Command | Effect |
| --- | --- |
| git --version | Verify installation |
| git clone REPOSITORY_URL | Create a local clone |
| git status | Inspect working tree and staging state |
| git add Main.java | Stage a specific file |
| git add . | Stage changes in current subtree |
| git commit -m "Describe change" | Create a commit from staged changes |
| git push | Send commits to configured remote branch (when authorized) |
| git log --oneline | Short commit history |

Use an appropriate repository URL supplied by the owning service. Inspect changes before staging and pushing; do not commit secrets, credentials or generated files accidentally. When using SSH authentication, the public key may be registered with your service; the private key stays private.

## 5. Editor and code style

Configure Java support and formatting according to the course: four-space indentation, consistent braces, useful comments, and readable identifiers. See [basics](../../01_basics/introduction.md) and [debugging](../04_debugging/debugging.md).

## Sources

- TAMK PL1: [Hello Dev Tools](https://nullgarden.course.tamk.cloud/programming-languages-1/lesson-01/01_-_Hello_Dev_Tools/), [Hello CLI](https://nullgarden.course.tamk.cloud/programming-languages-1/lesson-01/01_-_Hello_CLI/), [Hello Git](https://nullgarden.course.tamk.cloud/programming-languages-1/lesson-01/01_-_Hello_Git/), [Hello Java](https://nullgarden.course.tamk.cloud/programming-languages-1/lesson-01/01_-_Hello_Java/).
