
class Solution {
    public int orangesRotting(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        Queue<int[]> q = new LinkedList<>();

        int fresh = 0;
        int minutes = 0;

        // Step 1: Find all rotten and fresh oranges
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (grid[i][j] == 2) {
                    q.offer(new int[]{i, j});
                }
                else if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }

        // Four directions: up, down, left, right
        int[] delRow = {-1, 1, 0, 0};
        int[] delCol = {0, 0, -1, 1};

        // Step 2: Multi-source BFS
        while (!q.isEmpty() && fresh > 0) {

            int size = q.size();

            // Process all oranges at the current level
            for (int i = 0; i < size; i++) {

                int[] cell = q.poll();

                int row = cell[0];
                int col = cell[1];

                // Check all four directions
                for (int d = 0; d < 4; d++) {

                    int newRow = row + delRow[d];
                    int newCol = col + delCol[d];

                    // Check boundaries and fresh orange
                    if (newRow >= 0 && newRow < n &&
                        newCol >= 0 && newCol < m &&
                        grid[newRow][newCol] == 1) {

                        // Make fresh orange rotten
                        grid[newRow][newCol] = 2;

                        fresh--;

                        q.offer(new int[]{newRow, newCol});
                    }
                }
            }

            // One minute completed
            minutes++;
        }

        // Step 3: Check remaining fresh oranges
        return fresh == 0 ? minutes : -1;
    }
}
