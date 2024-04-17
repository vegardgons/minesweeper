package no.uib.inf101.minesweeper.controller;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.minesweeper.model.GameState;

public interface ControllableGameModel {

  /**
   * Starts a new game.
   */
  void newGame();

  /*
   * Flags a cell at the given position.
   * 
   * @param pos the position of the cell to toggle flag on
   */
  void toggleFlag(CellPosition pos);

  /**
   * Opens a cell at the given position.
   * 
   * @param pos the position of the cell to reveal
   */
  void openCell(CellPosition pos);

  /**
   * Shows all bombs on the board.
   * 
   * @param position the position of the cell that was clicked
   */
  void showAllBombs(CellPosition position);

  /**
   * Gets the game state.
   * 
   * @return the game state, either Active or Game Over
   */
  GameState getGameState();

}
