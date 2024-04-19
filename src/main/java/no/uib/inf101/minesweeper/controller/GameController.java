package no.uib.inf101.minesweeper.controller;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JButton;
import javax.swing.SwingUtilities;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.minesweeper.model.GameModel;
import no.uib.inf101.minesweeper.model.GameState;
import no.uib.inf101.minesweeper.view.GameView;

public class GameController extends MouseAdapter {

  private GameModel model;
  private GameView view;

  public GameController(GameModel model, GameView view) {
    this.model = model;
    this.view = view;
    this.view.addMouseListener(this);
  }

  @Override
  public void mouseClicked(MouseEvent e) {
    if (this.model.getGameState() == GameState.GAME_OVER || this.model.getGameState() == GameState.GAME_WON) {
      System.out.println("Cannot interact, game is over.");
      return;
    }

    JButton button = (JButton) e.getSource();
    CellPosition pos = this.view.getPosFromButton(button);

    if (SwingUtilities.isLeftMouseButton(e)) {
      this.model.openCell(pos);
    } else if (SwingUtilities.isRightMouseButton(e)) {
      this.model.toggleFlag(pos);
    }
    this.view.repaint();
  }

}