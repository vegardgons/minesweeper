package no.uib.inf101.minesweeper.model;

import no.uib.inf101.grid.GridCell;
import no.uib.inf101.grid.GridDimension;
import no.uib.inf101.minesweeper.view.ViewableMinesweeperModel;


public class MinesweeperModel implements ViewableMinesweeperModel {

  private MinesweeperBoard board;
  private GameState gameState;

  public MinesweeperModel(MinesweeperBoard board) {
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

}
