package no.uib.inf101.minesweeper.model;

public enum GameSettings {
  EASY(10, 10, 10),
  MEDIUM(16, 16, 40), 
  HARD(22, 22, 99);

  private final int height;
  private final int width;
  private final int mines;

  GameSettings (int height, int width, int mines) {
    this.width = width;
    this.height = height;
    this.mines = mines;
  }

  public int getHeight() {
    return this.height;
  }

  public int getWidth() {
    return this.width;
  }

  public int getMines() {
    return this.mines;
  }
}
