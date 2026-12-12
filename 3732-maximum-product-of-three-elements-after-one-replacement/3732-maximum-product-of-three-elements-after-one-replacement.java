class Solution {
    public long maxProduct(int[] nums) {
        int n= nums.length;
        long ans=0;
        for(int i=0;i<n;i++) if(nums[i]<0) nums[i]*=-1;
        Arrays.sort(nums);
        ans= nums[n-1];
        ans*= nums[n-2];
        ans*=100000;
        return ans;
    }
}

// [-5,-4,-2,0,3,4,19] then 
// -5-> 10^5 19*15*10^5 we take magnitude 3 ma

// [-5,-4,-2,0,19] -> 19 , -5 ,-10^5