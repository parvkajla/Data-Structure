class Solution {
    public int numIslands(char[][] grid) {
        int m= grid.length;
        int n= grid[0].length;
        boolean[][] vis= new boolean[m][n];
        int ans=0;
        for(int i=0; i<m; i++){
            for(int j=0; j<n ; j++){
                if(!vis[i][j] && grid[i][j]=='1'){
                    ans++;
                    vis[i][j]=true;
                    bfs(i, j, vis, grid);
                }
            }
        }
        return ans;
    }
    private void bfs(int r, int c, boolean[][] vis, char[][] grid){
        int[] rd={1,-1,0,0};
        int[] cd={0,0,1,-1};
        Queue<int[]> q= new LinkedList<>();
        q.offer(new int[]{r, c});
        vis[r][c]=true;
        while(!q.isEmpty()){
            int[] curr= q.poll();
            int cr= curr[0];
            int cc= curr[1];
            for(int i=0; i<4; i++){
                int nr= cr+rd[i];
                int nc= cc+cd[i];
                if(nr>=0 && nc>=0 && nr<grid.length && nc<grid[0].length && !vis[nr][nc] && grid[nr][nc]=='1'){
                    vis[nr][nc]=true;
                    q.offer(new int[]{nr, nc});
                }
            }
        }
    }
}