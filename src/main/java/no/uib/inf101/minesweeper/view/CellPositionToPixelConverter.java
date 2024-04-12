package no.uib.inf101.minesweeper.view;

import java.awt.geom.Rectangle2D;
import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridDimension;

/** */
public class CellPositionToPixelConverter {
  private Rectangle2D box;
  private GridDimension gd;
  private double margin;

  /**
   * Creates a new CellPositionToPixelConverter with specified
   * Rectangle2D, GridDimension and margin.
   * 
   * @param box    the box where the grid will be displayed
   * @param gd     the dimension of the gird
   * @param margin the margin between the cells
   */
  public CellPositionToPixelConverter(Rectangle2D box, GridDimension gd, double margin) {
    this.box = box;
    this.gd = gd;
    this.margin = margin;
  }

  /**
   * Gets the bounds for the cell with specified cell position.
   * 
   * @param cp the cell position to convert
   * @return a new Rectangle2D with calculated position and dimension
   */
  public Rectangle2D getBoundsForCell(CellPosition cp) {
    double cellWidth = (this.box.getWidth() - ((this.gd.cols() + 1) * this.margin)) / this.gd.cols();
    double cellHeight = (this.box.getHeight() - ((this.gd.rows() + 1) * this.margin)) / this.gd.rows();
    double cellX = (this.box.getX() + this.margin) + ((cellWidth + this.margin) * cp.col());
    double cellY = (this.box.getY() + this.margin) + ((cellHeight + this.margin) * cp.row());
    return new Rectangle2D.Double(cellX, cellY, cellWidth, cellHeight);
  }
}

