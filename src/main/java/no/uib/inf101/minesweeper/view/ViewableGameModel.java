package no.uib.inf101.minesweeper.view;

import no.uib.inf101.grid.Cell;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.minesweeper.model.GameState;

/** Represents a minesweeper model that can be viewed. */
public interface ViewableGameModel {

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

}