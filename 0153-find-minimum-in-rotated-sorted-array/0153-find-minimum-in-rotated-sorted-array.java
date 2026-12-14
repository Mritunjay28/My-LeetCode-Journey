class Solution {
    public int findMin(int[] nums) {
        int ans = Integer.MAX_VALUE;;
        int s=0,e=nums.length-1;
        while(s<=e){
            int mid = s+(e-s)/2;
            ans = Math.min(ans, nums[mid]);

            if(nums[mid] > nums[e])  s=mid+1;
            else e=mid-1;
        }

        return ans;
    }
}
/*
12345678 => min mid max => then e=mid-1
67812345  => max mid max => then if e>s then s=mid+1
34567812 => min mid min => then if e<s then s=mid+1
87654321 => max mid min => s=mid+1
*/