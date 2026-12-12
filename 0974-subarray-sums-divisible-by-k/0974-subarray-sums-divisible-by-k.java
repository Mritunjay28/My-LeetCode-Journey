class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int count=0;
        int i=0,j=0;
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        int sum=0;
        while(j<nums.length){
            sum+=nums[j];
            int pj= sum%k;
            if(pj<0) pj+=k;
            count+= map.getOrDefault(pj,0);
            map.put(pj,map.getOrDefault(pj,0)+1);
            j++;
        }
        return count;
    }
}

/*
(p[j] - p[i])%k==0
so , p[j]-p[i] congruence 0 (mod k)
so p[j] congruence p[i] (mod k)
p[j]%k = p[i]%k 
*/