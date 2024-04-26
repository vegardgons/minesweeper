package no.uib.inf101.minesweeper.view;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.awt.Color;

import org.junit.jupiter.api.Test;

public class DefaultColorThemeTest {
  
  @Test
  void sanityDefaultColorThemeTest() {
    ColorTheme color = new DefaultColorTheme();
    assertEquals(Color.ORANGE, color.getBackgroundColor());
    assertEquals(Color.GRAY, color.getRevealedCellColor());
    assertEquals(Color.RED, color.getBombColor());
    assertEquals(Color.LIGHT_GRAY, color.getGridColor());
    assertEquals(Color.GREEN, color.getBackgroundWinColor());
  }

  @Test
  void getColorByNumberTest() {
    ColorTheme color = new DefaultColorTheme();
    assertEquals(Color.BLUE, color.getColorByNumber(1));
    assertEquals(Color.GREEN, color.getColorByNumber(2));
    assertEquals(Color.RED, color.getColorByNumber(3));
    assertEquals(new Color(0, 0, 139), color.getColorByNumber(4));
    assertEquals(new Color(139, 69, 19), color.getColorByNumber(5));
    assertEquals(Color.CYAN, color.getColorByNumber(6));
    assertEquals(new Color(47, 79, 79), color.getColorByNumber(7));
    assertEquals(Color.BLACK, color.getColorByNumber(8));
    assertThrows(IllegalArgumentException.class, () -> color.getColorByNumber(9));
  }
}

