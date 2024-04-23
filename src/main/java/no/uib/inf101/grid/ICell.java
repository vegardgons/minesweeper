package no.uib.inf101.grid;


public interface ICell {
  
  /**
   * Sets whether the cell has a bomb.
   * 
   * @param hasBomb true if the cell has a bomb, false otherwise
   */
  void setBomb(boolean hasBomb);

  /**
   * Reports whether the cell has a bomb.
   * 
   * @return true if the cell has a bomb, false otherwise
   */
  boolean hasBomb();

  /**
   * Reports whether the cell has been revealed.
   * 
   * @return true if the cell has been revealed, false otherwise
   */
  boolean isRevealed();

  /**
   * Reports whether the cell has been flagged.
   * 
   * @return true if the cell has been flagged, false otherwise
   */
  boolean isFlagged();

  /**
   * Reveals the cell.
   */
  void reveal();

  /**
   * Sets whether the cell has been flagged.
   * 
   * @param flagged true if the cell has been flagged, false otherwise
   */
  void setFlagged(boolean flagged);

  /**
   * Gets the number of adjacent bombs.
   * 
   * @return the number of adjacent bombs
   */
  int getAdjacentBombs();

  /**
   * Sets the number of adjacent bombs.
   * 
   * @param count the number of adjacent bombs
   */
  void setAdjacentBombs(int count);
}
