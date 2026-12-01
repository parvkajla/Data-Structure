class Solution {
    public int orangesRotting(int[][] grid) {
        int m= grid.length;
        int n= grid[0].length;
        Queue<int[]> q= new LinkedList<>();

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j]==2) q.offer(new int[]{i, j});
            }
        }
        int ans=bfs(q, grid);
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j]==1) return -1;
            }
        }
        return ans;
    }
    private int bfs(Queue<int[]> q, int[][] grid){
        int[] rd= {1,-1,0,0};
        int[] cd= {0,0,1,-1};
        
        
        int ans=-1;
        while(!q.isEmpty()){
            int size= q.size();
            ans++;
            for(int s=0; s<size; s++){
                int[] curr= q.poll();
                int cr= curr[0];
                int cc= curr[1];
                for(int i=0; i<4; i++){
                    int nr= cr+rd[i];
                    int nc= cc+cd[i];
                    if(nr>=0 && nc>=0 && nr<grid.length && nc<grid[0].length && grid[nr][nc]==1){
                        grid[nr][nc]=2;
                        q.offer(new int[]{nr, nc});
                    }
                
                }
            }
        }
        return Math.max(0,ans);
    }
}