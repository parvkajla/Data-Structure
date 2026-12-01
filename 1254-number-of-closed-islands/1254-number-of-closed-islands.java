class Solution {
    public int closedIsland(int[][] grid) {
        int m= grid.length;
        int n= grid[0].length;
        boolean[][] visited= new boolean[m][n];
        for(int i=0; i<m; i++){
            if(grid[i][0]==0) bfs(i, 0, grid, visited);
            if(grid[i][n-1]==0) bfs(i, n-1, grid, visited);
        }
        for(int i=0; i<n; i++){
            if(grid[0][i]==0) bfs(0, i, grid, visited);
            if(grid[m-1][i]==0) bfs(m-1, i, grid, visited);
        }
        int c=0;
        for(int i=0; i<m;  i++){
            for(int j=0; j<n; j++){
                if(!visited[i][j] && grid[i][j]==0){

                    c++;
                    bfs(i, j, grid, visited);
                }
            }
        }
        return c;
    }
    private  void bfs(int r, int c, int[][] grid, boolean[][] visited){
        int[] rd= {0,0,1,-1};
        int[] cd= {1,-1,0,0};
        Queue<int[]> q= new LinkedList<>();
        q.offer(new int[]{r, c});
        visited[r][c]=true;
        while(!q.isEmpty()){
            int[] curr= q.poll();
            int cr= curr[0];
            int cc= curr[1];
            for(int i=0; i<4; i++){
                int nr= cr+rd[i];
                int nc= cc+cd[i];
                if(nr>=0 && nc>=0 && nr<grid.length && nc<grid[0].length && !visited[nr][nc] && grid[nr][nc]==0){
                    visited[nr][nc]=true;
                    q.offer(new int[]{nr, nc});
                }
            }
        }
    }
}