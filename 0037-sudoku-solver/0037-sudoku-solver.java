class Solution {
    
    public void solveSudoku(char[][] board) {
        solveSudokuHelper(board); 
    }

    static boolean solveSudokuHelper(char[][] board){
        int[] emptyCell = new int[2];
        //base case
        // there is no empty space left
        if(!findEmptyCell(board, emptyCell)){
            return true;
        }

        // we found an empty cell
        int rowIndex = emptyCell[0];
        int colIndex = emptyCell[1];

        // one case i will solve
        // try to place each value in first empt cell
        for(int value =1; value<=9; value++){
            char charValue = (char)(value+'0');
            if(isSafeToPlace(board, charValue, rowIndex, colIndex)){
                // place it
                board[rowIndex][colIndex] = charValue;

                // leave other on recursion
                if(solveSudokuHelper(board)){
                    // recursion have solved other cases
                    return true;
                }
                // / but if recursion not able to solve it 
                // backtracking step or undo step
                board[rowIndex][colIndex] = '.';

            }

        }
        // not able to solve the problem
        return false;
    }

    static boolean isSafeToPlace(char[][] board, char charValue, int rowIndex, int colIndex){
        
        // check for the same row
        for(int i=0; i<9; i++){
            if(board[rowIndex][i]==charValue){
                return false;
            }
        }
        
        // check for the same col
        for(int i=0; i<9; i++){
            if(board[i][colIndex]==charValue){
                return false;
            }
        }
        
        // check for current 3*3 sub matrix
        int rowStart = rowIndex - rowIndex%3;
        int colStart = colIndex - colIndex%3;
        for(int i=rowStart; i<rowStart+3; i++){
            for(int j=colStart; j<colStart+3; j++){
                if(board[i][j]==charValue){
                    return false;
                }
            }
        }
        return true; 
    }
    public static boolean findEmptyCell(char[][] board, int[] emptyCell){
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                if(board[i][j]=='.'){
                    emptyCell[0] = i;
                    emptyCell[1] = j;
                    return true;
                }
            }
        }
        return false;
    }
}