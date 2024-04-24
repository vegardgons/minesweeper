package no.uib.inf101.minesweeper.model;

/**
 * Represents the state of a cell.
 */
public enum CellState {
  REVEALED,
  FLAGGED,
  UNREVEALED,
  TRIGGERED,
  BOMB,
  INCORRECT_FLAG
}
