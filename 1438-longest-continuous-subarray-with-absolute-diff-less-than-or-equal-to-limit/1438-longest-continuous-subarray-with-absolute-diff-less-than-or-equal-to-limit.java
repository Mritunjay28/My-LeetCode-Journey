class Solution {
    public int longestSubarray(int[] nums, int limit) {
        int s = 0, e = 0;
        int maxlen = 0;
        Deque<Integer> max = new ArrayDeque<>();
        Deque<Integer> min = new ArrayDeque<>();
        while (e < nums.length) {

            while (!max.isEmpty() && nums[max.peekLast()] <= nums[e]) max.pollLast();
            max.offerLast(e);

            while (!min.isEmpty() && nums[min.peekFirst()] >= nums[e]) min.pollFirst();
            min.offerFirst(e);

            while (nums[max.peekFirst()] - nums[min.peekLast()] > limit) {
                s++;
                while(!max.isEmpty() && max.peekFirst() < s) max.pollFirst();
                while(!min.isEmpty() && min.peekLast() < s) min.pollLast();
            }

            maxlen = Math.max(maxlen, e - s + 1);
            e++;
        }
        return maxlen;
    }
}
/*
[10,1,2,4,7,2]  .
10                 10
10,1                10 1
1                   1
1 2                 2 
1 2 4               4 2 
1 2 4 7             7 4 2 
2 4 7               7 4 2
2 4 7 2             7 4 2
*/