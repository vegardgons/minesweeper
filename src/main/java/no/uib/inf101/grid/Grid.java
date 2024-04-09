package no.uib.inf101.grid;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/** Represents a grid. */
public class Grid<E> implements IGrid<E> {

  private int rows;
  private int cols;
  private int bombs;
  
  private E defaultValue;
  private List<GridCell<E>> grid;

  /**
   * Creates a Grid with specified number of rows and cols.
   * 
   * @param rows the number of rows
   * @param cols the number of cols
   */
  public Grid(int rows, int cols) {
    this.rows = rows;
    this.cols = cols;
    this.defaultValue = null;
    iterator();
  }

  /**
   * Creates a Grid with specified number of rows and cols, and a default
   * value for grid cells.
   * 
   * @param rows         the number of rows
   * @param cols         the number of cols
   * @param defaultValue the default value for grid cells
   */
  public Grid(int rows, int cols, E defaultValue) {
    this.rows = rows;
    this.cols = cols;
    this.defaultValue = defaultValue;
    iterator();
  }

  @Override
  public int rows() {
    return this.rows;
  }

  @Override
  public int cols() {
    return this.cols;
  }

  @Override
  public Iterator<GridCell<E>> iterator() {
    if (grid == null) {
      grid = new ArrayList<GridCell<E>>();
      for (int row = 0; row < rows; row++) {
        for (int col = 0; col < cols; col++) {
          grid.add(new GridCell<>(new CellPosition(row, col), defaultValue));
        }
      }
    }
    return grid.iterator();
  }

  @Override
  public void set(CellPosition pos, E value) {
    for (GridCell<E> cellValue : this.grid) {
      if (cellValue.pos().row() == pos.row() && cellValue.pos().col() == pos.col()) {
        this.grid.set(grid.indexOf(cellValue), new GridCell<E>(pos, value));
        return;
      }
    }
    throw new IndexOutOfBoundsException();
  }

  @Override
  public E get(CellPosition pos) {
    for (GridCell<E> cellValue : this.grid) {
      if (cellValue.pos().row() == pos.row() && cellValue.pos().col() == pos.col()) {
        return cellValue.value();
      }
    }
    throw new IndexOutOfBoundsException();
  }

  @Override
  public boolean positionIsOnGrid(CellPosition pos) {
    if (pos.row() >= 0 && pos.row() < rows && pos.col() >= 0 && pos.col() < cols) {
      return true;
    }
    return false;
  }
}

