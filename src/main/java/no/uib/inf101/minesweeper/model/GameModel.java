package no.uib.inf101.minesweeper.model;

import no.uib.inf101.grid.Cell;
import no.uib.inf101.grid.CellPosition;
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
  public Iterable<GridCell<Cell>> getCellsOnBoard() {
    return this.board;
  }

  @Override
  public GameState getGameState() {
    return this.gameState;
  }

  @Override
  public void revealCell(CellPosition pos) {
    if (gameState == GameState.GAME_OVER) {
      return;
    }
    Cell cell = board.get(pos);
    if (cell.isRevealed() || cell.isFlagged()) {
      return;
    }
    cell.reveal();

    if (cell.hasBomb()) {
      gameState = GameState.GAME_OVER;
      System.out.println("Game over!");
    } else {
      System.out.println("Revealed cell at " + pos);
      int count = cell.getAdjacentBombs();
      if (count == 0) {
        for (CellPosition neighbour : board.getNeighbours(pos)) {
          revealCell(neighbour);
        }
      }
    }

  }

}
