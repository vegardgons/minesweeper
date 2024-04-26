package no.uib.inf101.minesweeper.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import no.uib.inf101.grid.Cell;
import no.uib.inf101.grid.CellPosition;

class GameModelTest {

  private GameModel model;
  private GameBoard board;

  private Random random;
  private CellPosition emptyCell = new CellPosition(0, 1);
  private CellPosition bombCell = new CellPosition(0, 0);

  @BeforeEach
  public void setUp() {
    board = new GameBoard(3, 3, 0);
    model = new GameModel(board);
    setBombAt(bombCell);

  }

  private void setBombAt(CellPosition pos) {
    board.get(pos).setBomb(true);
  }

  @Test
  protected void testClockTick() {
    model.clockTick();
    assertEquals(1, model.getTimer());
  }

  @Test
  public void testRevealEmptyCell() {
    model.revealCell(emptyCell);
    assertTrue(board.get(emptyCell).isRevealed());
    assertEquals(GameState.ACTIVE_GAME, model.getGameState());
  }

  @Test
  public void testRevealBombCell() {
    model.revealCell(bombCell);
    assertTrue(board.get(bombCell).isRevealed());
    assertEquals(GameState.GAME_LOST, model.getGameState());
  }

  @Test
  public void testToggleFlag() {
    // Flagging the cell
    model.toggleFlag(bombCell);
    assertTrue(board.get(bombCell).isFlagged()); // Try to reveal the cell, should not be possible

    model.revealCell(bombCell);
    assertFalse(board.get(bombCell).isRevealed());

    model.toggleFlag(bombCell); // Unflagging the cell
    assertFalse(board.get(bombCell).isFlagged());

    model.revealCell(bombCell); // Try to reveal the cell, should be possible
    assertTrue(board.get(bombCell).isRevealed());
    assertEquals(GameState.GAME_LOST, model.getGameState());
  }

  private CellPosition randomPosition() {
    random = new Random();
    int row = random.nextInt(board.rows());
    int col = random.nextInt(board.cols());
    return new CellPosition(row, col);
  }

  @Test
  public void testNoMinesPreFirstClick() {
    GameBoard board = new GameBoard(9, 9, 10);
    boolean hasBomb = false;

    for (int row = 0; row < board.rows(); row++) { // Check that there are no bombs on the board before first click
      for (int col = 0; col < board.cols(); col++) {

        if (board.get(new CellPosition(row, col)).hasBomb()) { // If a cell has a bomb, set hasBomb to true
          hasBomb = true;
        }
      }
    }
    assertEquals(false, hasBomb);

    board.firstClick(randomPosition()); // Perform first click, which should place bombs on the board
    for (int row = 0; row < board.rows(); row++) {
      for (int col = 0; col < board.cols(); col++) {
        if (board.get(new CellPosition(row, col)).hasBomb()) {
          hasBomb = true;
        }
      }
    }
    assertEquals(true, hasBomb);
  }

  @Test
  public void testFirstClickIsSafe() {
    GameBoard board = new GameBoard(9, 9, 10);

    CellPosition firstClickPos = randomPosition(); // Perform first click on random cell
    board.firstClick(firstClickPos);

    assertFalse(board.get(firstClickPos).hasBomb());

    for (CellPosition neighbour : board.getNeighbours(firstClickPos)) {
      if (neighbour != null) { // Check that the neighbour is within the board
        assertFalse(board.get(neighbour).hasBomb());
      }

    }
  }

  @Test
  public void testCorrectNumberOfMinesPlaced() {
    GameBoard board = new GameBoard(9, 9, 10);
    // Perform first click on random cell
    board.firstClick(randomPosition());
    int mineCount = 0;
    // Count number of mines on the board
    for (int row = 0; row < board.rows(); row++) {
      for (int col = 0; col < board.cols(); col++) {
        if (board.get(new CellPosition(row, col)).hasBomb()) {
          mineCount++;
        }
      }
    }
    assertEquals(10, mineCount);
  }

  @Test
  public void testMultipleClicks() {
    GameBoard board = new GameBoard(9, 9, 10);
    GameModel model = new GameModel(board);
    CellPosition firstClickPos = randomPosition();
    board.firstClick(firstClickPos);

    // Create a 2d array to store the initial bomb locations
    boolean[][] initialBombs = new boolean[9][9];
    for (int row = 0; row < board.rows(); row++) {
      for (int col = 0; col < board.cols(); col++) {
        // Store bomb locations
        initialBombs[row][col] = board.get(new CellPosition(row, col)).hasBomb();
      }
    }

    // Reveal other cells
    model.revealCell(new CellPosition(2, 2));
    model.revealCell(new CellPosition(3, 3));
    model.revealCell(new CellPosition(4, 4));
    model.revealCell(new CellPosition(5, 5));
    // Verify mines have not moved and no new mines have been added
    for (int row = 0; row < board.rows(); row++) {
      for (int col = 0; col < board.cols(); col++) {
        Cell cell = board.get(new CellPosition(row, col));
        assertEquals(initialBombs[row][col], cell.hasBomb());
      }
    }
  }

  @Test
  public void testAutoRevealCellNeighbours() {
    GameBoard board = new GameBoard(4, 4, 0);
    GameModel model = new GameModel(board);
    model.revealCell(new CellPosition(1, 1));
    for (CellPosition neighbor : board.getNeighbours(new CellPosition(1, 1))) {
      assertTrue(board.get(neighbor).isRevealed());
    }
  }

  @Test
  public void testAutoRevealBombTopLeft() {
    model.revealCell(new CellPosition(2, 2)); // Reveal the cell in the bottom right corner
    assertTrue(board.get(new CellPosition(0, 0)).hasBomb()); // Bomb is in the top left corner
    for (int row = 0; row < board.rows(); row++) {
      for (int col = 0; col < board.cols(); col++) {
        // If the cell is not a bomb, it should be revealed
        if (!board.get(new CellPosition(row, col)).hasBomb()) {
          assertTrue(board.get(new CellPosition(row, col)).isRevealed());
        }
      }
    }
  }

}
