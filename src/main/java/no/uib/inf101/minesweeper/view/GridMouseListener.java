package no.uib.inf101.minesweeper.view;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.SwingUtilities;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.minesweeper.model.GameModel;
import no.uib.inf101.minesweeper.model.GameState;

public class GridMouseListener extends MouseAdapter {

  private CellPosition pos;
  private GameModel model;

  public GridMouseListener(GameModel model, CellPosition pos) {
    this.model = model;
    if (pos == null) {
      throw new IllegalArgumentException("CellPosition cannot be null in listener.");
  }
    this.pos = pos;

  }

  @Override
  public void mouseClicked(MouseEvent e) {
    if (model.getGameState() == GameState.GAME_OVER) {
      System.out.println("Cannot interact, game is over.");
      return;
    }

    if (SwingUtilities.isLeftMouseButton(e)) {
      System.out.println("Left click");
      System.out.println("model is: " + model);
      model.revealCell(pos);

    } else if (SwingUtilities.isRightMouseButton(e)) {
      System.out.println("Flagging cell at " + pos);
      model.toggleFlag(pos);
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