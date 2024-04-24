package no.uib.inf101.minesweeper.controller;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.minesweeper.model.GameBoard;
import no.uib.inf101.minesweeper.model.GameModel;

public class ControllerTest {

  private GameBoard board;
  private GameModel model;

  @BeforeEach
  public void setup() {
    board = new GameBoard(10, 10, 10);
    model = new GameModel(board);
  }

  private void simulateLeftClick(CellPosition pos) {
    model.openCell(pos);
  }

  @Test
  public void leftClickOpensCellTest() {
    CellPosition pos = new CellPosition(0, 0);
    model.openCell(pos); // Simulates left click
    assertTrue(board.get(pos).isRevealed());
  }

  @Test
  public void rightClickFlagsCellTest() {
    CellPosition pos = new CellPosition(0, 0);
    model.toggleFlag(pos);
    assertTrue(board.get(pos).isFlagged());
  }

  @Test
  public void clockTickTest() {
    
  }

}
