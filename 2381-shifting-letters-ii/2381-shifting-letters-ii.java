class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
        int[] arr1 = new int[s.length()];
        int[] arr2 = new int[s.length()];
        for(int i=0;i<shifts.length;i++){
            if(shifts[i][2]==1){
                arr1[shifts[i][0]]++;
            if(shifts[i][1]+1 <s.length()) arr1[shifts[i][1]+1]--;
            }
            else{
                 arr2[shifts[i][1]]++;
            if(shifts[i][0]-1 >=0) arr2[shifts[i][0]-1]--; 
            }
        }
        for(int i=1;i<arr1.length;i++) arr1[i]+=arr1[i-1];
        for(int i=arr2.length-2;i>=0;i--) arr2[i]+=arr2[i+1];
        for(int i=0;i<arr1.length;i++) arr1[i]-=arr2[i];

        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++){
            int ch = s.charAt(i)-'a';
            ch+=arr1[i];
            ch%=26;
            if(ch<0) ch+=26;
            sb.append((char)('a'+ch));
        }

        return sb.toString();
    }
}