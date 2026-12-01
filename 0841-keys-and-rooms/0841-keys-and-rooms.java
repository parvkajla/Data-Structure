class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n= rooms.size();
        Queue<Integer> q= new LinkedList<>();
        boolean[] visited= new boolean[n];

        q.add(0);
        visited[0]=true;

        while(!q.isEmpty()){
            int curr= q.poll();
            visited[curr]=true;
            for(int neighbor: rooms.get(curr)){
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    q.offer(neighbor);
                }
            }
        }
        for(int i=0; i<n; i++){
            if(!visited[i]) return false;
        }
        return true;
    }
}