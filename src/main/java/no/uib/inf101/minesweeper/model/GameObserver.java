package no.uib.inf101.minesweeper.model;

import no.uib.inf101.grid.CellPosition;

@FunctionalInterface
public interface GameObserver {

  /**
   * Updates the state of a cell at the given position.
   * 
   * @param position      The position of the cell
   * @param state         The new state of the cell
   * @param adjacentBombs The number of adjacent bombs to the cell
   */
  void updateCell(CellPosition position, CellState state, int adjacentBombs);
}
