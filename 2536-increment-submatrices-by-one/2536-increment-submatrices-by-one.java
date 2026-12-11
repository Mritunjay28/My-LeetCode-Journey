class Solution {
    public int[][] rangeAddQueries(int n, int[][] queries) {
        int[][] mat = new int[n][n];
        for(int i=0;i<queries.length;i++){
            int x1= queries[i][0];
            int y1= queries[i][1];
            int x2= queries[i][2];
            int y2= queries[i][3];
            mat[x1][y1]++;
            if(y2+1<n) mat[x1][y2+1]--;
            if(x2+1<n) mat[x2+1][y1]--;
            if(y2+1<n && x2+1<n ) mat[x2+1][y2+1]++;
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i==0 && j==0) continue;
                else if(i==0) mat[i][j]+=mat[i][j-1];
                else if(j==0) mat[i][j]+=mat[i-1][j];
                else mat[i][j]+= mat[i][j-1] + mat[i-1][j] - mat[i-1][j-1];
            }
        }

        return mat;

    }
}