package no.uib.inf101.minesweeper.view;

import java.awt.Color;

/**
 * Represents the default color theme for minesweeper.
 */
public class DefaultColorTheme implements ColorTheme {

  @Override
  public Color getColorByNumber(int number) {
    return switch (number) {
      case 1 -> Color.BLUE;
      case 2 -> Color.GREEN;
      case 3 -> Color.RED;
      case 4 -> new Color(0, 0, 139); // Dark blue
      case 5 -> new Color(139, 69, 19); // Dark brown
      case 6 -> Color.CYAN;
      case 7 -> new Color(47, 79, 79); // Dark slate gray
      case 8 -> Color.BLACK;
      default -> throw new IllegalArgumentException("Invalid number: " + number);
    };
  }

  @Override
  public Color getBackgroundColor() {
    return Color.ORANGE;
  }

  @Override
  public Color getRevealedCellColor() {
    return Color.GRAY;
  }

  @Override
  public Color getBombColor() {
    return Color.RED;
  }

  @Override
  public Color getGridColor() {
    return Color.LIGHT_GRAY;
  }

  @Override
  public Color getBackgroundWinColor() {
    return Color.GREEN;
  }

}
