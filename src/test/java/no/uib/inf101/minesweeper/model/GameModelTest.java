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
  public void testClockTick() {
    model.clockTick();
    assertEquals(1, model.getTimer());
  }

  @Test
  public void testRevealEmptyCell() {
    model.openCell(emptyCell);
    assertTrue(board.get(emptyCell).isRevealed());
    assertEquals(GameState.ACTIVE_GAME, model.getGameState());
  }

  @Test
  public void testRevealBombCell() {
    model.openCell(bombCell);
    assertTrue(board.get(bombCell).isRevealed());
    assertEquals(GameState.GAME_LOST, model.getGameState());
  }

  @Test
  public void testToggleFlag() {
    // Flagging the cell
    model.toggleFlag(bombCell);
    assertTrue(board.get(bombCell).isFlagged());
    // Try to reveal the cell, should not be possible
    model.openCell(bombCell);
    assertFalse(board.get(bombCell).isRevealed());

    // Unflagging the cell
    model.toggleFlag(bombCell);
    assertFalse(board.get(bombCell).isFlagged());
    // Try to reveal the cell, should be possible
    model.openCell(bombCell);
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
    // Check that there are no bombs on the board before first click
    for (int row = 0; row < board.rows(); row++) {
      for (int col = 0; col < board.cols(); col++) {
        // If a cell has a bomb, set hasBomb to true
        if (board.get(new CellPosition(row, col)).hasBomb()) {
          hasBomb = true;
        }
      }
    }
    assertEquals(false, hasBomb);

    // Perform first click, which should place bombs on the board
    board.firstClick(randomPosition());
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
    // Perform first click on random cell
    CellPosition firstClickPos = randomPosition();
    board.firstClick(firstClickPos);
    // Check that the cell clicked on does not have a bomb
    assertEquals(false, board.get(firstClickPos).hasBomb());

    // Goes through all neighbours of the first clicked cell
    for (CellPosition neighbour : board.getNeighbours(firstClickPos)) {
      // Check that the neighbour is within the board
      if (neighbour != null) {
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

    // Open other cells
    model.openCell(new CellPosition(2, 2));
    model.openCell(new CellPosition(3, 3));
    model.openCell(new CellPosition(4, 4));
    model.openCell(new CellPosition(5, 5));

    // Verify mines have not moved and no new mines have been added
    for (int row = 0; row < board.rows(); row++) {
      for (int col = 0; col < board.cols(); col++) {
        Cell cell = board.get(new CellPosition(row, col));
        // Check that the bombs are still in the same position
        assertEquals(initialBombs[row][col], cell.hasBomb());
      }
    }
  }

  // @Test
  // public void testWinGame() {
  //   model.openCell(new CellPosition(2, 2));
  //   assertTrue(board.get(new CellPosition(2, 2)).isRevealed());
  //   assertTrue(board.get(new CellPosition(2, 1)).isRevealed());
  //   assertTrue(board.get(new CellPosition(2, 0)).isRevealed());
  //   assertTrue(board.get(new CellPosition(1, 2)).isRevealed());
  //   assertTrue(board.get(new CellPosition(1, 1)).isRevealed());
  //   assertTrue(board.get(new CellPosition(1, 0)).isRevealed());
  //   assertTrue(board.get(new CellPosition(0, 2)).isRevealed());
  //   assertTrue(board.get(new CellPosition(0, 1)).isRevealed());
  //   assertTrue(board.get(new CellPosition(0, 0)).hasBomb());
  //   assertEquals(GameState.GAME_WON, model.getGameState());

  // }

  @Test
  public void testNewGame() {
    GameBoard board = new GameBoard(9, 9, 10);
    GameModel model = new GameModel(board);

    // First game initialization
    model.openCell(new CellPosition(4, 4));
    int firstGameMines = board.getTotalMines();

    // Reset game
    board = new GameBoard(9, 9, 10); // Assuming you have a reset or reinitialize method
    model = new GameModel(board);

    // Second game initialization
    model.openCell(new CellPosition(4, 4));
    int secondGameMines = board.getTotalMines();

    // Assert that both games initialized the correct number of mines
    assertEquals(10, firstGameMines);
    assertEquals(10, secondGameMines);
  }

 

}
