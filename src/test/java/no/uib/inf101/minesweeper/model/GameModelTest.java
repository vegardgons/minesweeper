package no.uib.inf101.minesweeper.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import no.uib.inf101.grid.Cell;
import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;

public class GameModelTest {

  private GameModel model;
  private GameBoard board;
  private CellPosition nonBombCell = new CellPosition(0, 0);
  private CellPosition bombCell = new CellPosition(0, 1);

  @BeforeEach
  public void setUp() {
    board = new GameBoard(10, 10, 10);
    model = new GameModel(board);
  }

  @Test
  public void testRevealNonBombCell() {
    setBombAt(0, 0, false);
    model.openCell(nonBombCell);
    assertTrue(board.get(nonBombCell).isRevealed());
    assertEquals(GameState.ACTIVE_GAME, model.getGameState());
  }

  @Test
  public void testRevealBombCell() {
    setBombAt(0, 1, true);

    model.openCell(bombCell);
    assertTrue(board.get(bombCell).isRevealed());
    assertEquals(GameState.GAME_OVER, model.getGameState());
  }

  @Test
  public void testToggleFlag() {
    // Test flagging a cell
    model.toggleFlag(bombCell);
    assertTrue(board.get(bombCell).isFlagged());

    // Test unflagging a cell
    model.toggleFlag(bombCell);
    assertFalse(board.get(bombCell).isFlagged());
  }

  private void setBombAt(int row, int col, boolean isBomb) {
    board.get(new CellPosition(row, col)).setBomb(isBomb);
  }

}
