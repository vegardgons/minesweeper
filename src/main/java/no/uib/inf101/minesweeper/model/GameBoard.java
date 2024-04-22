package no.uib.inf101.minesweeper.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Random;

import no.uib.inf101.grid.GridDirection;
import no.uib.inf101.grid.Cell;
import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.Grid;

/**
 * Represents a game board for the Minesweeper game.
 * Extends the Grid class to provide a grid-based structure for the game board.
 */
public class GameBoard extends Grid<Cell> {

  private int totalMines;
  private boolean minesPlaced = false;

  public GameBoard(int rows, int cols, int totalMines) {
    super(rows, cols, new Cell(false)); // Initialize with a default Cell that has no bomb
    this.totalMines = totalMines;
    initialize();
  }

  private void initialize() {
    for (int row = 0; row < this.rows(); row++) {
      for (int col = 0; col < this.cols(); col++) {
        set(new CellPosition(row, col), new Cell(false));
      }
    }
  }

  
  public void firstClick(CellPosition firstClickPos) {
    if (!minesPlaced) {
      placeMines(firstClickPos);
      calculateAdjacentMines();
      minesPlaced = true;
    }
  }

  private void placeMines(CellPosition firstClickPos) {
    Random random = new Random();
    Collection<CellPosition> excludedPositions = getNeighbours(firstClickPos);
    excludedPositions.add(firstClickPos);
    int minesToPlace = 0;
    while (minesToPlace < this.totalMines) {
      int row = random.nextInt(this.rows());
      int col = random.nextInt(this.cols());
      CellPosition pos = new CellPosition(row, col);
      Cell cell = get(pos);
      if (!excludedPositions.contains(pos) && !cell.hasBomb()) {
        cell.setBomb(true);
        minesToPlace++;
      }
    }
  }

  /**
   * Returns the total number of mines on the board.
   * 
   * @return the total number of mines
   */
  public int getTotalMines() {
    return this.totalMines;
  }

  private void calculateAdjacentMines() {
    for (int row = 0; row < this.rows(); row++) {
      for (int col = 0; col < this.cols(); col++) {
        CellPosition pos = new CellPosition(row, col);
        Cell cell = get(pos);
        if (!cell.hasBomb()) {
          int mines = 0;
          for (GridDirection dir : GridDirection.EIGHT_DIRECTIONS) {
            CellPosition neighbourPos = getNeighbour(dir, pos);
            if (neighbourPos != null && get(neighbourPos).hasBomb()) {
              mines++;
            }
          }
          cell.setAdjacentBombs(mines);
        }
      }
    }
  }

  /**
   * Generates a formatted representation of the minesweeper board. Each cell
   * is represented by a single character, and rows are separated by
   * newline.
   * 
   * @return a string representation of the minesweeper board
   */
  public String prettyString() {
    StringBuilder result = new StringBuilder();
    for (int row = 0; row < this.rows(); row++) {
      for (int col = 0; col < this.cols(); col++) {
        Cell cell = get(new CellPosition(row, col));
        if (cell.hasBomb()) {
          result.append("*");
        } else {
          result.append("-");
        }
      }
      result.append("\n");
    }
    return result.toString().strip();
  }

  public Collection<CellPosition> getNeighbours(CellPosition pos) {
    List<CellPosition> neighbours = new ArrayList<>();
    for (GridDirection dir : GridDirection.EIGHT_DIRECTIONS) {
      neighbours.add(this.getNeighbour(dir, pos));
    }
    return neighbours;
  }

  private CellPosition getNeighbour(GridDirection dir, CellPosition pos) {
    int newRow = pos.row() + dir.getDx();
    int newCol = pos.col() + dir.getDy();
    CellPosition newPos = new CellPosition(newRow, newCol);

    if (positionIsOnGrid(newPos)) {
      return new CellPosition(newRow, newCol);
    }
    return null;
  }

}
