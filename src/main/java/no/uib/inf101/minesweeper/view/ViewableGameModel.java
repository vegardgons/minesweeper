package no.uib.inf101.minesweeper.view;

import no.uib.inf101.grid.GridCell;
import no.uib.inf101.grid.GridDimension;
import no.uib.inf101.minesweeper.model.GameState;
import no.uib.inf101.minesweeper.model.GameBoard;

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
   * @return an Iterable<GridCell<Character>> which iterates over all the
   *         cells on the board.
   */
  Iterable<GridCell<Character>> getCellsOnBoard();

    /**
   * Gets the game state.
   * 
   * @return the game state, either Active or Game Over
   */
  GameState getGameState();

  GameBoard getBoard();
}