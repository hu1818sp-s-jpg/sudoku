package solver;

public class MySudokuSolver implements SudokuSolver{
    private int[][] grid;

    public MySudokuSolver() {
        grid = new int[9][9];


    }
    public boolean solve() {
        return solve(0, 0); 
    }

    private boolean solve(int row, int col){
       //basfall
        if (row == 9) {
            return true;
        }
        int nextRow;
        int nextCol;
        if (col == 8) {
            nextRow = row + 1;
            nextCol = 0;
        } else {
            nextRow = row;
            nextCol  = col + 1;
        }

        //fall 1, rutan redan ifylld
        if (grid[row][col] != 0) {
            if (isValid(row, col)) return solve(nextRow, nextCol); 
            else {
                return false;
            }
        }
       


        //fall2
        for (int val = 1; val <= 9; val++) {
            grid[row][col] = val;
            if(isValid(row, col) && solve(nextRow, nextCol)) return true;

        }
        grid[row][col] = 0;
        return false;


        

        
    }


    private void checkBounds(int row, int col) {
          if (row < 0 || row > 8 || col < 0 || col > 8) {
            throw new IndexOutOfBoundsException("Row/col måste vara mellan 0 och 8.");

          }
    } 
    public void set(int row, int col, int digit) {
       checkBounds(row, col);
        if (digit < 0 || digit > 9) {
            throw new IllegalArgumentException("välj siffra mellan 0-9 ");


        }
        grid[row][col] = digit;

    } 
    public int get(int row, int col) {
        checkBounds(row, col);
        return grid[row][col];
    }
    public void clear(int row, int col) {
        checkBounds(row, col);
        grid[row][col] = 0;

    }
    public void clearAll() {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                grid[r][c] = 0;
            }
        }
    }

    public boolean isValid(int row, int col) {
        checkBounds(row, col);
        int val = grid[row][col];
        if (val == 0) return true;

        for (int r = 0; r < 9; r++) {
            if (r != row && grid[r][col] == val) return false;
        }

        for (int c = 0 ; c < 9; c++) {
            if (c != col && grid[row][c] == val) return false;
        }

        int startRow  = (row / 3) * 3;
        int startCol = (col / 3)  * 3;
        for (int r = startRow; r < startRow + 3; r++) {
            for (int c = startCol; c < startCol + 3; c++) {
                if ((r != row || c != col) && grid[r][c] == val) return false;
            }
        }
        return true;


    }

    public boolean isAllValid() {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (!isValid(r, c)) return false;
            }
        }
        return true;
    }

    public void setGrid(int[][] m) {
        if (m == null || m.length != 9) {
            throw new IllegalArgumentException("måste vara 9x9");

        }
        for (int r = 0; r < 9; r++){
            if (m[r].length != 9) throw new IllegalArgumentException("måste vara 9x9");
            for (int c = 0; c < 9; c++) {
                set(r, c, m[r][c]);

            }
        }
        
    }

    public int[][] getGrid() {
        int[][] copy = new int[9][9];
        for (int r = 0; r < 9; r++) {
            copy[r] = grid[r].clone();
        }
        return
         copy;
    }




    
}
