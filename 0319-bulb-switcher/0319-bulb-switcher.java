class Solution {
    public int bulbSwitch(int n) {
        if(n==0) return 0;
        if(n<=3) return 1;
        int count=1;
        for(int i=2;i<=33000;i++){
            if(i*i<=n) count++;
            else break;
        }
        return count;
    }
}