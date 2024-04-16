package no.uib.inf101.minesweeper.view;

import java.awt.Color;

import no.uib.inf101.grid.Cell;

/** Represents the default color theme for tetris. */
public class DefaultColorTheme implements ColorTheme {

  @Override
  public Color getCellColor(Cell cell) {
    if (cell.isRevealed()) {
      if (cell.hasBomb()) {
        return Color.RED;
      } else {
        return Color.WHITE;
      }
    } else if (cell.isFlagged()) {
      return Color.YELLOW;
    } else {
      return Color.GRAY;
    }
  }

  @Override
  public Color getFrameColor() {
    return new Color(0, 0, 0, 0);
  }

  @Override
  public Color getBackgroundColor() {
    return Color.LIGHT_GRAY;
  }

  @Override
  public Color getGameOverColor() {
    return new Color(0, 0, 0, 128);
  }
}
