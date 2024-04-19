
package no.uib.inf101.minesweeper.view;

import java.awt.Color;

public interface ColorTheme {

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
  Color getCellColor();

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
   * Get the color of the game over screen.
   * 
   * @return the game over color
   */
  Color getGameOverColor();

  
  Color getWinColor();


}