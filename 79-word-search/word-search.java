class Solution {
    boolean sol(char[][] board,String word,int r,int c,int k){
        if(k==word.length()){
            return true;
        }
        if(r<0||c<0||r>=board.length || c>=board[0].length){
            return false;
        }
        if(board[r][c]!=word.charAt(k))return false;


        char temp=board[r][c];
        board[r][c]='$';
        boolean found=
        //go in next col
        sol(board,word,r,c+1,k+1)||
        //go in next row
        sol(board,word,r+1,c,k+1)||
        //go prev col
        sol(board,word,r,c-1,k+1)||
        //go in prev row
        sol(board,word,r-1,c,k+1);

        board[r][c]=temp;
        return found;


    }
    public boolean exist(char[][] board, String word) {
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                if (sol(board, word, r, c, 0)) return true;
            }
        }
        return false;
    }
}