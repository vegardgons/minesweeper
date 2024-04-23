package no.uib.inf101.minesweeper.view;

import java.awt.Color;

/**
 * Represents the default color theme for minesweeper.
 */
public class DefaultColorTheme implements ColorTheme {

  @Override
  public Color getBackgroundColor() {
    return Color.RED;
  }

  @Override
  public Color getCellColor() {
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
