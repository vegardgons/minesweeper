package no.uib.inf101.minesweeper.view;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.awt.Color;

import org.junit.jupiter.api.Test;

public class DefaultColorThemeTest {
  
  @Test
  public void sanityDefaultColorThemeTest() {
    ColorTheme color = new DefaultColorTheme();
    assertEquals(Color.RED, color.getBackgroundColor());
    assertEquals(Color.GRAY, color.getRevealedCellColor());
    assertEquals(Color.RED, color.getBombColor());
    assertEquals(Color.LIGHT_GRAY, color.getGridColor());
    assertEquals(Color.GREEN, color.getBackgroundWinColor());
    assertThrows(IllegalArgumentException.class, () -> color.getColorByNumber(9));
  }
}

