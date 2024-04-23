package no.uib.inf101.grid;

/**
 * Represents a cell in the grid.
 */
public class Cell implements ICell {
  private boolean bomb;
  private boolean revealed;
  private boolean flagged;
  private int adjacentBombs;

  /**
   * Creates a new cell.
   * 
   * @param bomb true if the cell has a bomb, false otherwise
   */
  public Cell(boolean bomb) {
    this.bomb = bomb;
    this.revealed = false;
    this.flagged = false;
    this.adjacentBombs = 0;
  }

  @Override
  public void setBomb(boolean hasBomb) {
    this.bomb = hasBomb;
  }

  @Override
  public boolean hasBomb() {
    return this.bomb;
  }

  @Override
  public boolean isRevealed() {
    return this.revealed;
  }

  @Override
  public boolean isFlagged() {
    return this.flagged;
  }

  @Override
  public void reveal() {
    this.revealed = true;
  }

  @Override
  public void setFlagged(boolean flagged) {
    this.flagged = flagged;
  }

  @Override
  public int getAdjacentBombs() {
    return this.adjacentBombs;
  }

  @Override
  public void setAdjacentBombs(int count) {
    this.adjacentBombs = count;
  }
}
