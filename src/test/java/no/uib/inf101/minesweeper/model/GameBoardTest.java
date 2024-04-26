package no.uib.inf101.minesweeper.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Collection;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import no.uib.inf101.grid.Cell;
import no.uib.inf101.grid.CellPosition;

class GameBoardTest {

  private GameBoard board;

  @BeforeEach
  public void setUp() {
    board = new GameBoard(9, 9, 10);
  }

  @Test
  public void testGameBoard() {
    assertEquals(9, board.rows());
    assertEquals(9, board.cols());
  }

  @Test
  public void testBoardInitialization() {
    // Check that all cells are initialized correctly
    for (int row = 0; row < board.rows(); row++) {
      for (int col = 0; col < board.cols(); col++) {
        Cell cell = board.get(new CellPosition(row, col));
        // Check that the cells are not bombs
        assertFalse(cell.hasBomb());
      }
    }
  }

  @Test
  public void prettyStringTest() {
    GameBoard board = new GameBoard(2, 2, 1);
    board.set(new CellPosition(0, 0), new Cell(false));
    board.set(new CellPosition(0, 1), new Cell(false));
    board.set(new CellPosition(1, 0), new Cell(false));
    board.set(new CellPosition(1, 1), new Cell(true));
    String expected = String.join("\n", new String[] { "--", "-*" });
    assertEquals(expected, board.prettyString());
  }


  private void getNeighbourAssert(CellPosition cell, int expectedNeighbours) {
    Collection<CellPosition> neighbours = board.getNeighbours(cell);
    assertEquals(expectedNeighbours, neighbours.size());
  }

  @Test
  public void testGetNeighboursMiddleCell() {
    CellPosition middleCell = new CellPosition(4, 4);
    // Get neighbours of the middle cell
    getNeighbourAssert(middleCell, 8);
  }

  @Test
  public void testGetNeighboursCornerCell() {
    CellPosition cornerCell = new CellPosition(0, 0);
    getNeighbourAssert(cornerCell, 3);
  }

  @Test
  public void testGetNeighboursEdgeCell() {
    CellPosition edgeCell = new CellPosition(0, 4);
    getNeighbourAssert(edgeCell, 5);
  }

  @Test
  public void testGetNeighboursNonExistingCell() {
    CellPosition nonExistingCell1 = new CellPosition(9, 9);
    Collection<CellPosition> neighbours1 = board.getNeighbours(nonExistingCell1);
    assertTrue(neighbours1.isEmpty());

    CellPosition nonExistingCell2 = new CellPosition(-1, -1);
    Collection<CellPosition> neighbours2 = board.getNeighbours(nonExistingCell2);
    assertTrue(neighbours2.isEmpty());
  }

  @Test
  public void testTotalMinesCount() {
    assertEquals(10, board.getTotalMines());
  }
}
