package no.uib.inf101.minesweeper.model;

import no.uib.inf101.grid.CellPosition;

public interface GameObserver {
  void updateCell(CellPosition position, CellState state, int adjacentBombs);
}
