package no.uib.inf101.minesweeper.model;

import java.util.ArrayList;
import java.util.List;

import no.uib.inf101.grid.Cell;
import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.grid.GridDimension;
import no.uib.inf101.minesweeper.controller.ControllableGameModel;
import no.uib.inf101.minesweeper.view.ViewableGameModel;

public class GameModel implements ViewableGameModel, ControllableGameModel {

  private GameBoard board;
  private GameState gameState;
  private List<GameObserver> observers = new ArrayList<>();

  public GameModel(GameBoard board) {
    this.board = board;
    this.gameState = GameState.ACTIVE_GAME;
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
  public void openCell(CellPosition pos) {
    if (gameState == GameState.GAME_OVER || gameState == GameState.GAME_WON) {
      
      return;
    }
    Cell cell = board.get(pos);
    if (cell.isRevealed() || cell.isFlagged()) {
      return;
    }
    cell.reveal();

    if (cell.hasBomb()) {
      gameState = GameState.GAME_OVER;

      notifyObservers(pos, CellState.TRIGGERED, 0);
      showAllBombs(pos);
      System.out.println("Game over!");
    } else {
      int count = cell.getAdjacentBombs();
      notifyObservers(pos, CellState.REVEALED, count);
      if (count == 0) {
        for (CellPosition neighbour : board.getNeighbours(pos)) {
          if (neighbour != null && !board.get(neighbour).isRevealed() && !board.get(neighbour).isFlagged()) {
            openCell(neighbour);
          }
        }
      }
    }
  }

  @Override
  public void showAllBombs(CellPosition triggeredPos) {
    for (GridCell<Cell> cell : board) {
      Cell bombCell = board.get(cell.pos());
      if (bombCell.hasBomb()) {
        CellState state = cell.pos().equals(triggeredPos) ? CellState.TRIGGERED : CellState.BOMB;
        notifyObservers(cell.pos(), state, bombCell.getAdjacentBombs());
      }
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

  public void newGame() {
    board.initialize(); // Reset and reinitialize the board
    gameState = GameState.ACTIVE_GAME;
    // Update observers about the reset state
    for (int row = 0; row < board.rows(); row++) {
        for (int col = 0; col < board.cols(); col++) {
            notifyObservers(new CellPosition(row, col), CellState.UNREVEALED, 0);
        }
    }
  }

}
