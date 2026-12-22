class Solution {
    public boolean bfs(int[][] grid1, int[][] grid2, int r, int c){
        int row = grid2.length;
        int col = grid2[0].length;
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{r, c});
        grid2[r][c] = 0;
        boolean flag = (grid1[r][c] == 1);
        int dir[][] ={{-1, 0}, {0, 1}, {0, -1}, {1, 0}};
        while(!q.isEmpty()){
            int[] curr = q.poll();
            int currrow = curr[0];
            int currcol = curr[1];

            if(grid1[currrow][currcol] == 0){
                flag = false;
            }
            for(int[] d: dir){
                int nr = currrow + d[0];
                int nc = currcol + d[1];
                if(nr >= 0 && nr < row && nc >= 0 && nc < col && grid2[nr][nc] == 1){
                    q.offer(new int[]{nr, nc});
                    grid2[nr][nc] = 0;
                }
            }
        }
        return flag;
    }
    public int countSubIslands(int[][] grid1, int[][] grid2) {
        if((grid1 == null || grid1.length == 0) && (grid2 == null || grid2.length == 0)) return 0;
        int row = grid2.length;
        int col = grid2[0].length;
        int ans = 0;
        for(int r =0; r<row; r++){
            for(int c=0; c<col; c++){
                if(grid2[r][c] == 1){
                    if(bfs(grid1, grid2, r, c)){
                        ans++;
                    }
                }
            }
        }
        return ans;
    }
}