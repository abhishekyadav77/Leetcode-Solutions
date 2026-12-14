class Solution {
    public int countPyramids(int[][] grid) {
        return count(grid, false) + count(grid, true);
    }

    private int count(int[][] grid, boolean reverse) {
        int m = grid.length;
        int n = grid[0].length;
        int total = 0;
        int[] prev = new int[n + 2];

        for (int i = 0; i < m; i++) {
            int row = reverse ? m - 1 - i : i;
            int[] curr = new int[n + 2];

            for (int j = 0; j < n; j++) {
                if (grid[row][j] == 1) {
                    // +1 padding on column index avoids boundary checks
                    int c = j + 1;
                    curr[c] = 1 + Math.min(prev[c - 1], Math.min(prev[c], prev[c + 1]));
                    total += curr[c] - 1;
                }
            }
            prev = curr;
        }
        return total;
    }
}