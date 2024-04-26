package no.uib.inf101.minesweeper.controller;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.minesweeper.model.GameState;

public interface ControllableGameModel {

  /**
   * Flags a cell at the given position.
   * 
   * @param pos the position of the cell to toggle flag on
   */
  void toggleFlag(CellPosition pos);

  /**
   * Reveals a cell at the given position.
   * 
   * @param pos the position of the cell to reveal
   */
  void revealCell(CellPosition pos);

  /**
   * Gets the game state.
   * 
   * @return the game state, either Active or Game Over
   */
  GameState getGameState();

  /**
   * Timer for the game.
   */
  void clockTick();

  /**
   * Returns the delay for the timer.
   * 
   * @return the delay in milliseconds
   */
  int getTimerDelay();

}
