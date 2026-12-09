class Solution {
    public List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];
        List<List<String>> ans  = new ArrayList<>();

        for(int i=0; i<n; i++){
            Arrays.fill(board[i], '.');
        }

        int colIndex = 0;
        solve(board, n, colIndex, ans);
        return ans;
    }

    public static void solve(char[][] board, int n, int colIndex,  List<List<String>> ans) {
        // base case
        // if we have placed queen successfully in all the clumn 
        // an we have reached out of bound
        if(colIndex>=n){
            List<String> temp = new ArrayList<>();
            // convert char board into string
            for(int i=0; i<n; i++){
                temp.add(new String(board[i]));
            }
            ans.add(temp);
            return;
        }

        // one case i will solve 
        // place queen in each row and then check valid case
        for(int i=0; i<n; i++){
            if(isSafeToPlace(i, colIndex, n, board)){
                board[i][colIndex] = 'Q';
                // and leave other cases for recursion
                solve(board, n, colIndex+1, ans);

                // backtracking or undo step
                // remove queen that we have placed
                board[i][colIndex] = '.';
            }
        }
    }

    public static boolean isSafeToPlace(int rowIndex, int colIndex, int n, char[][] board){
        //check left horizontal
        int row = rowIndex, col = colIndex;
        while(col>=0){
            if(board[row][col]=='Q'){
                return false;
            }
            col--;
        }

        //check left uper diagonal
        row = rowIndex; col = colIndex;
        while(col>=0 && row>=0){
            if(board[row][col]=='Q'){
                return false;
            }
            col--;
            row--;
        }

        // left lower diagonal
        row = rowIndex; col = colIndex;
        while(col>=0 && row<n){
            if(board[row][col]=='Q'){
                return false;
            }
            col--;
            row++;
        }
        return true;
    }
}