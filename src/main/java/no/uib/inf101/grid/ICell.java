package no.uib.inf101.grid;

public interface ICell {
  
  void setBomb(boolean hasBomb);

  boolean hasBomb();

  boolean isRevealed();

  boolean isFlagged();

  void reveal();

  void setFlagged(boolean flagged);

  int getAdjacentBombs();

  void setAdjacentBombs(int count);
}
