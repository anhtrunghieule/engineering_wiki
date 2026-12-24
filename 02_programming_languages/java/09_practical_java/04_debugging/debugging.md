# Debugging Java

## 1. Error categories

Debugging is the systematic process of identifying, reproducing, locating, and correcting unintended program behaviour.

| Error type | When detected | Illustration |
| --- | --- | --- |
| Syntax or other compile-time error | Before execution | Missing semicolon, type mismatch, unknown name |
| Runtime exception/error | During execution | Invalid index, null reference, invalid numerical parse |
| Logic error | Program runs but its result is wrong | Incorrect boundary, wrong arithmetic, skipped update |

A compiler can detect language-rule violations but cannot generally infer whether your algorithm matches your intended requirements.

## 2. Setup in VS Code

The PL1 material uses VS Code with a JDK and Microsoft's Extension Pack for Java. Set up Java support and open a Java source file. Run/Debug controls should become available when the Java tooling recognizes the file and entry point. Exact editor labels and shortcuts can depend on configuration.

The debugger pauses execution to inspect current program state. Set a breakpoint by clicking the gutter adjacent to a source line or using the editor's breakpoint action.

## 3. Debugger controls

When a breakpoint is reached, the highlighted source line is usually the next line to execute. The debug toolbar provides distinct actions:

| Control (default VS Code shortcuts) | Purpose |
| --- | --- |
| Continue (F5) | Resume until next breakpoint or completion |
| Step Over (F10) | Execute current line without stepping into a called method |
| Step Into (F11) | Enter a called method |
| Step Out (Shift+F11) | Finish current method and return to caller |
| Stop (Shift+F5) | End debug session |

Set multiple breakpoints where useful. Avoid pressing Continue if you need to observe each iteration; use stepping and watch expressions instead.

## 4. Panels and what they reveal

| Panel | Information |
| --- | --- |
| Variables | Variables in the selected stack frame and their current values |
| Watch | User-selected variable names or expressions evaluated at pauses |
| Call Stack | Sequence of active method calls and their locations |
| Breakpoints | Configured breakpoints and enabled/disabled states |

Hovering over a variable in the editor can show its value. A call stack helps explain how execution got to a method and which arguments were involved.

## 5. Conditional breakpoints

A conditional breakpoint only pauses when its specified condition evaluates to true. For example, set a breakpoint inside a loop, edit its condition to `i == 40`, and the debugger can skip earlier iterations. This is useful for failures occurring after many repetitions.

Watch expressions such as `total`, `i`, or `total + values[i]` reveal intermediate state. Be cautious about evaluating expressions with side effects; inspection should not unintentionally modify the program.

## 6. Systematic debugging workflow

1. Reproduce the problem with a concrete input. Describe expected and actual output.
2. Read the compiler error or exception message. Identify the first relevant source location in your own code and inspect the call stack.
3. Identify the smallest plausible region. Place a breakpoint before it.
4. Predict what a variable or condition should be before stepping.
5. Inspect current values and follow the code path until expectation and observation diverge.
6. Fix one cause at a time, then rerun the same input and relevant boundary cases.

An example of a logic error can be diagnosed by comparing the loop condition with array bounds:

```java
int[] values = {10, 20, 30};
// Invalid if i reaches values.length:
for (int i = 0; i <= values.length; i++) {
    IO.println(values[i]);
}
```

At the final intended pass, the largest valid index is 2. Stepping reveals an extra pass with i = 3, causing ArrayIndexOutOfBoundsException. The correct traversal condition is `i < values.length`. This is a conceptual illustration rather than a course exercise.

## 7. Common patterns to inspect

| Symptom | Check |
| --- | --- |
| Loop never terminates | Initial value, condition, update, continue path |
| Missing last or extra element | Bounds (`<` versus `<=`) |
| Unexpected integer result | Operand types and integer division |
| Wrong branch | Boolean expression, short-circuiting, ordering of if/else if |
| String comparison false | equals vs reference identity |
| NullPointerException | Reference assignment and whether object exists |
| NumberFormatException | Raw input and parsing format |
| Changes unexpectedly appear elsewhere | Aliasing, shared arrays/objects |
| IOException | Working directory, file path, permissions, actual exception |
| StackOverflowError | Recursion base case / progress |

Keep diagnostics focused: read the actual error, inspect the smallest relevant state, and verify changes. See [exceptions](../01_exception_handling/exception.md) for controlled failure handling.

## Sources

- TAMK PL1: [Debugging](https://nullgarden.course.tamk.cloud/programming-languages-1/lesson-04/04_-_Debugging/), [Loops](https://nullgarden.course.tamk.cloud/programming-languages-1/lesson-04/04_-_Loops/), [Exceptions](https://nullgarden.course.tamk.cloud/programming-languages-1/lesson-07/07_-_Exceptions/).
