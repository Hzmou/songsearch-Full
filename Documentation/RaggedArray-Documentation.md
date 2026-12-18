# RaggedArrayList: Search, Insertion, and Testing

These methods are in [`RaggedArrayList.java`](../src/student/RaggedArrayList.java). The list remains sorted according to its comparator, and duplicates are allowed.

## `findFront(E item)`

1. Search the used level-2 arrays in order.
2. Compare the last used item in each array with `item`. Skip an array if its last item is less than `item`.
3. In the first possible array, scan from the beginning and return the first position whose item compares equal to or greater than `item`.
4. If there is no such item, return the position after the last item in the final array. For an empty list, this is `(0, 0)`.

This returns the earliest matching item when duplicates exist.

## `findEnd(E item)`

1. Search the used level-2 arrays in order.
2. Compare the last used item in each array with `item`. Skip an array if its last item is less than or equal to `item`.
3. In the first possible array, scan from the beginning and return the first position whose item compares greater than `item`.
4. If there is no greater item, return the position after the last item in the final array. For an empty list, this is `(0, 0)`.

Returning the first item greater than `item` places a new duplicate after the existing matches.

## `add(E item)`

1. Call `findEnd(item)` to locate where the item belongs, after any equal items.
2. Get the level-2 array at the returned level-1 index.
3. Use `System.arraycopy` to shift items at and after the insertion index one position to the right.
4. Insert the item, then increment the level-2 array’s `numUsed` and the list’s `size`.
5. If the level-2 array is full:
   - If its capacity is smaller than the level-1 array’s capacity, double the level-2 array’s `items` array with `Arrays.copyOf`.
   - Otherwise, split the level-2 array in half. Copy the right half into a new level-2 array, clear those entries from the original, and update both arrays’ `numUsed` values.
6. When splitting, shift the level-1 entries to make room for the new level-2 array, insert it after the original, and increment `l1NumUsed`.
7. If the level-1 array becomes full after the split, double its capacity with `Arrays.copyOf`.
8. Return `true`.

## Run the `RALtester` GUI for `findFront` and `findEnd`

From the repository root on macOS:

```bash
mkdir -p out
javac -cp "RALtester.jar:Scaffold.jar" -d out src/student/RaggedArrayList.java
java -cp "out:RALtester.jar:Scaffold.jar" RALtester.RALtester
```

This launches the first tester, which tests `findFront` and `findEnd`.

## Run the `RALtester2` GUI for `add()`

```bash
javac -cp "RALtester2.jar:Scaffold.jar" -d out src/student/RaggedArrayList.java
java -cp "out:RALtester2.jar:Scaffold.jar" RALtester.RALtester
```

This launches the second tester, which tests `add()`. To run a specific test file, such as `test1.txt`, append it after the main class:

```bash
java -cp "out:RALtester2.jar:Scaffold.jar" RALtester.RALtester test1.txt
```

`RaggedArrayList` does not have its own `main` method; the tester harness loads and exercises it.
