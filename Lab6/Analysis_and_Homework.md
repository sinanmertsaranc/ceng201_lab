# Lab 6: Algorithm Analyses and Recursive Algorithms

## Exercise 1 - D. Analysis

### 1. Current Page After Each Operation
| Operation | Current page |
| :--- | :--- |
| Initial state | `null` |
| Visit Google | `google.com` |
| Visit YouTube | `youtube.com` |
| Go back | `google.com` |
| Visit Facebook | `Facebook.com` |
| Go back | `google.com` |
| Go forward | `Facebook.com` |
| Visit StackOverflow | `stackoverflow.com` |

### 2. What happens to the forward stack when a new page is visited?
The `forwardStack` is completely cleared (all elements are popped until it is empty) because visiting a new page starts a new navigation branch and invalidates any previously undone forward history.

### 3. Why are stacks appropriate for this problem?
Browser navigation follows the **LIFO (Last-In, First-Out)** principle: going back always returns to the most recently visited page, and going forward returns to the most recently backed-out page. Stacks provide $O(1)$ insertion (`push`) and removal (`pop`) at the top, making them ideal for tracking chronological navigation states.

### 4. Time Complexity of Methods
| Method | Time Complexity | Explanation |
| :--- | :--- | :--- |
| `push()` | $O(1)$ | Creates a new node and updates the `top` pointer in constant time without traversal. |
| `pop()` | $O(1)$ | Retrieves `top.data` and advances `top` to `top.next` in constant time. |
| `peek()` | $O(1)$ | Directly reads `top.data` without modifying pointers or traversing nodes. |
| `visit()` | $O(n)$ (Worst Case) | Pushing onto `backStack` takes $O(1)$, but `clearStack(forwardStack)` pops all $n$ elements in `forwardStack` one by one. |
| `goBack()` | $O(1)$ | Performs one `isEmpty()`, one `push()`, and one `pop()`, all of which run in constant time. |
| `goForward()` | $O(1)$ | Performs one `isEmpty()`, one `push()`, and one `pop()`, all of which run in constant time. |

---

## Exercise 2 - Time Complexity Analysis

| Measurement | Complexity | Explanation |
| :--- | :--- | :--- |
| Time complexity | $O(n)$ | Each recursive call swaps 2 elements (left and right) and moves both pointers inward by 1 step. For an array of size $n$, there are $n/2$ recursive calls, each taking $O(1)$ time, resulting in $O(n/2) = O(n)$ total time. |

---

## HOMEWORK

### A. Operation Complexity Analysis
*(Note: Singly Linked List maintains only `head`; Doubly Linked List maintains `head` and `tail`; Stack maintains `top`; Queue maintains `front` and `rear`.)*

| Operation | Singly Linked List | Doubly Linked List | Stack | Queue |
| :--- | :--- | :--- | :--- | :--- |
| Insert at beginning | $O(1)$ | $O(1)$ | $O(1)$ | $O(1)$ |
| Insert at end | $O(n)$ | $O(1)$ | $O(n)$ | $O(1)$ |
| Delete from beginning | $O(1)$ | $O(1)$ | $O(1)$ | $O(1)$ |
| Delete from end | $O(n)$ | $O(1)$ | $O(n)$ | $O(n)$ |
| Access the middle element | $O(n)$ | $O(n)$ | $O(n)$ | $O(n)$ |
| Search for a value | $O(n)$ | $O(n)$ | $O(n)$ | $O(n)$ |
| Peek at first/top element | $O(1)$ | $O(1)$ | $O(1)$ | $O(1)$ |

### B. Scenario Analysis

**Scenario 1:**
* **Chosen Data Structure:** **Stack** (or **Singly Linked List**). A Stack is the most purpose-built choice because its native operations (`push` and `pop`) operate strictly at the top/beginning.
* **Complexity:** Both insertion at the beginning and deletion from the beginning take **$O(1)$** time.

**Scenario 2:**
* **Chosen Data Structure:** **Doubly Linked List**.
* **Why Doubly Linked List is more suitable:** Nodes contain both `next` and `prev` pointers, enabling bidirectional traversal (moving forward and backward through songs). Furthermore, having a `tail` reference with a `prev` pointer allows direct access to the second-to-last node when removing the last song.
* **Complexity of deleting the last element:**
  * **Doubly Linked List:** **$O(1)$** (using `tail = tail.prev`).
  * **Singly Linked List:** **$O(n)$** (must traverse from `head` to find the node right before the last node, even if a `tail` pointer existed).

**Scenario 3:**
* **Chosen Data Structure:** **Queue**.
* **Complexities:** Insertion (`enqueue` at `rear`) is **$O(1)$**, and deletion (`dequeue` from `front`) is **$O(1)$**.
* **Why a Stack is inappropriate:** A Stack follows **LIFO (Last-In, First-Out)** order, meaning the most recently submitted document would be printed first while earlier documents starve at the bottom. Printing requires **FIFO (First-In, First-Out)** fairness.

### C. Sequence Analysis
List: `(Head) 10 -> 20 -> 30 -> 40 -> 50 -> null` (No `tail` pointer)

**a. Time complexity of each operation:**
1. **Insert 5 at the beginning:** $O(1)$ — updates `head` directly (`5 -> 10 -> 20 -> 30 -> 40 -> 50`).
2. **Insert 60 at the end:** $O(n)$ — traverses from `head` to `50` to attach `60` (`5 -> 10 -> 20 -> 30 -> 40 -> 50 -> 60`).
3. **Delete the node containing 30:** $O(n)$ — traverses from `head` to find `20` (predecessor of `30`) and bypasses `30` (`5 -> 10 -> 20 -> 40 -> 50 -> 60`).
4. **Search for 40:** $O(n)$ — traverses sequentially from `head` until `40` is found.
5. **Delete the last node (60):** $O(n)$ — traverses from `head` to `50` and sets `50.next = null` (`5 -> 10 -> 20 -> 40 -> 50`).
6. **Access the middle element (20):** $O(n)$ — traverses $n/2$ nodes from `head`.

**b. Which operations require traversing the list?**
Operations **2, 3, 4, 5, and 6** all require traversing the list from `head`. Only operation **1** (Insert 5 at the beginning) avoids traversal.

**c. How would the complexity of deleting the last node change in a Doubly Linked List with `head` and `tail`?**
It would improve from **$O(n)$ to $O(1)$**, because `tail` points directly to the last node and `tail.prev` gives immediate access to the preceding node without traversing the list.

**d. If the list contains 10,000 elements instead of 5, which operations become significantly more expensive?**
All **$O(n)$ operations (Operations 2, 3, 4, 5, and 6)** become significantly more expensive because the number of pointer hops scales linearly with $n$ (up to 10,000 steps instead of 5), whereas Operation 1 remains $O(1)$ regardless of list size.