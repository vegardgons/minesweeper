package no.uib.inf101.minesweeper.controller;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.SwingUtilities;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.minesweeper.model.GameModel;

public class GameController extends MouseAdapter {

  private CellPosition pos;
  private GameModel model;

  public GameController(GameModel model, CellPosition pos) {
    this.model = model;
    this.pos = pos;
  }

  @Override
  public void mouseClicked(MouseEvent e) {
    if (SwingUtilities.isLeftMouseButton(e)) {
        model.openCell(pos);
    } else if (SwingUtilities.isRightMouseButton(e)) {
        model.toggleFlag(pos);
    }
}

}