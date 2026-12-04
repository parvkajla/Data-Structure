class Solution {
    public int closedIsland(int[][] grid) {
        int n= grid.length;
        int m= grid[0].length;
        boolean[][] visited= new boolean[n][m];
        for(int row=0; row<n; row++){
            if(grid[row][0]==0) bfs(grid, row, 0, visited);
            if(grid[row][m-1]==0) bfs(grid, row, m-1, visited);
        }
        for(int col=0; col<m; col++){
            if(grid[0][col]==0) bfs(grid, 0, col, visited);
            if(grid[n-1][col]==0) bfs(grid, n-1, col, visited);
        }
        int ans=0;
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(grid[i][j]==0 && !visited[i][j]){
                    ans++;
                    bfs(grid, i, j, visited);
                }
            }
        }
        return ans;
        
    }
    private void bfs(int[][] grid, int r, int c, boolean[][] visited){
        int[] rd= {1,-1,0,0};
        int[] cd= {0,0,1,-1};

        Queue<int[]> q= new LinkedList<>();
        q.offer(new int[]{r, c});
        visited[r][c]= true;
        
        while(!q.isEmpty()){
            int[] curr= q.poll();
            int cr= curr[0];
            int cc= curr[1];
       
            for(int i=0; i<4; i++){
                int nr=cr+rd[i];
                int nc=cc+cd[i];
                if(nr>=0 && nc>=0 && nr<grid.length && nc<grid[0].length && grid[nr][nc]==0 && !visited[nr][nc]){
                    visited[nr][nc]=true;
                    q.offer(new int[]{nr, nc});
                }
            }
        }
   
    }
}