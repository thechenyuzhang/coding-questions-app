# Java algorithms · The matrix search that missed 4

Try to find **4** in a matrix whose rows form a single increasing sequence.

```text
 0    2   [4]
 6    8   10
12   14   16
```

The middle value is 8. Discarding everything to the right of its column also discards 4, even though 4 belongs to an earlier row. The mistake is treating row and column bounds as independent search intervals.

## Keep one interval

For a rectangular matrix with `c` columns, flat index `k` maps to row `k / c` using integer division and column `k % c`. A midpoint comparison now eliminates a contiguous range in the same order the elements were sorted.

In the example, the initial midpoint is index 4. After comparing against 8, indices 0 through 3 remain. Index 1 contains 2, then index 2 contains the target at row 0, column 2.

Read [ordinary binary search](src/main/java/com/codingquestions/app/BinarySearch/ClassicalBinarySearch.java) beside [the matrix implementation](src/main/java/com/codingquestions/app/BinarySearch/SearchInSortedMatrixI.java). The key precondition is global ordering across row boundaries. Sorting each row independently would not justify the same elimination step.

## Regression coverage

The [JUnit test](src/test/java/com/codingquestions/app/BinarySearch/SearchInSortedMatrixITest.java) exercises each cell and missing values between cells. The [standalone harness](checks/MatrixCheck.java) provides a separate check without a Maven installation.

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

## Verification and limits

A separate local Java harness passed 4,212 searches across 81 matrix shapes, including missing keys. The full Maven suite was not used to establish that count.

[Exercise index (archive)](https://github.com/thechenyuzhang/coding-questions-app/blob/ceb04f874afe4f1704fcf39e8a38ed21d2114174/README.MD)
