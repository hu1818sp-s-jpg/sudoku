error id: file://<WORKSPACE>/src/test/TestSolver.java
file://<WORKSPACE>/src/test/TestSolver.java
### com.thoughtworks.qdox.parser.ParseException: syntax error @[1,1]

error in qdox parser
file content:
```java
offset: 1
uri: file://<WORKSPACE>/src/test/TestSolver.java
text:
```scala
p@@ackage test

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import solver.MySudokuSolver;
import src.solver.SudokuSolver;

public class TestSolver {
	private SudokuSolver solver;
	
	/**
	 * Runs before each test and creates a new instance of the solver class.
	 * */
	@BeforeEach public void setUp() {
		// Make sure you use the correct class of your solver.
		this.solver = new MySudokuSolver();
	}
	
	/**
	 * Runs after each test and destorys the instance of the solver class.
	 */
	@AfterEach public void tearDown() {
		this.solver = null;
	}
	
	/**
	 * Tests that the setGrid method doesn't throw 
	 * an exception when everything is correct.
	 * */
	@Test public void testSetGridNotThrows() {
		int[][] board = new int[][] {
			{ 0, 0, 8, 0, 0, 9, 0, 6, 2 },
			{ 0, 0, 0, 0, 0, 0, 0, 0, 5 },
			{ 1, 0, 2, 5, 0, 0, 0, 0, 0 },
			{ 0, 0, 0, 2, 1, 0, 0, 9, 0 },
			{ 0, 5, 0, 0, 0, 0, 6, 0, 0 },
			{ 6, 0, 0, 0, 0, 0, 0, 2, 8 },
			{ 4, 1, 0, 6, 0, 8, 0, 0, 0 },
			{ 8, 6, 0, 0, 3, 0, 1, 0, 0 },
			{ 0, 0, 0, 0, 0, 0, 4, 0, 0 }
		};
			
		assertDoesNotThrow(
			() -> solver.setGrid(board),
			"Solver::setGrid shouldn't throw an exception if everything is in range [1..9]."
		);
	}
	
	/**
	 * Tests that the setGrid method does throw 
	 * an exception when something is wrong.
	 * */
	@Test public void testSetGridThrows() {
		int[][] board = new int[][] {
			{ 0, 0, 8, 0, 0, 9, 0, 6, 10 },
			{ 0, 0, 0, 0, 0, 0, 0, 4, 5 },
			{ 1, 0, 2, 5, 0, 0, 0, 0, 0 },
			{ 0, 0, 0, 2, 1, 0, 124, 9, 0 },
			{ 0, 5, 0, 0, 0, 0, 6, -3, 0 },
			{ 6, 0, 0, 0, 0, 0, 0, 2, 8 },
			{ 4, 1, 0, 6, 0, 8, 0, 0, 0 },
			{ 8, 6, 0, 0, 3, 0, 1, 0, 0 },
			{ 0, 0, 0, 0, 0, 0, 4, 0, 0 }
		};
			
		assertThrows(
			IllegalArgumentException.class, () -> solver.setGrid(board),
			"Solver::setGrid should thrown an exception if any number is out of bounds."
		);
			
		
		assertThrows(
			IllegalArgumentException.class, () -> solver.setGrid(new int[8][9]),
			"Solver::setGrid should thrown an exception if wrong dimension."
		);
			
		assertThrows(
			IllegalArgumentException.class, () -> solver.setGrid(new int[9][10]),
			"Solver::setGrid should thrown an exception if wrong dimension."
		);
	}
	
	/**
	 * Tests that solve doesn't modify the matrix that is
	 * provided to setGrid.
	 * */
	@Test public void testNoExternalModificationSet() {
		int[][] board = new int[][] {
			{ 0, 0, 8, 0, 0, 9, 0, 6, 2 },
			{ 0, 0, 0, 0, 0, 0, 0, 0, 5 },
			{ 1, 0, 2, 5, 0, 0, 0, 0, 0 },
			{ 0, 0, 0, 2, 1, 0, 0, 9, 0 },
			{ 0, 5, 0, 0, 0, 0, 6, 0, 0 },
			{ 6, 0, 0, 0, 0, 0, 0, 2, 8 },
			{ 4, 1, 0, 6, 0, 8, 0, 0, 0 },
			{ 8, 6, 0, 0, 3, 0, 1, 0, 0 },
			{ 0, 0, 0, 0, 0, 0, 4, 0, 0 }
		};
		
		int[][] board2 = new int[][] {
			{ 0, 0, 8, 0, 0, 9, 0, 6, 2 },
			{ 0, 0, 0, 0, 0, 0, 0, 0, 5 },
			{ 1, 0, 2, 5, 0, 0, 0, 0, 0 },
			{ 0, 0, 0, 2, 1, 0, 0, 9, 0 },
			{ 0, 5, 0, 0, 0, 0, 6, 0, 0 },
			{ 6, 0, 0, 0, 0, 0, 0, 2, 8 },
			{ 4, 1, 0, 6, 0, 8, 0, 0, 0 },
			{ 8, 6, 0, 0, 3, 0, 1, 0, 0 },
			{ 0, 0, 0, 0, 0, 0, 4, 0, 0 }
		};
		
		solver.setGrid(board);
		solver.solve();
		assertTrue(
			Arrays.deepEquals(board, board2),
			"Solver::setGrid should copy the elements of the board and not the references to the arrays. " +
			"After Solver:solve the provided board should stay the same."
		);
	}
	
