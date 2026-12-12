## 1. Problem
LeetCode problem: [207. Course Schedule](https://leetcode.com/problems/course-schedule/)

We are given the number of courses and a list of prerequisites. A pair [a, b] means that we need to take course b before course a. We need to return true if it is possible to complete all courses and false if it is not.

## 2. Graph Model
Each course is a vertex. Each prerequisite is a directed edge. If course b is required before course a, then we draw b -> a. So the arrow goes from the course we take first to the course that it opens.

A directed cycle makes completion impossible. For example, if we have 1 -> 2 -> 3 -> 1, then course 2 needs 1, course 3 needs 2, and course 1 needs 3. None of them can be taken first, so we can never start any of them.

## 3. Chosen Algorithm
My approach is to use BFS with in-degrees (Kahn's algorithm). In-degree of a course is the number of prerequisites that are still not completed.

First, I make an adjacency list "graph" and an array "inDegree". For each pair I add the edge from the required course to the course, and increase the in-degree of the course. Then I put all courses with in-degree 0 into the queue, because we can take them right away. While the queue is not empty, we take one course, increase "takenCount" and decrease the in-degree of every next course. If some in-degree becomes 0, we add that course to the queue. In the end we return "takenCount == numCourses".

It fits here, because it does the same thing we would do in real life, which is to take only the courses whose prerequisites are done. DFS with visit states would also work, but it uses recursion.

## 4. Step-by-step Trace

### Possible schedule
numCourses = 4, prerequisites = [[1,0],[2,0],[3,1],[3,2]]

```mermaid
graph LR
    0 --> 1
    0 --> 2
    1 --> 3
    2 --> 3
```

| Step | Course taken | inDegree [0,1,2,3] | Queue | takenCount |
|---|---|---|---|---|
| Start | - | [0,1,1,2] | [0] | 0 |
| 1 | 0 | [0,0,0,2] | [1,2] | 1 |
| 2 | 1 | [0,0,0,1] | [2] | 2 |
| 3 | 2 | [0,0,0,0] | [3] | 3 |
| 4 | 3 | [0,0,0,0] | [] | 4 |

"takenCount" is 4 and "numCourses" is 4, so we return true. End.

### Impossible schedule
numCourses = 4, prerequisites = [[1,0],[2,1],[3,2],[1,3]]

```mermaid
graph LR
    0 --> 1
    1 --> 2
    2 --> 3
    3 --> 1
```

| Step | Course taken | inDegree [0,1,2,3] | Queue | takenCount |
|---|---|---|---|---|
| Start | - | [0,2,1,1] | [0] | 0 |
| 1 | 0 | [0,1,1,1] | [] | 1 |

1) Only course 0 has in-degree 0, so we take it.
2) Course 1 goes from 2 to 1. It is not 0, because it still waits for course 3.
3) The queue is empty, but courses 1, 2 and 3 are not taken. This is when the cycle is detected.
4) "takenCount" is 1 and "numCourses" is 4, so we return false. End.

## 5. Correctness
A course goes into the queue only when its in-degree is 0, which means all of its prerequisites are already taken. So every course that we count can really be completed.

If there is a cycle, every course in the cycle has a prerequisite that is also in the cycle. So their in-degree can never become 0, they never go into the queue, and "takenCount" is smaller than "numCourses".

If there is no cycle, then among the courses that are left there is always at least one with no prerequisites left. Otherwise we could keep going backwards from prerequisite to prerequisite, and since there is a limited number of courses, we would have to repeat one, which is a cycle. So the queue doesn't get empty until all courses are taken.

## 6. Time and Space Complexity
The time complexity of my solution is O(V + E), where V is the number of courses and E is the number of prerequisites. Building the graph takes V + E steps. Then each course goes into the queue at most once, and each edge is checked at most once.

The auxiliary space complexity is also O(V + E), because the adjacency list stores all the courses and edges, and "inDegree" and the queue hold at most V elements.

## 7. Edge Cases and Tests

| Case | numCourses, prerequisites | Expected | My result |
|---|---|---|---|
| Acyclic | 4, [[1,0],[2,0],[3,1],[3,2]] | true | true |
| Cycle after a normal course | 4, [[1,0],[2,1],[3,2],[1,3]] | false | false |
| Two courses need each other | 2, [[1,0],[0,1]] | false | false |
| No prerequisites | 3, [] | true | true |

## 8. Evidence and Video
I have saved them in the course_schedule folder, not here.
