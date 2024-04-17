package no.uib.inf101.minesweeper.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import no.uib.inf101.grid.Cell;
import no.uib.inf101.grid.CellPosition;

public class GameBoardTest {
  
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
}
