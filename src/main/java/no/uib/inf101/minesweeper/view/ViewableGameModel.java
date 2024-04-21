package no.uib.inf101.minesweeper.view;

import no.uib.inf101.grid.Cell;
import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.minesweeper.model.CellState;
import no.uib.inf101.minesweeper.model.GameBoard;
import no.uib.inf101.minesweeper.model.GameObserver;
import no.uib.inf101.minesweeper.model.GameState;

/** Represents a minesweeper model that can be viewed. */
public interface ViewableGameModel {

  /**
   * Gets the game state.
   * 
   * @return the game state, either Active or Game Over
   */
  GameState getGameState();

  /**
   * Adds an observer to the model.
   * 
   * @param observer the observer to add
   */
  void addObserver(GameObserver observer);

  /**
   * Gets the game board.
   * 
   * @return the game board
   */
  GameBoard getBoard();

}