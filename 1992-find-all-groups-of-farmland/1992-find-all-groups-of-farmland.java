class Solution {
    int[][] dir = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};

    void bfs(int[][] land, int i, int j, List<int[]> res) {
        int n = land.length, m = land[0].length;

        land[i][j] = 0;

        Queue<Integer> que = new ArrayDeque<>();
        que.offer(i * m + j);

        int er = -1, ec = -1;

        while (!que.isEmpty()) {
            int size = que.size();

            while (size-- > 0) {
                int idx = que.poll();

                er = idx / m;
                ec = idx % m;

                for (int[] d : dir) {
                    int r = er + d[0];
                    int c = ec + d[1];

                    if (r >= 0 && c >= 0 && r < n && c < m
                            && land[r][c] == 1) {
                        land[r][c] = 0;
                        que.offer(r * m + c);
                    }
                }
            }
        }

        res.add(new int[]{i, j, er, ec});
    }

    public int[][] findFarmland(int[][] land) {
        List<int[]> res = new ArrayList<>();

        for (int i = 0; i < land.length; i++) {
            for (int j = 0; j < land[0].length; j++) {
                if (land[i][j] == 1)
                    bfs(land, i, j, res);
            }
        }

        return res.toArray(new int[res.size()][]);
    }
}