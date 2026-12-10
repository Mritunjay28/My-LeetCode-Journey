class Solution {
    public int maxConsecutiveAnswers(String answerKey, int k) {
        int t=0,f=0;
        int s=0,e=0;
        int max=0;
        while(e<answerKey.length()){
            if(answerKey.charAt(e)=='T') t++;
            else f++;
            while(t+k<e-s+1 && f+k<e-s+1){
                if(answerKey.charAt(s)=='T') t--;
                else f--;
                s++;
            }
            max=Math.max(max,e-s+1);
            e++;
        }
        return max;
    }
}