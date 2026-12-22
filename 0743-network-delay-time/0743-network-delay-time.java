class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++)
            adj.add(new ArrayList<>());
        for (int i = 0; i < times.length; i++) {
            adj.get(times[i][0] - 1).add(new int[] { times[i][1] - 1, times[i][2] });
        }
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);

        Queue<int[]> q = new PriorityQueue<>((a, b) -> (a[1] - b[1]));
        q.add(new int[] { k - 1, 0 });
        dist[k - 1] = 0;

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int u = curr[0];
            int w = curr[1];

            if (w > dist[u])
                continue;

            for (int[] nei : adj.get(u)) {
                int v = nei[0];
                int d = nei[1];

                if (dist[v] > w + d) {
                    dist[v] = w + d;
                    q.add(new int[] { v, w + d });
                }
            }
        }

        int max = -1;
        for (int i = 0; i < n; i++) {
            if (dist[i] == Integer.MAX_VALUE)
                return -1;
            max = Math.max(max, dist[i]);
        }

        return max;
    }
}