# Data structures and algorithms

I use Java for most of my practice. These four solutions show how I approach search, traversal and dependencies. Each link opens the submitted code.

| Problem | Approach in this file | Time | Extra space |
| --- | --- | --- | --- |
| [Two Sum](Data%20Structures%20%26%20Algorithms/0001-two-sum/solution.java) | Check each distinct pair | O(n²) | O(1) |
| [Number of Islands](Data%20Structures%20%26%20Algorithms/0200-number-of-islands/solution.java) | Flood-fill each new island with recursive DFS | O(rows × cols) | O(rows × cols) worst-case stack |
| [Course Schedule](Data%20Structures%20%26%20Algorithms/0207-course-schedule/solution.java) | Process courses with zero remaining prerequisites using Kahn’s algorithm | O(V + E) | O(V + E) |
| [Longest Increasing Subsequence](Data%20Structures%20%26%20Algorithms/0300-longest-increasing-subsequence/solution.java) | Binary search for the first tail greater than or equal to the current value | O(n log n) | O(n) |

## Questions to revisit

- **Two Sum** — For `[3, 3]` and target `6`, how would a one-pass hash map avoid using the same index twice?
- **Number of Islands** — The solution modifies the grid. How would you preserve the input and avoid recursion on a long, narrow island?
- **Course Schedule** — If one component has a cycle and another has none, why does comparing the processed count to the total still detect the cycle?
- **Longest Increasing Subsequence** — Why must a repeated value replace a tail instead of extending the sequence? Try `[2, 2, 2]`.

## Running a solution

Browse the [problem archive](Data%20Structures%20%26%20Algorithms/). Each submission runs independently in its problem’s judge. For local Java practice, copy one solution into a scratch file, add any needed `java.util` imports and call the method from a small test harness. Several problems use the same `Solution` class name.

The archive also includes C++, JavaScript, Python and SQL practice.
