# Lab 6 Analysis and Homework

## Exercise 1 — Browser History

### D1. Current page after each operation

| Operation | Current page |
|---|---|
| Initial state | No page (`null`) |
| Visit Google | `google.com` |
| Visit YouTube | `youtube.com` |
| Go back | `google.com` |
| Visit Facebook | `Facebook.com` |
| Go back | `google.com` |
| Go forward | `Facebook.com` |
| Visit StackOverflow | `stackoverflow.com` |

### D2. What happens to the forward stack when a new page is visited?

The forward stack is cleared. Visiting a new page creates a new navigation path, so pages from the old forward path are no longer reachable with the Forward button.

### D3. Why are stacks appropriate?

Browser navigation needs the most recently visited page first. This is exactly LIFO (last in, first out) behavior. One stack stores pages available through Back, while the other stores pages available through Forward.

### D4. Method time complexities

| Method | Time complexity | Explanation |
|---|---:|---|
| `push()` | O(1) | Adds one node at the linked list's top. |
| `pop()` | O(1) | Removes the top node without traversal. |
| `peek()` | O(1) | Reads the top node directly. |
| `visit()` | O(n) worst case | Pushing the current page is O(1), but clearing up to n forward-stack nodes is O(n). |
| `goBack()` | O(1) | Performs one emptiness check, one push, and one pop. |
| `goForward()` | O(1) | Performs one emptiness check, one push, and one pop. |

## Exercise 2 — Recursive Array Reversal

| Measurement | Complexity | Explanation |
|---|---:|---|
| Time complexity | O(n) | The method processes each element once as part of approximately n/2 swaps. |
| Auxiliary space | O(n) | Recursion uses approximately n/2 call frames, which is linear space. No second array is created. |

## Homework A — Operation Complexity Analysis

The entries below describe the physical linked structures. For a stack, the beginning is its top. For a queue, the beginning is its front and the end is its rear. Inserting at a queue's front or deleting at its rear is not a standard queue operation, although the underlying singly linked structure has the stated cost.

| Operation | Singly linked list (head only) | Doubly linked list (head + tail) | Stack (top) | Queue (front + rear) |
|---|---:|---:|---:|---:|
| Insert at beginning | O(1) | O(1) | O(1) | O(1)* |
| Insert at end | O(n) | O(1) | O(n)* | O(1) |
| Delete from beginning | O(1) | O(1) | O(1) | O(1) |
| Delete from end | O(n) | O(1) | O(n)* | O(n)* |
| Access the middle element | O(n) | O(n) | O(n) | O(n) |
| Search for a value | O(n) | O(n) | O(n) | O(n) |
| Peek at first/top element | O(1) | O(1) | O(1) | O(1) |

`*` This is either a nonstandard ADT operation or requires bypassing the normal stack/queue interface.

## Homework B — Scenario Analysis

### Scenario 1

A singly linked list is a suitable choice. Inserting at the head and deleting the head both take O(1). A stack would also provide these costs if the required behavior is specifically LIFO.

### Scenario 2

A doubly linked list with head and tail references is the best choice. Its `next` and `previous` links support forward and backward movement. The tail points directly to the final song, and its `previous` link reveals the new tail after deletion, so deleting the last element is O(1). In a singly linked list with only a head reference, deleting the last element is O(n), because the list must be traversed to find the second-to-last node.

### Scenario 3

A queue should be used because printing requests must follow FIFO order. Enqueue at the rear is O(1), and dequeue at the front is O(1) when both references are maintained. A stack is inappropriate because its LIFO behavior would print the newest request first instead of the oldest request.

## Homework C — Sequence Analysis

Starting list: `10 -> 20 -> 30 -> 40 -> 50 -> null`

| Step | Operation | Complexity | Result / note |
|---:|---|---:|---|
| 1 | Insert 5 at the beginning | O(1) | `5 -> 10 -> 20 -> 30 -> 40 -> 50` |
| 2 | Insert 60 at the end | O(n) | Traverses from head; list ends in `... -> 50 -> 60`. |
| 3 | Delete the node containing 30 | O(n) | Searches for 30 and its predecessor. |
| 4 | Search for 40 | O(n) | Sequentially traverses nodes until finding 40. |
| 5 | Delete the last node | O(n) | Traverses to the second-to-last node and removes 60. |
| 6 | Access the middle element | O(n) | Traverses to the middle (or uses slow/fast pointers, still linear time). The remaining list is `5 -> 10 -> 20 -> 40 -> 50`, so the middle value is `20`. |

### Answers

**a.** The complexities appear in the table above.

**b.** Steps 2–6 require traversal in the general case. Step 1 does not.

**c.** With a doubly linked list that maintains both head and tail, deleting the final node becomes O(1): update `tail` to `tail.previous`, then set the new tail's `next` to `null`.

**d.** With 10,000 elements, the O(n) operations become significantly more expensive: inserting at the end, deleting/searching for a value, deleting the last node, and accessing the middle element. Inserting at the beginning remains O(1).

