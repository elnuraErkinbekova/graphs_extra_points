## 1. Problem
LeetCode problem: [994. Rotting Oranges](https://leetcode.com/problems/rotting-oranges/)

We are given a grid where 0 is an empty cell, 1 is a fresh orange and 2 is a rotten orange. Every minute a rotten orange makes the fresh oranges next to it rotten too. We need to return the minimum number of minutes until there are no fresh oranges left. If some fresh orange can never become rotten, we need to return -1.

## 2. Graph Model
Each cell with an orange is a vertex. There is an edge between two oranges if they are next to each other horizontally or vertically. Empty cells are not vertices, so rot can't go through them. We don't need to build the edges, because we can find the neighbors by adding the 4 directions to the current row and column.

## 3. Chosen Algorithm
My approach is to use multi-source BFS. First, I go through the whole grid. I put every rotten orange into the queue and I count the fresh oranges in "freshCount". Then, while the queue is not empty and there are still fresh oranges, I take the current size of the queue ("levelSize") and process only that many oranges. That is one minute. For each of them I check the 4 neighbors. If the neighbor is fresh, we make it rotten, decrease "freshCount" and add it to the queue. In the end, if "freshCount" is 0, we return "minutes". Otherwise we return -1.

BFS fits here, because it goes level by level, and one level is exactly one minute.

All initially rotten oranges must be in the queue before BFS begins, because they all start spreading at the same time, at minute 0. If we did BFS from one rotten orange and only then from another, the second one would start too late and the number of minutes could be bigger than it really is.

DFS is not a good choice here, because it goes deep into one path first, so it could reach an orange by a long way before the short way.

## 4. Step-by-step Trace
Example: grid = [[2,1,1,1],[1,1,0,0],[0,1,1,2]]

2 = rotten, 1 = fresh, 0 = empty. Cells are written as (row, column).

```
Minute 0      Minute 1      Minute 2      Minute 3
2 1 1 1       2 2 1 1       2 2 2 1       2 2 2 2
1 1 0 0   ->  2 1 0 0   ->  2 2 0 0   ->  2 2 0 0
0 1 1 2       0 1 2 2       0 2 2 2       0 2 2 2
```

| Minute | Queue (frontier) | Fresh left ("freshCount") |
|---|---|---|
| 0 | (0,0), (2,3) | 7 |
| 1 | (1,0), (0,1), (2,2) | 4 |
| 2 | (1,1), (0,2), (2,1) | 1 |
| 3 | (0,3) | 0 |

1) Go through the grid. There are two rotten oranges, (0,0) and (2,3), so both go into the queue. "freshCount" = 7.
2) Minute 1: "levelSize" is 2. From (0,0) we rot (1,0) and (0,1). From (2,3) we rot (2,2). "freshCount" = 4.
3) Minute 2: "levelSize" is 3. From (1,0) we rot (1,1). From (0,1) we rot (0,2). From (2,2) we rot (2,1). "freshCount" = 1.
4) Minute 3: "levelSize" is 3. From (1,1) there is nothing new. From (0,2) we rot (0,3). From (2,1) there is nothing new. "freshCount" = 0.
5) There are no fresh oranges left, so the loop stops. We return 3. End.

## 5. Correctness
BFS processes the oranges in the order of their distance from the closest rotten orange. All oranges that are 1 step away become rotten in minute 1, all that are 2 steps away in minute 2, etc... Rot can only move 1 step per minute, so an orange can't become rotten earlier than its distance. And BFS makes it rotten exactly at that minute. So the minute when the last fresh orange becomes rotten is the minimum time.

We change a fresh orange to 2 right when we add it to the queue, so the same orange can't be added twice. If the queue becomes empty and "freshCount" is still bigger than 0, it means those oranges are not connected to any rotten orange, so we return -1.

## 6. Time and Space Complexity
The time complexity of my solution is O(m * n), where m is the number of rows and n is the number of columns. First we check every cell once. Then each orange goes into the queue at most once, and for each one we check only 4 neighbors.

The auxiliary space complexity is O(m * n), because in the worst case the queue can hold a number of oranges that grows with the size of the grid, for example when most of the grid is rotten from the start.

## 7. Edge Cases and Tests

| Case | Grid | Expected | My result |
|---|---|---|---|
| Normal example | [[2,1,1,1],[1,1,0,0],[0,1,1,2]] | 3 | 3 |
| No fresh oranges | [[0,2]] | 0 | 0 |
| Empty cell only | [[0]] | 0 | 0 |
| Unreachable fresh orange | [[2,1,1],[0,1,1],[1,0,1]] | -1 | -1 |
| No rotten oranges | [[1]] | -1 | -1 |
| Several rotten oranges | [[2,1,1,1,2]] | 2 | 2 |

## 8. Evidence and Video
I have saved them in the rotting_oranges folder, not here.
