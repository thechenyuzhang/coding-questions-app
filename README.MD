# Java algorithms • Search across row boundaries

The collection pairs algorithm implementations with exercises and tests. Start with a subtle case where treating row and column bounds independently causes a matrix search to stop too early.

## How it works

Compare [classic binary search](src/main/java/com/codingquestions/app/BinarySearch/ClassicalBinarySearch.java) with [matrix search](src/main/java/com/codingquestions/app/BinarySearch/SearchInSortedMatrixI.java). A sorted rectangular matrix can be searched using one flat index. Divide by the column count for the row and use the remainder for the column.

For a 3 by 3 matrix filled with consecutive even numbers starting at zero, the target 4 belongs at row 0, column 2. The old bounds missed it. The [JUnit regression](src/test/java/com/codingquestions/app/BinarySearch/SearchInSortedMatrixITest.java) covers every cell and intervening odd number.

## Local regression check

```sh
mkdir -p out
javac -d out src/main/java/com/codingquestions/app/BinarySearch/SearchInSortedMatrixI.java checks/MatrixCheck.java
java -cp out MatrixCheck
```

For the matching JUnit test with Maven installed, run the following command.

```sh
mvn -Dtest=SearchInSortedMatrixITest test
```

## Results and limits

A separate local Java harness passed 4,212 searches across 81 matrix shapes, including missing keys. The full Maven suite was not used to establish that count.

[Exercise index at the original revision](https://github.com/thechenyuzhang/coding-questions-app/blob/ceb04f874afe4f1704fcf39e8a38ed21d2114174/README.MD)
