package rotting_oranges;

import java.util.*;

public class RottingOranges {
    public int orangesRotting(int[][] grid) {
        int rowCount = grid.length;
        int columnCount = grid[0].length;
        Queue<int[]> queue = new LinkedList<>();
        int freshCount = 0;

        for (int row = 0; row < rowCount; row++) {
            for (int column = 0; column < columnCount; column++) {
                if (grid[row][column] == 2) {
                    queue.add(new int[]{row, column});
                } else if (grid[row][column] == 1) {
                    freshCount++;
                }
            }
        }

        int minutes = 0;
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        while (!queue.isEmpty() && freshCount > 0) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                int[] current = queue.poll();
                for (int[] direction : directions) {
                    int adjRow = current[0] + direction[0];
                    int adjColumn = current[1] + direction[1];
                    if (adjRow >= 0 && adjColumn >= 0
                            && adjRow < rowCount && adjColumn < columnCount
                            && grid[adjRow][adjColumn] == 1) {
                        grid[adjRow][adjColumn] = 2;
                        freshCount--;
                        queue.add(new int[]{adjRow, adjColumn});
                    }
                }
            }
            minutes++;
        }

        if (freshCount == 0) {
            return minutes;
        } else {
            return -1;
        }
    }

    public static void main(String[] args) {
        RottingOranges solution = new RottingOranges();

        System.out.println(solution.orangesRotting(new int[][]{{2, 1, 1, 1}, {1, 1, 0, 0}, {0, 1, 1, 2}}));
        System.out.println(solution.orangesRotting(new int[][]{{0, 2}}));
        System.out.println(solution.orangesRotting(new int[][]{{0}}));
        System.out.println(solution.orangesRotting(new int[][]{{2, 1, 1}, {0, 1, 1}, {1, 0, 1}}));
        System.out.println(solution.orangesRotting(new int[][]{{1}}));
        System.out.println(solution.orangesRotting(new int[][]{{2, 1, 1, 1, 2}}));
    }
}
