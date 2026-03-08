error id: file://<WORKSPACE>/src/solver/MySudokuSolver.java
file://<WORKSPACE>/src/solver/MySudokuSolver.java
### com.thoughtworks.qdox.parser.ParseException: syntax error @[154,1]

error in qdox parser
file content:
```java
offset: 3477
uri: file://<WORKSPACE>/src/solver/MySudokuSolver.java
text:
```scala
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

        //fall 1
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
            for (int c = 0; c < 9; c++) {
                copy[r][c] = grid[r][c];
                //copy[r] = grid[r].clone();
        }
        return
         copy;
    }




    
}
@@
```

```



#### Error stacktrace:

```
com.thoughtworks.qdox.parser.impl.Parser.yyerror(Parser.java:2025)
	com.thoughtworks.qdox.parser.impl.Parser.yyparse(Parser.java:2147)
	com.thoughtworks.qdox.parser.impl.Parser.parse(Parser.java:2006)
	com.thoughtworks.qdox.library.SourceLibrary.parse(SourceLibrary.java:232)
	com.thoughtworks.qdox.library.SourceLibrary.parse(SourceLibrary.java:190)
	com.thoughtworks.qdox.library.SourceLibrary.addSource(SourceLibrary.java:94)
	com.thoughtworks.qdox.library.SourceLibrary.addSource(SourceLibrary.java:89)
	com.thoughtworks.qdox.library.SortedClassLibraryBuilder.addSource(SortedClassLibraryBuilder.java:162)
	com.thoughtworks.qdox.JavaProjectBuilder.addSource(JavaProjectBuilder.java:174)
	scala.meta.internal.mtags.JavaMtags.indexRoot(JavaMtags.scala:49)
	scala.meta.internal.metals.SemanticdbDefinition$.foreachWithReturnMtags(SemanticdbDefinition.scala:99)
	scala.meta.internal.metals.Indexer.indexSourceFile(Indexer.scala:560)
	scala.meta.internal.metals.Indexer.$anonfun$reindexWorkspaceSources$3(Indexer.scala:691)
	scala.meta.internal.metals.Indexer.$anonfun$reindexWorkspaceSources$3$adapted(Indexer.scala:688)
	scala.collection.IterableOnceOps.foreach(IterableOnce.scala:630)
	scala.collection.IterableOnceOps.foreach$(IterableOnce.scala:628)
	scala.collection.AbstractIterator.foreach(Iterator.scala:1313)
	scala.meta.internal.metals.Indexer.reindexWorkspaceSources(Indexer.scala:688)
	scala.meta.internal.metals.MetalsLspService.$anonfun$onChange$2(MetalsLspService.scala:940)
	scala.runtime.java8.JFunction0$mcV$sp.apply(JFunction0$mcV$sp.scala:18)
	scala.concurrent.Future$.$anonfun$apply$1(Future.scala:691)
	scala.concurrent.impl.Promise$Transformation.run(Promise.scala:500)
	java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1144)
	java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:642)
	java.base/java.lang.Thread.run(Thread.java:1583)
```
#### Short summary: 

QDox parse error in file://<WORKSPACE>/src/solver/MySudokuSolver.java