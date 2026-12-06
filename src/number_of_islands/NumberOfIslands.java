package number_of_islands;

public class NumberOfIslands {
    public int numIslands(char[][] grid) {
        int count = 0;
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        boolean previous[][] = new boolean[1][1];

        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[row].length; column++) {
                if (previous[row][column]) {
                    if (column == 0) {
                        previous[row][column] = false;
                    }
                    visited[row][column] = true;
                }
            }
        }

        return count;
    }
}
