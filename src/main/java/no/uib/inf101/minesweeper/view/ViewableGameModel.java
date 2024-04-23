package no.uib.inf101.minesweeper.view;

import no.uib.inf101.grid.CellPosition;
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

    /**
   * Shows all bombs on the board.
   * 
   * @param position the position of the cell that was clicked
   */
  void showAllBombs(CellPosition position);

  /**
   * Gets the number of bombs remaining.
   * 
   * @return the number of bombs remaining
   */
  int getBombsRemaining();
  
  /**
   * Gets the timer.
   * 
   * @return the timer
   */
  int getTimer();
}