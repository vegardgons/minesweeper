package no.uib.inf101.minesweeper.view;

import java.awt.Color;

import no.uib.inf101.grid.Cell;

/** Interface that defines the color theme for the game. */
public interface ColorTheme {

  /**
   * Gets the cell color for a specified character.
   * 
   * @param ch the character to get a cell color
   * @return a Color -object, cannot be null
   * @throws IllegalArgumentException if there is no available color for
   *                                  the specified character
   */
  Color getCellColor(Cell cell);

  /**
   * Gets the frame color of the board.
   * 
   * @return the frame color of the board, cannot be null
   */
  Color getFrameColor();

  /**
   * Gets the background color of the board.
   * 
   * @return the background color, can be null, but not transparent
   */
  Color getBackgroundColor();

  /**
   * Gets the color of the board when game state is Game Over.
   * 
   * @return the color when Game Over
   */
  Color getGameOverColor();
}
