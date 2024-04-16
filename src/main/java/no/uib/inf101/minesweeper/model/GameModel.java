package no.uib.inf101.minesweeper.model;

import no.uib.inf101.grid.GridCell;
import no.uib.inf101.grid.GridDimension;
import no.uib.inf101.minesweeper.view.ViewableGameModel;


public class GameModel implements ViewableGameModel {

  private GameBoard board;
  private GameState gameState;

  public GameModel(GameBoard board) {
    this.board = board;

    this.gameState = GameState.ACTIVE_GAME;
  }

  @Override
  public GridDimension getDimension() {
    return this.board;
  }

  @Override
  public Iterable<GridCell<Character>> getCellsOnBoard() {
    return this.board;
  }

  @Override
  public GameState getGameState() {
    return this.gameState;
  }

  @Override
  public GameBoard getBoard() {
    return this.board;
  }

}
