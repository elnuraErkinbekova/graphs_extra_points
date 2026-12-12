## 1. Problem
LeetCode problem: [200. Number of Islands](https://leetcode.com/problems/number-of-islands/)

We are given a grid with land ("1") and water ("0"). We need to count how many separate islands there are. Land cells belong to the same island if they are connected horizontally or vertically.

## 2. Graph Model
Each land cell is a vertex. There is an edge between two land cells if they are next to each other horizontally or vertically. Water cells are not vertices. So one island is one connected component of the graph, and we basically need to count the connected components.

We don't need to build a list of edges, because the grid already tells us who the neighbors are. For the cell (row, column), the neighbors can only be (row + 1, column), (row - 1, column), (row, column + 1) and (row, column - 1). We just check if they are inside of the grid and if they are land.

Diagonal cells are not connected, because the problem only allows horizontal and vertical connections. Two diagonal cells only touch at the corner, so there is no edge between them. That's why we only check 4 directions and not 8.

## 3. Chosen Algorithm
My approach is to use DFS. I go through every cell of the grid with two for loops. If the cell is land, it means we found a new island, so we increase "count" by 1 and call "dfs" on this cell.

My base case in "dfs" is to return if we are outside of the grid or if the cell is not "1". Otherwise, we change the cell to "0" and call "dfs" on the cell below, above, to the right and to the left.

DFS fits here, because starting from one land cell it visits every cell of that island and nothing else. I don't use a separate visited array. Changing "1" to "0" marks the cell as visited. It saves memory, but it also changes the given grid.

BFS with a queue would also work here with the same time complexity.

## 4. Step-by-step Trace
Example grid (with 4 rows, 4 columns):

```
      c0 c1 c2 c3
r0     1  1  0  0
r1     1  0  0  1
r2     0  0  1  1
r3     0  1  0  0
```

1) Start at (0,0). It is land, so "count" becomes 1 and we call "dfs".
2) Mark (0,0) as visited. Go down to (1,0). It is land, so mark it.
3) From (1,0) there is no more unvisited land, so we go back to (0,0).
4) From (0,0) go right to (0,1). It is land, so mark it. No more unvisited land around, so the first island is done.
5) The loops continue. (0,1) is now "0", so we don't count it again.
6) Next land cell is (1,3). "count" becomes 2.
7) Mark (1,3). Go down to (2,3), mark it. From (2,3) go left to (2,2), mark it. The second island is done.
8) Next land cell is (3,1). "count" becomes 3. It has no land neighbors, so the third island is just one cell.
9) No more land is left. We return 3. End.

So: cells marked with the number of the island that visited them:

```
      c0 c1 c2 c3
r0     A  A  .  .
r1     A  .  .  B
r2     .  .  B  B
r3     .  C  .  .

A = island 1, B = island 2, C = island 3, . = water
```

(3,1) and (2,2) are diagonal. That's why they are two different islands.

## 5. Correctness
When we find a land cell that is still "1", it means no previous DFS reached it, so it belongs to an island that we haven't counted yet. We count it once. Then DFS visits every cell that can be reached from it horizontally or vertically, which is the whole island, and changes all of them to "0". Because of that the loops will never start a new count from the same island. And since the loops check every cell, we can't miss any island. So each island is counted exactly once.

## 6. Time and Space Complexity
The time complexity of my solution is O(m * n), where m is the number of rows and n is the number of columns. The loops check every cell once. Each land cell is changed to "0" only once, and from it we make only 4 calls. So it is a constant amount of work for each cell.

The auxiliary space complexity is O(m * n) in the worst case. I don't create a visited array, but each recursive call is placed on the call stack. If the whole grid is land, the recursion can go m * n calls deep.

## 7. Edge Cases and Tests

| Case | Grid (rows) | Expected | My result |
|---|---|---|---|
| Multiple islands | 1100, 1001, 0011, 0100 | 3 | 3 |
| All water | 000, 000 | 0 | 0 |
| Single large island | 111, 111 | 1 | 1 |
| Only diagonal land | 10, 01 | 2 | 2 |
| One land cell | 1 | 1 | 1 |


## 8. Evidence and Video
I have saved them in the number_of_islands folder, not here.
