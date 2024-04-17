package no.uib.inf101.minesweeper.view;

import no.uib.inf101.grid.Cell;
import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.grid.GridDimension;
import no.uib.inf101.minesweeper.model.GameState;

/** Represents a minesweeper model that can be viewed. */
public interface ViewableGameModel {

  /**
   * Retrieves the dimensions of the game board
   * 
   * @return a GridDimension -object representing the dimensions of the
   *         game board.
   */
  GridDimension getDimension();

  /**
   * Gets the cells on the board.
   * 
   * @return an Iterable<GridCell<Cell>> which iterates over all the
   *         cells on the board.
   */
  Iterable<GridCell<Cell>> getCellsOnBoard();

  /**
   * Gets the game state.
   * 
   * @return the game state, either Active or Game Over
   */
  GameState getGameState();

  /**
   * Reveals a cell at the given position.
   * 
   * @param pos
   *            the position of the cell to reveal
   */
  void revealCell(CellPosition pos);

  /**
   * Toggles a flag on a cell at the given position.
   * 
   * @param pos
   *            the position of the cell to toggle flag on
   */
  void toggleFlag(CellPosition pos);
}