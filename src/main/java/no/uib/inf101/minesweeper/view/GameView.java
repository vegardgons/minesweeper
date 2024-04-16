package no.uib.inf101.minesweeper.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import javax.swing.JPanel;

import no.uib.inf101.grid.Cell;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.minesweeper.model.GameState;

/** Represents the visuals for tetris. */
public class GameView extends JPanel {

  private ViewableGameModel minesweeperGrid;
  private ColorTheme colorTheme;
  private static final Color MARGINCOLOR = Color.LIGHT_GRAY;
  private static final double OUTERMARGIN = 5;
  private static final double INNERMARGIN = 2;

  /**
   * Creates a TetrisView with a specified grid.
   * 
   * @param minesweeperGrid the grid to be displayed
   */
  public GameView(ViewableGameModel minesweeperGrid) {
    this.minesweeperGrid = minesweeperGrid;
    this.colorTheme = new DefaultColorTheme();
    this.setBackground(colorTheme.getBackgroundColor());
    this.setFocusable(true);
    this.setPreferredSize(new Dimension(600, 500));
  }

  @Override
  public void paintComponent(Graphics g) {
    super.paintComponent(g);
    Graphics2D g2 = (Graphics2D) g;
    drawGame(g2);
    if (minesweeperGrid.getGameState() == GameState.GAME_OVER) {
      drawGameOver(g2);
    }
  }

  private void drawGame(Graphics2D g2) {
    double x = OUTERMARGIN;
    double y = OUTERMARGIN;
    double width = this.getWidth() - 2 * OUTERMARGIN;
    double height = this.getHeight() - 2 * OUTERMARGIN;
    Rectangle2D box = new Rectangle2D.Double(x, y, width, height);
    g2.setColor(MARGINCOLOR);
    g2.fill(box);
    CellPositionToPixelConverter cpx = new CellPositionToPixelConverter(box, minesweeperGrid.getDimension(), INNERMARGIN);
    drawCells(g2, minesweeperGrid.getCellsOnBoard(), cpx, colorTheme);
    //drawCells(g2, tetrisGrid.getFallingTetromino(), cpx, colorTheme);
  }

  /**
   * Draws the cells of the grid.
   * 
   * @param g2        the Graphics2D object used for drawing
   * @param grid      the grid the cells will be drawn
   * @param converter the converter used
   * @param color     the color theme
   */
  public static void drawCells(Graphics2D g2, Iterable<GridCell<Cell>> grid,
      CellPositionToPixelConverter converter, ColorTheme color) {
    for (GridCell<Cell> cell : grid) {
      g2.setColor(color.getCellColor(cell.value()));
      g2.fill(converter.getBoundsForCell(cell.pos()));
    }
  }

  private void drawGameOver(Graphics2D g2) {
    g2.setColor(this.colorTheme.getGameOverColor());
    g2.fill(getBounds());
    int fontSize = Math.min(getWidth(), getHeight()) / 7;
    Font font = new Font("TimesRoman", Font.PLAIN, fontSize);
    g2.setFont(font);
    g2.setColor(Color.RED);
    FontMetrics fm = g2.getFontMetrics();
    int textWidth = fm.stringWidth("GAME OVER");
    int textHeight = fm.getHeight();
    int x = (getWidth() - textWidth) / 2;
    int y = (getHeight() - textHeight) / 2 + fm.getAscent() - 20;
    g2.drawString("GAME OVER", x, y);
  }
}
