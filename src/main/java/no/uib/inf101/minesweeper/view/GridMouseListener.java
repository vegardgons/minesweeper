package no.uib.inf101.minesweeper.view;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.SwingUtilities;

import no.uib.inf101.grid.CellPosition;

public class GridMouseListener extends MouseAdapter {

  private CellPosition pos;

  public GridMouseListener(CellPosition pos) {
    this.pos = pos;
  }

  @Override
  public void mouseClicked(MouseEvent e) {
    if (SwingUtilities.isLeftMouseButton(e)) {
      System.out.println("Left click");
   




    } else if (SwingUtilities.isRightMouseButton(e)) {
      System.out.println("Flagging cell at " + pos);
    }
  }

  @Override
  public void mousePressed(MouseEvent e) {
    
  }

  @Override
  public void mouseReleased(MouseEvent e) {
    
  }

  @Override
  public void mouseEntered(MouseEvent e) {
    
  }

  @Override
  public void mouseExited(MouseEvent e) {
    
  }
}