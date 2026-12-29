class Solution {
    public boolean dfs(char[][] board,String word, int r, int c, int index){
        //base condition
        if(index == word.length()){
            return true;
        }
        //check boundary and curr char with word char
        if(r< 0 || c < 0 || r >= board.length || c>= board[0].length || board[r][c] != word.charAt(index)){
            return false;
        }
        //temp store curr r, c val and assign it '#' as checked
        char temp = board[r][c];
        board[r][c] = '#';

        //4 direction
        boolean found = dfs(board,word, r, c+1, index+1) ||
        dfs(board, word, r+1, c, index+1) ||
        dfs(board, word, r, c-1, index+1) ||
        dfs(board, word, r-1, c, index+1);

        //backtrack coz same r,c have to check for other neighbor
        board[r][c] = temp;
        return found;
    }
    public boolean exist(char[][] board, String word) {
        int row = board.length;
        int col = board[0].length;
       for(int i=0; i<row; i++){
        for(int j=0; j<col; j++){
            if(dfs(board, word, i, j, 0)){
                return true;
            }
        }
       }
       return false;
    }
}