package no.uib.inf101.minesweeper.controller;

import no.uib.inf101.minesweeper.model.GameState;

public interface ControllableMsModel {

  /**
   * Returns the current game state.
   * 
   * @return the current game state
   */
  GameState gameState();

}
