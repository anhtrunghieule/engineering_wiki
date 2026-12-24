# Exceptions and Defensive Programming in Java

## 1. What is an exception?

An exception represents an abnormal condition that interrupts ordinary execution. Java creates exception objects and transfers control to handling code if a suitable handler is available. If an exception reaches the top of a thread uncaught, the thread normally terminates and a stack trace may be printed.

```java
Integer.parseInt("not-a-number"); // NumberFormatException
```

Syntax/compilation errors are different; they prevent successful compilation. Logic errors may produce incorrect output without throwing anything.

## 2. try, catch, finally

```java
try {
    int value = Integer.parseInt("abc");
    IO.println(value); // skipped when parsing throws
} catch (NumberFormatException e) {
    IO.println("Expected an integer.");
}
IO.println("Continuing");
```

- try contains operations that may fail.
- Java stops the remaining statements in that try block if an exception is thrown.
- The first compatible catch handles the exception.
- If the try finishes normally, catch blocks are skipped.
- Execution after a successfully handled exception can continue.

A finally block normally runs whether execution completes normally or abruptly, including a return from try/catch. It is not guaranteed if the JVM is forcibly terminated.

```java
try {
    IO.println("Start");
    Integer.parseInt("bad");
} catch (NumberFormatException e) {
    IO.println("Invalid input");
} finally {
    IO.println("Cleanup/final step");
}
```

Avoid returning from finally because it can obscure earlier returns or exceptions. For AutoCloseable resources, prefer try-with-resources where possible (a practical complementary pattern).

## 3. Exception objects

| Method | Purpose |
| --- | --- |
| e.getMessage() | Detail message, possibly null |
| e.getClass().getSimpleName() | Exception class name |
| e.printStackTrace() | Prints stack trace including call sites |

Show meaningful messages to a user; use appropriate logging for application diagnostics. Do not expose sensitive internal details unnecessarily.

## 4. Throwable hierarchy

```text
Throwable
├── Error
│   └── StackOverflowError
└── Exception
    ├── IOException             (checked)
    │   └── FileNotFoundException
    └── RuntimeException        (unchecked)
        ├── NullPointerException
        ├── IllegalArgumentException
        │   └── NumberFormatException
        ├── IndexOutOfBoundsException
        │   └── ArrayIndexOutOfBoundsException
        ├── ArithmeticException
        ├── ClassCastException
        └── IllegalStateException
```

Error and RuntimeException subclasses are unchecked. Checked exceptions are other Throwable subclasses subject to the compiler's exception-checking rules. A programmer generally catches specific recoverable Exception types rather than broad Throwable or Error.

## 5. Checked vs unchecked exceptions

| Checked | Unchecked |
| --- | --- |
| Compiler requires handling or declaration if a method can throw one | Compiler does not require catch or throws declaration |
| Commonly external failures (e.g. IOException) | Often invalid input, violated contract, or programming mistakes |
| Catch or propagate via throws | Can optionally catch/declare, prevent by validating when appropriate |

```java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

String read(Path path) throws IOException {
    return Files.readString(path);
}
```

The IOException is declared, not swallowed. A caller must catch it or continue propagating it. An unchecked NumberFormatException in `Integer.parseInt` does not require compiler-enforced handling, but user input can still be invalid.

## 6. Multiple catch blocks

Catch specific types before general types. If a broader handler already covers a type, a later more-specific catch may be unreachable and rejected by the compiler.

```java
try {
    int n = Integer.parseInt(input);
    IO.println(100 / n);
} catch (NumberFormatException e) {
    IO.println("Not an integer");
} catch (ArithmeticException e) {
    IO.println("Cannot divide by zero");
}
```

Multi-catch is useful when unrelated types need the same handling:

```java
try {
    int n = Integer.parseInt(input);
    IO.println(100 / n);
} catch (NumberFormatException | ArithmeticException e) {
    IO.println("Invalid numerical input");
}
```

Alternatives in a multi-catch cannot have a subtype/supertype relationship.

## 7. The call stack and propagation

```text
main() → load() → parse() → exception
                         ← no handler
                ← no handler
       ← matching catch in main()
```

The runtime unwinds calls until it finds a compatible handler or the exception remains uncaught. Each stack trace frame helps identify where a method was invoked. Start by reading the exception class and message, then identify relevant frames in your own code. See [debugging](../04_debugging/debugging.md).

## 8. throw, throws and guard clauses

`throw` raises a Throwable object now. `throws` in a declaration lists exception types that may propagate to callers, especially checked ones.

```java
double ratio(double numerator, double divisor) {
    if (divisor == 0.0) {
        throw new IllegalArgumentException("Divisor must be non-zero");
    }
    return numerator / divisor;
}
```

A guard clause checks a precondition early and rejects bad arguments before deeper operations. It makes the contract explicit. Setters, constructors, and record compact constructors can use guards to prevent invalid internal state.

```java
String readConfig(java.nio.file.Path path) throws java.io.IOException {
    return java.nio.file.Files.readString(path);
}
```

The method declaration communicates the checked failure to callers. Do not simply catch every exception and ignore it; handle failures when you have a useful recovery path.

## 9. Common exceptions and errors

| Type | Typical meaning |
| --- | --- |
| IOException | General I/O failure |
| FileNotFoundException | Classic file I/O could not open a file; NIO may use NoSuchFileException |
| NumberFormatException | Text cannot be parsed into requested number |
| ArithmeticException | Invalid integer arithmetic, e.g. divide by zero |
| IndexOutOfBoundsException | Invalid list/string/other index |
| ArrayIndexOutOfBoundsException | Invalid array index |
| NullPointerException | Attempted operation requiring a non-null reference |
| IllegalArgumentException | Invalid method argument |
| IllegalStateException | Operation invalid in current object state |
| ClassCastException | Runtime type incompatible with a cast |
| DateTimeParseException | Invalid date/time representation |
| StackOverflowError | Stack exhausted; often runaway recursion; not an Exception |

## 10. Defensive programming versus error handling

Defensive programming checks predictable preconditions; exception handling deals with failures that still happen. Use both where they fit.

```java
if (args.length > 0) {
    IO.println(args[0]);
}
```

The same applies to files: check `Files.exists(path)` first, but still catch `IOException` (full example in [File Handling](../02_file_handling/file_handling.md), section 8).

Existence can change between the check and the operation, and permissions or other problems may prevent success. The test is not a replacement for exception handling. Recover from expected errors by retrying, returning a clearly specified result, or propagating them; do not silently pretend the operation succeeded.

## Sources

- TAMK PL1: [Exceptions](https://nullgarden.course.tamk.cloud/programming-languages-1/lesson-07/07_-_Exceptions/), [File Handling](https://nullgarden.course.tamk.cloud/programming-languages-1/lesson-06/06_-_File_Handling/), [Objects](https://nullgarden.course.tamk.cloud/programming-languages-1/lesson-10/10_-_Objects/).
- [Java SE 25 language specification](https://docs.oracle.com/javase/specs/jls/se25/html/index.html), Chapter 11 (exceptions).
