class Solution {
    public long minimumCost(int[] nums, int k, int dist) {
       int n = nums.length;
        int need = k - 1;

        Comparator<Integer> cmp = (a, b) -> {
            if (nums[a] == nums[b])
                return Integer.compare(a, b);

            return Integer.compare(nums[a], nums[b]);
        };

        TreeSet<Integer> small = new TreeSet<>(cmp);
        TreeSet<Integer> large = new TreeSet<>(cmp);

        long sum = 0;
        long ans = Long.MAX_VALUE;

        int s = 1;

        for (int e = 1; e < n; e++) {

            small.add(e);
            sum += nums[e];

            if (small.size() > need) {
                int idx = small.pollLast();

                sum -= nums[idx];
                large.add(idx);
            }

            if (e - s > dist) {

                if (small.remove(s)) {
                    sum -= nums[s];

                    if (!large.isEmpty()) {
                        int idx = large.pollFirst();

                        small.add(idx);
                        sum += nums[idx];
                    }
                } else {
                    large.remove(s);
                }

                s++;
            }

            if (e - s == dist) {
                ans = Math.min(ans, sum + nums[0]);
            }
        }

        return ans;
    }
}
// min ik-1 = dist+i1(1,2,..) so min ik-1 = dist+1
// n-1 <= i1+dist ,n-1-dist <=i1
// max i1 ik-1 -n+1+dist <=dist , ik-1 <= n-1