	/**
	 * Test that setGrid and getGrid does a deep copy.
	 * */
	@Test public void testSetAndGetGrid() {
		int[][] board = new int[][] {
			{ 0, 0, 8, 0, 0, 9, 0, 6, 2 },
			{ 0, 0, 0, 0, 0, 0, 0, 0, 5 },
			{ 1, 0, 2, 5, 0, 0, 0, 0, 0 },
			{ 0, 0, 0, 2, 1, 0, 0, 9, 0 },
			{ 0, 5, 0, 0, 0, 0, 6, 0, 0 },
			{ 6, 0, 0, 0, 0, 0, 0, 2, 8 },
			{ 4, 1, 0, 6, 0, 8, 0, 0, 0 },
			{ 8, 6, 0, 0, 3, 0, 1, 0, 0 },
			{ 0, 0, 0, 0, 0, 0, 4, 0, 0 }
		};
		
		solver.setGrid(board);
		int[][] board2 = solver.getGrid();
		
		assertNotSame(board, board2, "Solver::getGrid and Solver::setGrid should do a deep copy of the matrix.");
		for (int i = 0; i < board.length; i++) {
			assertNotSame(
				board[i], board2[i],
				"Solver:getGrid and Solver:setGrid shoud do a deep copy of the matrix, meaning the internal arrays should also be copied."
			);
		}
	}
	
	/**
	 * Makes sure that consecutive calls to getGrid yields different copies of the board.
	 * */
	@Test public void getGridConsecutiveCalls() {
		int[][] board = new int[][] {
			{ 0, 0, 8, 0, 0, 9, 0, 6, 2 },
			{ 0, 0, 0, 0, 0, 0, 0, 0, 5 },
			{ 1, 0, 2, 5, 0, 0, 0, 0, 0 },
			{ 0, 0, 0, 2, 1, 0, 0, 9, 0 },
			{ 0, 5, 0, 0, 0, 0, 6, 0, 0 },
			{ 6, 0, 0, 0, 0, 0, 0, 2, 8 },
			{ 4, 1, 0, 6, 0, 8, 0, 0, 0 },
			{ 8, 6, 0, 0, 3, 0, 1, 0, 0 },
			{ 0, 0, 0, 0, 0, 0, 4, 0, 0 }
		};
		
		solver.setGrid(board);
		int[][] board2 = solver.getGrid();
		assertNotSame(board, board2, "Solver::getGrid and Solver::setGrid should do a deep copy of the matrix.");
		for (int i = 0; i < board.length; i++) {
			assertNotSame(
				board[i], board2[i],
				"Solver:getGrid and Solver:setGrid shoud do a deep copy of the matrix, meaning the internal arrays should also be copied."
			);
		}
		
		int[][] board3 = solver.getGrid();
		assertNotSame(board2, board3, "Solver::getGrid consecutive calls to getGrid should be copies and not the same copy.");
		for (int i = 0; i < board.length; i++) {
			assertNotSame(
				board2[i], board3[i],
				"Solver:getGrid consecutive calls should be deepcopies of the matrix."
			);
		}
	}
	
	/**
	 * Tests that the copies of the arrays from getGrid and setGrid 
	 * are correct.
	 * */
	@Test public void testCorrectCopies() {
		int[][] board = new int[][] {
			{ 0, 0, 8, 0, 0, 9, 0, 6, 2 },
			{ 0, 0, 0, 0, 0, 0, 0, 0, 5 },
			{ 1, 0, 2, 5, 0, 0, 0, 0, 0 },
			{ 0, 0, 0, 2, 1, 0, 0, 9, 0 },
			{ 0, 5, 0, 0, 0, 0, 6, 0, 0 },
			{ 6, 0, 0, 0, 0, 0, 0, 2, 8 },
			{ 4, 1, 0, 6, 0, 8, 0, 0, 0 },
			{ 8, 6, 0, 0, 3, 0, 1, 0, 0 },
			{ 0, 0, 0, 0, 0, 0, 4, 0, 0 }
		};
		
		solver.setGrid(board);
		assertTrue(Arrays.deepEquals(
			board, solver.getGrid()), "Solver::getGrid and Solver::setGrid should copy the elements."
		);
	}
}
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

QDox parse error in file://<WORKSPACE>/src/test/TestSolver.java