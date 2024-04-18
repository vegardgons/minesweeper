package no.uib.inf101.minesweeper.model;

import no.uib.inf101.grid.CellPosition;

/**
 * The GameObserver interface represents an observer that receives updates from
 * the game.
 * It provides methods to update the state of a cell, draw the game won state,
 * and draw the game over state.
 */
public interface GameObserver {

  /**
   * Updates the state of a cell at the given position.
   * 
   * @param position      The position of the cell.
   * @param state         The new state of the cell.
   * @param adjacentBombs The number of adjacent bombs to the cell.
   */
  void updateCell(CellPosition position, CellState state, int adjacentBombs);

  /**
   * Draws the game won state.
   */
  void drawGameWon();

  /**
   * Draws the game over state.
   */
  void drawGameOver();
}
