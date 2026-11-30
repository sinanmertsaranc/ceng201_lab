# Lab 7: Recursive Algorithms and Sorting Algorithms

## Exercise 1 - Questions

### 1. What would happen if we placed `queue2.enqueue(value)` before the recursive call?
The elements would be inserted into `queue2` in their **original FIFO order** (`10 -> 20 -> 30 -> 40 -> 50`) instead of being reversed. Placing `queue2.enqueue(value)` *after* the recursive call uses the call stack (LIFO) to delay insertion until the last element is reached, causing elements to be enqueued as the recursion unwinds.

### 2. What is the time complexity?
* **Time Complexity:** $O(n)$, where $n$ is the number of elements in `queue1`. Each element is dequeued once ($O(1)$) and enqueued once ($O(1)$) across $n$ recursive calls.
* **Space Complexity:** $O(n)$ auxiliary space due to the recursion call stack holding $n$ stack frames.

---

## Exercise 2 - Part D: Time Complexity Analysis

| Data Structure / Algorithm | Operation | Best Case | Worst Case |
| :--- | :--- | :--- | :--- |
| Queue | Enqueue (with `rear`) | $O(1)$ | $O(1)$ |
| Queue | Dequeue | $O(1)$ | $O(1)$ |
| Doubly Linked List | Insert at end (with `tail`) | $O(1)$ | $O(1)$ |
| Doubly Linked List | Search by ID | $O(1)$ | $O(n)$ |
| Doubly Linked List | Delete by ID | $O(1)$ | $O(n)$ |
| Selection Sort | Sorting | $O(n^2)$ | $O(n^2)$ |
| Insertion Sort | Sorting | $O(n)$ | $O(n^2)$ |

### Why do the sorting algorithms have different complexities?
* **Selection Sort:** **$O(n^2)$ in all cases** because it must scan the entire remaining unsorted portion of the list on every pass to find the minimum element, regardless of whether the list is already sorted.
* **Insertion Sort:** **Best case: $O(n)$** because when the list is already sorted in ascending order, each element is compared only once with its immediate predecessor and no shifts are needed. (In the worst case, when sorted in reverse order, it requires $O(n^2)$ comparisons and shifts.)