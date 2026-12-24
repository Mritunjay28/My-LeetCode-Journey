class Solution {
    public int maximumSum(int[] arr) {
        int max = arr[0];
        int sum = arr[0];
        int del = arr[0];

        for(int i = 1; i < arr.length; i++) {
            del = Math.max(sum, del + arr[i]);
            sum = Math.max(arr[i], sum + arr[i]);

            max = Math.max(max, Math.max(sum, del));
        }

        return max;
    }
}