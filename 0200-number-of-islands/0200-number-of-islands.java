class Solution {
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int count = 0;

        boolean[][] visited = new boolean[n][m];
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
            
            if(grid[i][j] == '1' && !visited[i][j]) {
                count++;
                dfs( i, j, visited, grid);
                }
            }
         }
       
       return count;
    }

    void dfs(int i, int j, boolean[][] visited, char[][] grid){

        int n = grid.length;
        int m = grid[0].length;

       if(i < 0 || j < 0 || i >= n || j >= m || visited[i][j] || grid[i][j] != '1')    return;


        visited[i][j] = true;

        dfs( i-1, j, visited, grid);//top
        dfs( i, j+1, visited, grid);//right
        dfs( i, j-1, visited, grid);//left
        dfs( i+1, j, visited, grid);//down
    }
}