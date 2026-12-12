package number_of_islands;

public class NumberOfIslands {
    public int numIslands(char[][] grid) {
        int count = 0;
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[0].length; column++) {
                if (grid[row][column] == '1') {
                    count++;
                    dfs(grid, row, column);
                }
            }
        }
        return count;
    }

    private void dfs(char[][] grid, int row, int column) {
        if (row < 0 || column < 0 || row >= grid.length || column >= grid[0].length || grid[row][column] != '1') {
            return;
        }
        grid[row][column] = '0';
        dfs(grid, row + 1, column);
        dfs(grid, row - 1, column);
        dfs(grid, row, column + 1);
        dfs(grid, row, column - 1);
    }

    public static void main(String[] args) {
        NumberOfIslands solution = new NumberOfIslands();

        char[][] multiple = {
                {'1', '1', '0', '0'},
                {'1', '0', '0', '1'},
                {'0', '0', '1', '1'},
                {'0', '1', '0', '0'}
        };
        char[][] allWater = {{'0', '0', '0'}, {'0', '0', '0'}};
        char[][] oneIsland = {{'1', '1', '1'}, {'1', '1', '1'}};
        char[][] diagonal = {{'1', '0'}, {'0', '1'}};
        char[][] oneCell = {{'1'}};

        System.out.println(solution.numIslands(multiple));
        System.out.println(solution.numIslands(allWater));
        System.out.println(solution.numIslands(oneIsland));
        System.out.println(solution.numIslands(diagonal));
        System.out.println(solution.numIslands(oneCell));
    }
}
