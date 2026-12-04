class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();

        boolean[] visited = new boolean[n];
        bfs(0,visited, rooms);

        for(int i=0; i<n; i++){
            if(!visited[i]) return false;
        }
        return true;
    }
    void bfs(int i, boolean[] visited, List<List<Integer>> rooms){

        Queue<Integer> q = new LinkedList<>();
        q.add(i);
        visited[i] = true;
        
        while(q.size()>0){

            int front = q.remove();
        
            for( int key : rooms.get(front)){

                 if(!visited[key]){
                    q.add(key);
                    visited[key] = true;
                 }
            }
        }
    }
}