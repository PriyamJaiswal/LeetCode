class Solution {
    public int numEnclaves(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        Queue<Pair> q = new LinkedList<>();

        for(int i=0; i<n; i++){  //all boundary
            for(int j=0; j<m; j++){

               if ((i == 0 || j == 0 || i == n-1 || j == m-1) && grid[i][j] == 1) {
                    grid[i][j] = -1;
                    q.add(new Pair(i,j));
                }
            }
        }

        while(q.size()>0){

        Pair front = q.remove();
        int row = front.row, col = front.col;

        if(col-1 >= 0 && grid[row][col-1] == 1){ //left
            grid[row][col-1] = -1;
            q.add(new Pair(row,col-1)); 
        }
        if(col+1 < m && grid[row][col+1] == 1){  //right
            grid[row][col+1] = -1;
            q.add(new Pair(row,col+1));
        }
        if(row-1 >= 0 && grid[row-1][col] == 1){  //up
            grid[row-1][col] = -1;
            q.add(new Pair(row-1,col));
        }
        if(row+1 < n && grid[row+1][col] == 1){   //down
            grid[row+1][col] = -1;
            q.add(new Pair(row+1,col));
        }
    }

    int count = 0;
    for(int i=0; i<n; i++){
        for(int j=0; j<m; j++){
            if(grid[i][j] == 1)  count++;
        }
    }

    return count;
    }

     public class Pair{
            int row, col;

            Pair(int row , int col){
                this.row = row;
                this.col = col;
            }
        }
}