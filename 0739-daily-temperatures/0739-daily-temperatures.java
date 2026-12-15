class Solution {
    public int[] dailyTemperatures(int[] temp) {
        Stack<Integer> st = new Stack<>();
        int n = temp.length;
        int[] ans = new int[n];
        for(int i=0;i<n;i++){
            if(st.isEmpty()) st.push(i);
            else{
                while(!st.isEmpty() && temp[st.peek()] < temp[i]){
                    int x = st.pop();
                    ans[x] =  i-x;
                }
                st.push(i);
            }
        }
        return ans;
    }
}