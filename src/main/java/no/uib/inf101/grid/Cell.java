package no.uib.inf101.grid;

public class Cell implements ICell{
  private boolean bomb;
  private boolean revealed;
  private boolean flagged;
  private int adjacentBombs;  // Number of adjacent bombs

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
  
  // Check if the cell has a bomb
  @Override
  public boolean hasBomb() {
      return this.bomb;
  }

  // Check if the cell is revealed
  @Override
  public boolean isRevealed() {
      return this.revealed;
  }

  // Check if the cell is flagged
  @Override
  public boolean isFlagged() {
      return this.flagged;
  }

  // Set the cell as revealed
  @Override
  public void reveal() {
      this.revealed = true;
  }

  // Set or unset the flag on the cell
  @Override
  public void setFlagged(boolean flagged) {
      this.flagged = flagged;
  }

  // Get the number of adjacent bombs
  @Override
  public int getAdjacentBombs() {
      return this.adjacentBombs;
  }

  // Set the number of adjacent bombs (usually set up when initializing the board)
  @Override
  public void setAdjacentBombs(int count) {
      this.adjacentBombs = count;
  }
}
