class Solution {
    
    public int[][] updateMatrix(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;

       Queue<int[]> q = new LinkedList<>();
       int dist[][] = new int[n][m];
       for(int i = 0;i<n;i++){
        Arrays.fill(dist[i],-1);
        for(int j = 0;j<m;j++){
        if(mat[i][j]==0){
            q.add(new int[]{i,j});
            dist[i][j] = 0;

        }
       }
    }
    int di[] = {-1, 1,0,0};
    int dj[] = {0,0,-1,1};

    while(!q.isEmpty()){
        int curr[] = q.poll();

        int r = curr[0];
        int c = curr[1];
        for(int i = 0;i<4;i++){
            int ni = r+di[i];
            int nj = c+dj[i];

            if(ni>=0 && ni<n && nj>=0 && nj<m && dist[ni][nj]==-1){
                dist[ni][nj] = dist[r][c]+1;
                q.add(new int[]{ni,nj});
            }
        }
    }
    return dist;
}
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna