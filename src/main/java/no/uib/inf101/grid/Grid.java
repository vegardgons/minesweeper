package no.uib.inf101.grid;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Grid<E> implements IGrid<E> {

  int rows;
  int cols;
  E defaultValue;
  List<GridCell<E>> grid;

  public Grid(int rows, int cols) {
    this.rows = rows;
    this.cols = cols;
    this.defaultValue = null;
    iterator();
  }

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
          E cell = createNewCell();
          grid.add(new GridCell<>(new CellPosition(row, col), cell));
        }
      }
    }
    return grid.iterator();
  }

  // This method assumes you're working specifically with Cells; adjust as necessary for other types
@SuppressWarnings("unchecked")
private E createNewCell() {
    if (defaultValue instanceof Cell) {
        Cell defaultCell = (Cell) defaultValue;
        return (E) new Cell(defaultCell.hasBomb()); // Modify this if the Cell constructor needs different handling
    }
    return defaultValue; // Fallback for non-Cell types, adjust logic as needed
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
