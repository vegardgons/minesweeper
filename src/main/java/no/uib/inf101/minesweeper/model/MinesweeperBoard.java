package no.uib.inf101.minesweeper.model;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.Grid;

public class MinesweeperBoard extends Grid<Character> {

  public MinesweeperBoard(int rows, int cols) {
    super(rows, cols, '-');
  }
  
  public String prettyString() {
    StringBuilder result = new StringBuilder();
    for (int row = 0; row < rows(); row++) {
      for (int col = 0; col < cols(); col++) {
        result.append(get(new CellPosition(row, col)));
      }
      result.append("\n");
    }
    return result.toString().strip();
  }
}

