class Solution {
    List<List<String>>res=new ArrayList<>();
    boolean check(char[][] arr,int r,int c,int n){
        //check for same col above 
        for(int i=r-1;i>=0;i--){
            if(arr[i][c]=='Q')return false;
        }
        //right daigonal
        for(int i=r-1,j=c+1;i>=0 && j<n;i--,j++){
            if(arr[i][j]=='Q')return false;
        }

        //left daigonal
        for(int i=r-1,j=c-1;i>=0 && j>=0;i--,j--){
            if(arr[i][j]=='Q')return false;
        }
        return true;
    }

    void sol(char[][] board,int r,int n){
        if(r==n){
            List<String> solution = new ArrayList<>();
            for (char[] row : board) {
                solution.add(new String(row));      
            }
            res.add(solution);
            return;
        }

        for(int i=0;i<n;i++){
            if(!check(board,r,i,n))continue;

            board[r][i]='Q';

            sol(board,r+1,n);
            board[r][i]='.';
        }
    }


    public List<List<String>> solveNQueens(int n) {
        char[][] board=new char[n][n];
        for(char[] arr:board){
            Arrays.fill(arr,'.');
        }
        sol(board,0,n);
        return res;
    }
}