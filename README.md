# ListIterator

Simple educational Java project to practice **ListIterator** and list manipulation.

## Objective

- Create and populate a `List<Integer>`
- Build a second list containing the same elements but in reverse order
- Use `ListIterator` to read from the first list and add to the second (reverse)

## Statement Summary

1. Create a `List<Integer>` and fill it with numbers (e.g., 1, 2, 3, 4, 5)
2. Create an empty second list
3. Use `ListIterator` to traverse the first list from the end to the beginning
4. Add each element to the second list → result is the reversed order

## Project Structure

```text
src/
└── Main.java          # complete demonstration
```

## Expected Output (example)

```text
Original list: [1, 2, 3, 4, 5]
Reversed list (using ListIterator): [5, 4, 3, 2, 1]
```

## Key Concepts Demonstrated

```text
- `List<Integer>` (e.g. `ArrayList`)
- `ListIterator` for backward traversal: `hasPrevious()` + `previous()`
- Difference between `Iterator` (forward only) and `ListIterator` (bidirectional)
- Adding elements while reading (in this case, just reading)
```

## How to Run

```bash
javac src/*.java
java -cp src Main
```