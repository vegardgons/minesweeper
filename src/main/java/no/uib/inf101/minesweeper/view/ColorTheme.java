
package no.uib.inf101.minesweeper.view;

import java.awt.Color;

public interface ColorTheme {

  /**
   * Get the color of the number.
   * 
   * @param number the number to get the color of
   * @return the color of the number
   */
  Color getColorByNumber(int number);

  /**
   * Get the background color of the game.
   * 
   * @return the background color
   */
  Color getBackgroundColor();

  /**
   * Get the color of a cell.
   * 
   * @return the cell color
   */
  Color getRevealedCellColor();

  /**
   * Get the color of a bomb.
   * 
   * @return the bomb color
   */
  Color getBombColor();

  /**
   * Get the color of the grid.
   * 
   * @return the grid color
   */
  Color getGridColor();

  /**
   * Get the background color of the win screen.
   * 
   * @return the win color
   */
  Color getBackgroundWinColor();


}