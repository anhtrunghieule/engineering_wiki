# Arrays and objects

[Complete JavaScript guide](javascript.md)

- [10. Arrays](#10-arrays)
- [11. Objects](#11-objects)
- [12. Arrays of objects](#12-arrays-of-objects)

## 10. Arrays

An array is an ordered list written with square brackets `[]`. Each element has an index.

```javascript
const languages = ["JavaScript", "Java", "Python"];
console.log(languages[0]); // JavaScript
console.log(languages[2]); // Python
console.log(languages.length); // 3
```

### 10.1. Updating arrays

```javascript
languages[1] = "C++";
console.log(languages); // ["JavaScript", "C++", "Python"]
```

### 10.2. Basic array operations

| Operation | Behavior | Result / return value |
| --- | --- | --- |
| `arr.length` | Gives the array length | Number |
| `arr[index]` | Gets an element by index | Value at the index |
| `arr.push(value)` | Adds a value to the end and changes the array | New length |
| `arr.pop()` | Removes the last element and changes the array | Removed element, or `undefined` for an empty array |
| `arr.indexOf(value)` | Finds the index of the first matching value | Index, or `-1` if no element matches |

```javascript
const tools = ["Git", "VS Code"];
tools.push("DevTools");
console.log(tools); // ["Git", "VS Code", "DevTools"]
console.log(tools.pop()); // DevTools
console.log(tools.indexOf("VS Code")); // 1
console.log(tools.indexOf("Docker"));  // -1
```

### 10.3. Iterating over an array

```javascript
for (const tool of tools) {
  console.log(tool);
}

for (let i = 0; i < tools.length; i++) {
  console.log(i, tools[i]);
}
```

Lesson 07 introduces array methods such as `forEach`, `map`, and `filter`.

## 11. Objects

An object represents related data as key–value pairs called properties.

```javascript
const student = {
  name: "Alex",
  course: "Web Development",
  credits: 5,
  completed: false,
};
```

### 11.1. Accessing properties

```javascript
console.log(student.name);       // Alex (dot notation)
console.log(student["credits"]); // 5 (bracket notation)

const key = "course";
console.log(student[key]);      // Web Development
```

Use dot notation when you know the property name in advance. Use bracket notation when the name comes from a variable or an expression.

### 11.2. Changing and adding properties

```javascript
student.completed = true; // update existing property
student.grade = 4;        // add a new property
```

### 11.3. Returning an object from a function

A function call returns one value. That value can be an object containing several related results, which the caller can access by property name.

```javascript
function summarize(values) {
  let total = 0;
  for (const value of values) {
    total += value;
  }
  const count = values.length;
  const mean = count === 0 ? null : total / count;
  return { count: count, total: total, mean: mean };
}

const summary = summarize([4, 6, 8]);
console.log(summary);       // { count: 3, total: 18, mean: 6 }
console.log(summary.mean);  // 6
```

When a key and a variable share a name, use property shorthand. `return { count, total, mean }` is equivalent to `return { count: count, total: total, mean: mean }`.

## 12. Arrays of objects

An array of objects is a common web data structure. It is an ordered list in which each element is a record with its own properties.

```javascript
const courses = [
  { title: "HTML", credits: 2 },
  { title: "CSS", credits: 3 },
  { title: "JavaScript", credits: 5 },
];

for (const course of courses) {
  console.log(`${course.title}: ${course.credits} credits`);
}

for (let i = 0; i < courses.length; i++) {
  console.log(courses[i].title);
}
```

Use `for...of` when you need each record. Use an index when you also need its position in the list.
