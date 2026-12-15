class Solution {
    public int[][] findFarmland(int[][] land) {
         int m = land.length;
        int n = land[0].length;
        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                // Skip forested cells
                if (land[i][j] == 0) continue;

                // Skip if this cell is not the top-left corner of a rectangle
                if (i > 0 && land[i - 1][j] == 1) continue;
                if (j > 0 && land[i][j - 1] == 1) continue;

                // Find bottom-most row (r2) and right-most column (c2)
                int r2 = i;
                int c2 = j;

                while (r2 + 1 < m && land[r2 + 1][j] == 1) {
                    r2++;
                }
                while (c2 + 1 < n && land[i][c2 + 1] == 1) {
                    c2++;
                }

                result.add(new int[]{i, j, r2, c2});
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}