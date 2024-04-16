package no.uib.inf101.grid;

public class Cell {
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

  // Check if the cell has a bomb
  public boolean hasBomb() {
      return bomb;
  }

  // Check if the cell is revealed
  public boolean isRevealed() {
      return revealed;
  }

  // Check if the cell is flagged
  public boolean isFlagged() {
      return flagged;
  }

  // Set the cell as revealed
  public void reveal() {
      this.revealed = true;
  }

  // Set or unset the flag on the cell
  public void setFlagged(boolean flagged) {
      this.flagged = flagged;
  }

  // Get the number of adjacent bombs
  public int getAdjacentBombs() {
      return adjacentBombs;
  }

  // Set the number of adjacent bombs (usually set up when initializing the board)
  public void setAdjacentBombs(int count) {
      this.adjacentBombs = count;
  }
}
