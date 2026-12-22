class Solution {

    public void bfs(char[][] board, int r, int c){
        int row = board.length;
        int col = board[0].length;
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{r, c});
        board[r][c] = '#';
        int[][] dir = {{-1,0}, {0,1}, {1,0}, {0,-1}};
        while(!q.isEmpty()){
            int curr[] = q.poll();
            int currrow = curr[0];
            int currcol = curr[1];
            for(int[] d : dir){
                int nr = currrow + d[0];
                int nc = currcol + d[1];
                if(nr > 0 && nr < row-1 && nc > 0 && nc < col-1 && board[nr][nc] == 'O'){
                    q.offer(new int[]{nr, nc});
                    board[nr][nc] = '#';
                }
            }
        }
    }
    public void solve(char[][] board) {
        if(board == null || board.length == 0){
            return;
        }
        int row = board.length;
        int col = board[0].length;
        //check for border connected 'O' and call bfs to mark them '#'
        //if border-connected 'O' hor/ver linked to middle 'O' then it also consider as border connected and have to be marked as '#'
        for(int r=0; r<row; r++){
            if(board[r][0] == 'O') bfs(board, r, 0);
            if(board[r][col-1] == 'O') bfs(board, r, col-1);
        }
        for(int c=0; c<col; c++){
            if(board[0][c] == 'O') bfs(board, 0, c);
            if(board[row-1][c] == 'O') bfs(board, row-1, c);
        }
        for(int r=0; r<row; r++){
            for(int c=0; c<col; c++){
                if(board[r][c] == 'O'){
                    board[r][c] = 'X';
                    //later all border-connected ele mark as 'O'
                }else if(board[r][c] == '#'){
                    board[r][c] = 'O';
                }
            }
        }
    }
}