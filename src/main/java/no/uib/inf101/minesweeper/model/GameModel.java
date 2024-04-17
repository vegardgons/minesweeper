package no.uib.inf101.minesweeper.model;

import java.util.ArrayList;
import java.util.List;

import no.uib.inf101.grid.Cell;
import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.grid.GridDimension;
import no.uib.inf101.minesweeper.view.ViewableGameModel;

public class GameModel implements ViewableGameModel {

  private GameBoard board;
  private GameState gameState;
  private CellState cellState;
  private List<GameObserver> observers = new ArrayList<>();

  public GameModel(GameBoard board) {
    this.board = board;
    this.gameState = GameState.ACTIVE_GAME;
    this.cellState = CellState.UNREVEALED;
  }

  public void addObserver(GameObserver observer) {
    observers.add(observer);
  }

  private void notifyObservers(CellPosition pos, CellState state, int adjacentBombs) {
    for (GameObserver observer : observers) {
      observer.updateCell(pos, state, adjacentBombs);
    }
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
    if (gameState == GameState.GAME_OVER || pos == null) {
      return;
    }
    Cell cell = board.get(pos);
    if (cell.isRevealed() || cell.isFlagged()) {
      return;
    }
    cell.reveal();

    if (cell.hasBomb()) {
      gameState = GameState.GAME_OVER;
      notifyObservers(pos, CellState.BOMB, 0);
      System.out.println("Game over!");
    } else {
      int count = cell.getAdjacentBombs();
      notifyObservers(pos, CellState.REVEALED, count);
      if (count == 0) {
        for (CellPosition neighbour : board.getNeighbours(pos)) {
          if (neighbour != null && !board.get(neighbour).isRevealed() && !board.get(neighbour).isFlagged()) {
            revealCell(neighbour);

          }
        }
      }
      System.out.println("Revealed cell at " + pos + " with " + count + " adjacent bombs.");
    }
  }

  
  @Override
  public void toggleFlag(CellPosition pos) {
    if (gameState == GameState.GAME_OVER) {
      return;
    }
    Cell cell = board.get(pos);
    if (!cell.isRevealed()) {
      cell.setFlagged(!cell.isFlagged()); // Toggle flag
      notifyObservers(pos, cell.isFlagged() ? CellState.FLAGGED : CellState.UNREVEALED, 0);
    }
  }

}
