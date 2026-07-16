# Sorting Algorithms Performance

This repository compares four sorting algorithms on random inputs of size 100, 1,000, 10,000, and 100,000:

- Bubble Sort
- Selection Sort
- Merge Sort
- Quick Sort

The benchmark data is stored in [sorting_algorithms_performance.csv](sorting_algorithms_performance.csv).

## Best Algorithm in This Benchmark

Based on the measured runtime in this dataset, **Quick Sort** is the fastest overall. It consistently gives the lowest time for 100, 10,000, and 100,000 numbers, and it stays close to the top at 1,000 numbers as well.

From a theory point of view, both **Quick Sort** and **Merge Sort** are much better than **Bubble Sort** and **Selection Sort** because they run in $O(n \log n)$ time on average. The quadratic algorithms, Bubble Sort and Selection Sort, grow much slower in performance as input size increases.

## Runtime Comparison

| N       | Bubble Sort (ms) | Selection Sort (ms) | Merge Sort (ms) | Quick Sort (ms) |
| ------- | ---------------: | ------------------: | --------------: | --------------: |
| 100     |            0.213 |               1.132 |           0.141 |           0.041 |
| 1,000   |           13.995 |               9.291 |           1.114 |           2.595 |
| 10,000  |          361.971 |             155.570 |           6.926 |           4.927 |
| 100,000 |       35,631.742 |           8,595.131 |          81.829 |          47.776 |

## What the Results Show

- Bubble Sort becomes impractical very quickly because its $O(n^2)$ growth makes runtime rise sharply as the data size increases.
- Selection Sort is also $O(n^2)$, but it performs better than Bubble Sort on larger inputs in this benchmark.
- Merge Sort remains fast and stable because of its $O(n \log n)$ time complexity.
- Quick Sort is the best performer in these measurements and is the best choice here if the goal is the shortest runtime on random data.

## Big O Summary

![Sorting algorithm performance graph](Big%200.png)

## Project Layout

- `Bubble Sort/` contains Bubble Sort implementations for each input size.
- `Selection Sort/` contains Selection Sort implementations for each input size.
- `Merg Sort/` contains Merge Sort implementations for each input size.
- `Quick Sort/` contains Quick Sort implementations for each input size.

## How to Use

Open any Java file inside the algorithm folders, compile it, and run it with Java. Each program generates random numbers, sorts them, and prints the elapsed time in milliseconds.
