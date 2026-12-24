# File Handling in Java

## 1. Persistence and modern Java I/O

Data in ordinary variables is lost when the process ends. A file can retain data beyond a run. Java's `java.nio.file` API provides Path objects and Files utility methods for reading and writing text and binary data.

```java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
```

These types are available through compact-source module imports in Java 25; explicit imports are useful in ordinary source files and for clarity.

## 2. Path and working directory

A Path describes a location; creating a Path does not create the file.

```java
Path relative = Path.of("data.txt");
Path nested = Path.of("data", "results.txt");
Path absolute = relative.toAbsolutePath();
IO.println(absolute);
```

A relative path resolves against the application's working directory, which is not necessarily the directory of the source file. Absolute paths identify full locations (platform dependent). Prefer Path.of with path components for portable development. Creating a Path may itself fail for invalid path syntax.

## 3. Read entire text: Files.readString

```java
void main() {
    Path path = Path.of("data.txt");
    try {
        String content = Files.readString(path);
        IO.println(content);
    } catch (IOException e) {
        IO.println("Could not read file: " + e.getMessage());
    }
}
```

The method reads the file into a String, using UTF-8 by default. It declares IOException, a checked exception. Use an explicit charset overload when the file uses another encoding. This method is convenient for reasonably sized text files, not for unbounded large files.

### Split into lines

```java
String content = Files.readString(path);
String[] lines = content.split("\\R");
for (String line : lines) {
    IO.println(line);
}
```

The regex line-break token R is escaped for the Java string. The course illustrates splitting on newline and stripping whitespace to deal with Windows CRLF. That approach can remove meaningful leading/trailing whitespace. Prefer `Files.readAllLines()` when you need lines without separators, or retain exact text with readString.

## 4. Read individual lines: Files.readAllLines

```java
import java.util.List;

List<String> lines = Files.readAllLines(Path.of("data.txt"));
for (String line : lines) {
    IO.println(line);
}
```

The code needs IOException handling or declaration. The returned list contains the lines without line terminators; it handles common line endings. Default charset is UTF-8.

| Method | Return type | Use |
| --- | --- | --- |
| readString(path) | String | Raw textual content |
| readAllLines(path) | List<String> | Convenient line-by-line processing |
| lines(path) | Stream<String> | Lazy processing of potentially large files; stream must be closed |

The first two load file content into memory. For larger files, streaming or buffered reading avoids needing the entire content simultaneously.

## 5. Writing text

```java
Path output = Path.of("output.txt");
try {
    Files.writeString(output, "Status: ready\n");
    IO.println("Saved");
} catch (IOException e) {
    IO.println("Write failed: " + e.getMessage());
}
```

Without explicit options, writeString creates a missing file or truncates/overwrites an existing regular file, using UTF-8 by default. It writes the characters given, including any newline you include; it does not add a newline itself.

### Write multiple lines

```java
String[] report = {"id,name", "1,Alice", "2,Bob"};
Files.writeString(output, String.join(System.lineSeparator(), report));
```

A method can also write an Iterable of lines using `Files.write(path, lines)`. Be aware of whether a final line break is needed.

## 6. Append vs overwrite

| Goal | API |
| --- | --- |
| Overwrite / create | Files.writeString(path, content) |
| Append to existing file | Files.writeString(path, content, StandardOpenOption.APPEND) |
| Append, creating if absent | Files.writeString(path, content, StandardOpenOption.CREATE, StandardOpenOption.APPEND) |
| Create only if absent | Files.writeString(path, content, StandardOpenOption.CREATE_NEW) |

```java
Files.writeString(
    Path.of("log.txt"),
    "Started" + System.lineSeparator(),
    StandardOpenOption.CREATE,
    StandardOpenOption.APPEND
);
```

Do not confuse APPEND with default behavior. APPEND by itself does not request creation of a missing file. CREATE_NEW rejects an existing file rather than overwriting. Exceptions must be handled or declared.

## 7. Processing file contents

File I/O gets data into or out of the application. String methods, loops and collections implement the transformation.

```java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

void main() {
    try {
        List<String> rows = Files.readAllLines(Path.of("input.txt"));
        ArrayList<String> normalized = new ArrayList<>();
        for (String row : rows) {
            if (!row.isBlank()) {
                normalized.add(row.strip().toUpperCase(Locale.ROOT));
            }
        }
        Files.writeString(Path.of("output.txt"),
            String.join(System.lineSeparator(), normalized));
    } catch (IOException e) {
        IO.println("File operation failed: " + e.getMessage());
    }
}
```

The example intentionally removes surrounding whitespace and normalizes case. That transformation is appropriate only when the file format allows it. Validate fields and handle parsing separately for numerical/structured input.

## 8. Defensive checks

```java
Path input = Path.of("input.txt");
if (!Files.exists(input)) {
    IO.println("File may be missing or inaccessible.");
} else {
    try {
        IO.println(Files.readString(input));
    } catch (IOException e) {
        IO.println("I/O failure: " + e.getMessage());
    }
}
```

Files.exists returns false if existence cannot be determined. Even after an existence check the file can disappear or access can fail, so catch IOException or propagate it. This is the interplay of defensive programming and exception handling.

## 9. Alternative file APIs

| API | Use |
| --- | --- |
| Scanner | Token-oriented input, also usable for files |
| BufferedReader / FileReader | Buffered character reading and legacy file code |
| BufferedWriter / FileWriter | Buffered character writing |
| Files.lines | Stream-based reading; close the stream |
| Files.readAllBytes / Files.write bytes | Binary data rather than text |

For actual file resources, try-with-resources is an optional practical supplement to the course's exception handling:

```java
try (var lines = Files.lines(Path.of("input.txt"))) {
    lines.forEach(IO::println);
} catch (IOException e) {
    IO.println("Read failed");
}
```

The stream is closed after the block. The core PL1 approach remains Path, readString/readAllLines, writeString, and IOException.

## Sources

- TAMK PL1: [File Handling](https://nullgarden.course.tamk.cloud/programming-languages-1/lesson-06/06_-_File_Handling/), [Exceptions](https://nullgarden.course.tamk.cloud/programming-languages-1/lesson-07/07_-_Exceptions/), [Strings](https://nullgarden.course.tamk.cloud/programming-languages-1/lesson-05/05_-_Strings/).
- Java 25: [Files API](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/nio/file/Files.html), [StandardOpenOption](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/nio/file/StandardOpenOption.html).
