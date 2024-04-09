package no.uib.inf101.minesweeper.view;

import java.awt.Color;

public class DefaultColorTheme implements ColorTheme {

  @Override
  public Color getCellColor(char ch) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'getCellColor'");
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
