class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
       int[] arr = new int[101];
        for(int i=0;i<bulbs.size();i++) {
            if(arr[bulbs.get(i)]==0) arr[bulbs.get(i)]++;
            else arr[bulbs.get(i)]--;
        }

        for(int i=1;i<101;i++) if(arr[i]>0) ans.add(i);

        return ans;
        
    }
}