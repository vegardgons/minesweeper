package no.uib.inf101.minesweeper.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import no.uib.inf101.grid.GridDirection;
import no.uib.inf101.grid.Cell;
import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.Grid;

public class GameBoard extends Grid<Cell> {

  public GameBoard(int rows, int cols, int bombs) {
      super(rows, cols, new Cell(false));  // Initialize with a default Cell that has no bomb
  }
  
  public String prettyString() {
      StringBuilder result = new StringBuilder();
      for (int row = 0; row < rows(); row++) {
          for (int col = 0; col < cols(); col++) {
              Cell cell = get(new CellPosition(row, col));
              if (cell.isRevealed()) {
                  if (cell.hasBomb()) {
                      result.append("*");
                  } else {
                      int adjacent = cell.getAdjacentBombs();
                      result.append(adjacent > 0 ? Integer.toString(adjacent) : " ");
                  }
              } else if (cell.isFlagged()) {
                  result.append("F");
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

  public CellPosition getNeighbour(GridDirection dir, CellPosition pos) {
        int newRow = pos.row() + dir.getDx();
        int newCol = pos.col() + dir.getDy();
        CellPosition newPos = new CellPosition(newRow, newCol);

        if (positionIsOnGrid(newPos)) {
            return new CellPosition(newRow, newCol);
        }
        return null; // or throw an exception, or handle however you prefer
    }

    
}
