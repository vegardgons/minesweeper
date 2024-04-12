package no.uib.inf101.minesweeper.view;

import java.awt.Color;

/** Represents the default color theme for tetris. */
public class DefaultColorTheme implements ColorTheme {

  @Override
  public Color getCellColor(char ch) {
    return switch (ch) {
    case 'L' -> Color.ORANGE;
    case 'J' -> Color.BLUE;
    case 'S' -> Color.GREEN;
    case 'Z' -> Color.RED;
    case 'T' -> Color.MAGENTA;
    case 'O' -> Color.YELLOW;
    case 'I' -> Color.CYAN;
    case '-' -> Color.WHITE;
    default -> throw new IllegalArgumentException("No available color for '" + ch + "'");
    };
  }

  @Override
  public Color getFrameColor() {
    return new Color(0, 0, 0, 0);
  }

  @Override
  public Color getBackgroundColor() {
    return null;
  }

  @Override
  public Color getGameOverColor() {
    return new Color(0, 0, 0, 128);
  }
}
