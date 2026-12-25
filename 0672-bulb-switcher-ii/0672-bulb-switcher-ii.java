class Solution {
    HashSet<String> visited = new HashSet<>();
    
    public int flipLights(int n, int presses) {
        HashSet<String> set = new HashSet<>();
        char[] arr = new char[n];
        for(int i=0;i<n;i++) arr[i]='t';
        f(arr,presses,set);
        return set.size();
    }
    
    public void f(char[] arr,int p,HashSet<String> set){
        if(p==0){
            set.add( new String(arr));
            return ;
        }

        String key = new String(arr) + "#" + p;
        if (!visited.add(key)) return;

        int n = arr.length;
        char[] temp = arr.clone();
        
        // for button 1 
        for(int i=0;i<n;i++){
            if(temp[i]=='f') temp[i]='t';
            else temp[i]='f';
        }
        f(temp,p-1,set);

        // for button 2 
        temp = arr.clone();
        for(int i=1;i<n;i+=2){
            if(temp[i]=='f') temp[i]='t';
            else temp[i]='f';
        }
        f(temp,p-1,set);

        // for button 3 
        temp = arr.clone();
        for(int i=0;i<n;i+=2){
            if(temp[i]=='f') temp[i]='t';
            else temp[i]='f';
        }
        f(temp,p-1,set);

        // for button 4 
        temp = arr.clone();
        for(int k=0;k<n;k++){
            int x = 3*k;
            if(x>=n) break;
            if(temp[x]=='f') temp[x]='t';
            else temp[x]='f';
        }
        f(temp,p-1,set);
    }
}