class Solution {
    public boolean possibleToStamp(int[][] grid, int H, int W) {
        int n = grid.length;
        int m = grid[0].length;

        int[][] prefix = new int[n + 1][m + 1];
        int[][] diff = new int[n + 2][m + 2];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                prefix[i][j] = grid[i - 1][j - 1] + prefix[i - 1][j] + prefix[i][j - 1] - prefix[i - 1][j - 1];
            }
        }

        for (int i = H; i <= n; i++) {
            for (int j = W; j <= m; j++) {

                int li = i - H;
                int lj = j - W;

                int cnt = prefix[i][j]- prefix[li][j] - prefix[i][lj] + prefix[li][lj];

                if (cnt == 0) {
                    diff[li + 1][lj + 1]++;
                    diff[i + 1][lj + 1]--;
                    diff[li + 1][j + 1]--;
                    diff[i + 1][j + 1]++;
                }
            }
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                diff[i][j] += diff[i - 1][j] + diff[i][j - 1] - diff[i - 1][j - 1];
                
                if (grid[i - 1][j - 1] == 0 && diff[i][j] == 0) return false;
            }
        }

        return true;
    }
}