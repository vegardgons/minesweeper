package no.uib.inf101.minesweeper.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import no.uib.inf101.grid.CellPosition;

public class GameModelTest {

  private GameModel model;
  private GameBoard board;
  private CellPosition emptyCell = new CellPosition(0, 1);
  private CellPosition bombCell = new CellPosition(0, 0);

  @BeforeEach
  public void setUp() {
    board = new GameBoard(10, 10, 10);
    model = new GameModel(board);
    System.out.println(model.getGameState());
    

  }

  @Test
  public void testRevealNonBombCell() {
    setBombAt(0, 0, false);
    model.openCell(emptyCell);
    assertTrue(board.get(emptyCell).isRevealed());
    assertEquals(GameState.GAME_WON, model.getGameState());
  }

  @Test
  public void testRevealBombCell() {
    setBombAt(0, 0, true);
    model.openCell(bombCell);
    assertTrue(board.get(bombCell).isRevealed());
    assertEquals(GameState.GAME_LOST, model.getGameState());
  }

  @Test
  public void testToggleFlag() {
    // Test flagging a cell
    System.out.println(model.getGameState());
    System.out.println("dasdw");
    assertFalse(board.get(bombCell).isFlagged());
    model.toggleFlag(bombCell);
    System.out.println(model.getGameState());
    assertTrue(board.get(bombCell).isFlagged());

    // Test unflagging a cell
    // model.toggleFlag(bombCell);
    // assertFalse(board.get(bombCell).isFlagged());
  }

  private void setBombAt(int row, int col, boolean isBomb) {
    board.get(new CellPosition(row, col)).setBomb(isBomb);
  }

}
