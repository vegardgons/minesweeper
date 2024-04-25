package no.uib.inf101.minesweeper.model;

import java.util.ArrayList;
import java.util.List;

import no.uib.inf101.grid.Cell;
import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.minesweeper.controller.ControllableGameModel;
import no.uib.inf101.minesweeper.view.ViewableGameModel;

/**
 * Represents the model of Minesweeper, implementing both the viewable and
 * controllable interfaces.
 */
public class GameModel implements ViewableGameModel, ControllableGameModel {

  private GameBoard board;
  private GameState gameState;
  private List<GameObserver> observers = new ArrayList<>();
  private int totalNonBombCells;
  private int nonBombCellsRevealed = 0;
  private int bombsRemaining;
  private int timer;

  /**
   * Creates a new game model with the specified game board.
   * 
   * @param board the game board
   */
  public GameModel(GameBoard board) {
    this.board = board;
    this.gameState = GameState.ACTIVE_GAME;
    this.totalNonBombCells = this.board.rows() * this.board.cols() - this.board.getTotalMines();
    this.bombsRemaining = this.board.getTotalMines();
    this.timer = 0;
  }

  // Notifies all observers about a change in the state of a cell
  private void notifyObservers(CellPosition pos, CellState state, int adjacentBombs) {
    for (GameObserver observer : this.observers) {
      observer.updateCell(pos, state, adjacentBombs);
    }
  }

  @Override
  public GameState getGameState() {
    return this.gameState;
  }

  @Override
  public void openCell(CellPosition pos) {
    if (this.gameState != GameState.ACTIVE_GAME) {
      return;
    }

    this.board.firstClick(pos);

    Cell cell = this.board.get(pos);
    if (cell.isRevealed() || cell.isFlagged()) {
      return;
    }

    cell.reveal();

    if (cell.hasBomb()) {
      this.gameState = GameState.GAME_LOST;
      notifyObservers(pos, CellState.TRIGGERED, 0);
      showAllBombs(pos);
      System.out.println("You lost!");
    } else {

      nonBombCellsRevealed++;
      int adjecentBombs = cell.getAdjacentBombs();

      notifyObservers(pos, CellState.REVEALED, adjecentBombs);
      // If the cell has no adjacent bombs, reveal all neighbours
      if (adjecentBombs == 0) {
        autoRevealNeighbours(pos);
      }
      if (checkWin() && this.gameState == GameState.ACTIVE_GAME) {
        this.gameState = GameState.GAME_WON;
        flagAllBombs();
        System.out.println("You won!");
        return;
      }
    }
  }

  // Flags all bombs that have not been flagged
  private void flagAllBombs() {
    for (GridCell<Cell> cell : this.board) {
      Cell bombCell = this.board.get(cell.pos());
      if (bombCell.hasBomb() && !bombCell.isFlagged()) {
        bombCell.setFlagged(true);
        // Notify observers about the change in state
        notifyObservers(cell.pos(), CellState.FLAGGED, 0);
      }
    }
  }

  private boolean checkWin() {
    // If there are no mines, winning could be just revealing all cells or some
    // other condition.
    if (this.board.getTotalMines() == 0) {
      return this.nonBombCellsRevealed == this.board.rows() * this.board.cols();
    }
    return this.nonBombCellsRevealed == this.totalNonBombCells;
  }

  // Reveals all neighbours of a cell that has no adjacent bombs
  private void autoRevealNeighbours(CellPosition pos) {
    for (CellPosition neighbor : this.board.getNeighbours(pos)) {
      if (neighbor != null && !this.board.get(neighbor).isRevealed() && !this.board.get(neighbor).isFlagged()) {
        openCell(neighbor);
      }
    }
  }

  private void showAllBombs(CellPosition triggeredPos) {
    for (GridCell<Cell> cell : this.board) {
      Cell bombCell = this.board.get(cell.pos());
      CellState state;

      if (bombCell.hasBomb()) {

        if (cell.pos().equals(triggeredPos)) {
          state = CellState.TRIGGERED; // The bomb that was clicked
        } else if (bombCell.isFlagged()) {
          state = CellState.FLAGGED; // Correctly flagged bombs

        } else {
          state = CellState.BOMB; // Other bombs
        }
      } else if (bombCell.isFlagged() && !bombCell.hasBomb()) {
        state = CellState.INCORRECT_FLAG;
      } else {
        continue; // Skip non-bomb cells
      }
      // Notify observers about the change in state
      notifyObservers(cell.pos(), state, bombCell.getAdjacentBombs());
    }
  }

  @Override
  public void toggleFlag(CellPosition pos) {
    if (this.gameState != GameState.ACTIVE_GAME) {
      return;
    }

    Cell cell = this.board.get(pos);

    if (!cell.isRevealed()) {
      // Toggle the flag
      cell.setFlagged(!cell.isFlagged());
      // Update the number of bombs remaining, can go negative
      if (cell.isFlagged()) {
        bombsRemaining--;
      } else {
        bombsRemaining++;
      }

      CellState newState;
      if (cell.isFlagged()) {
        newState = CellState.FLAGGED;
      } else {
        newState = CellState.UNREVEALED;
      }

      // Notify observers about the change in state,
      notifyObservers(pos, newState, 0);
    }
  }

  @Override
  public void addObserver(GameObserver observer) {
    this.observers.add(observer);
  }

  @Override
  public GameBoard getBoard() {
    return this.board;
  }

  @Override
  public int getBombsRemaining() {
    return this.bombsRemaining;
  }

  @Override
  public void clockTick() {
    if (this.gameState == GameState.ACTIVE_GAME) {
      this.timer++;
    }
  }

  @Override
  public int getTimerDelay() {
    return 1000;
  }

  @Override
  public int getTimer() {
    return this.timer;
  }

}
