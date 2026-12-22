class Solution {


    public int bfs(int[][] grid, int r, int c){
        int count = 0;
        int row = grid.length; 
        int col = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{r, c});
        grid[r][c] = 0;
        int[][] dir = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        while(!q.isEmpty()){
            int[] curr = q.poll();
            int currrow = curr[0];
            int currcol = curr[1];
            for(int[] d: dir){
                int nr = currrow + d[0];
                int nc = currcol + d[1];
                if(nr >= 0 && nr < row && nc >= 0 && nc < col && grid[nr][nc] == 1){
                    count++;
                    q.offer(new int[]{nr, nc});
                    grid[nr][nc] = 0;
                }
            }
        }
        return count+1;
    }
    public int maxAreaOfIsland(int[][] grid) {
        if(grid == null || grid.length == 0) return 0;
        int row = grid.length;
        int col = grid[0].length;
        int ans = 0;
        for(int r=0; r<row; r++){
            for(int c=0; c<col; c++){
                if(grid[r][c] == 1){
                    ans = Math.max(ans, (bfs(grid, r, c)));
                }
            }
        }
        return ans;
    }
}