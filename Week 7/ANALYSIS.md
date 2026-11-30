# Week 7 Analysis

## Exercise 1

1. If `queue2.enqueue(value)` ran before the recursive call, each value would enter the second queue in the order it was removed from the first. The resulting order would still be `10 -> 20 -> 30 -> 40 -> 50`. Enqueuing as the calls return puts the last removed value first.
2. Time complexity is **O(n)**. Each of the n values is dequeued once and enqueued once, and both queue operations take constant time with front and rear references. The recursion uses **O(n)** call-stack space.

## Exercise 2, Part D

| Data structure or algorithm | Operation | Best case | Worst case |
|---|---|---|---|
| Queue | Enqueue with rear | O(1) | O(1) |
| Queue | Dequeue | O(1) | O(1) |
| Doubly linked list | Insert at end with tail | O(1) | O(1) |
| Doubly linked list | Search by ID | O(1) | O(n) |
| Doubly linked list | Delete by ID | O(1) | O(n) |
| Selection sort | Sort by grade | O(n²) | O(n²) |
| Insertion sort | Sort by grade | O(n) | O(n²) |

Search and deletion are constant time when the ID is at the head. In the worst case, finding the ID requires a full traversal. Unlinking the node after it has been found takes O(1).

Selection sort scans the entire unsorted part to find each minimum, even when the grades are already sorted. It performs n(n−1)/2 grade comparisons regardless of the initial order.

Insertion sort stops scanning backward as soon as the preceding grade is less than or equal to the current grade. With grades already in ascending order, each insertion needs just one comparison and no shifts. With grades in strictly descending order, each insertion shifts all earlier values.
