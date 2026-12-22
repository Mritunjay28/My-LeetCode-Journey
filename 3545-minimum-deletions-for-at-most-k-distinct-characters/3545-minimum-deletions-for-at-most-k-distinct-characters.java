class Solution {
    public int minDeletion(String s, int k) {
        int[] arr = new int[26];
        int count=0;
        for(char x : s.toCharArray()){
            if(arr[x-'a']==0) count++;
            arr[x-'a']++;
        }

        if(count<=k) return 0;

        Arrays.sort(arr);
        int sum=0;
        for(int i=0;i<26;i++){
            if(count<=k) return sum;
            sum+= arr[i];
            if(arr[i]>0) count--;
        }
        return -1;
    }
}