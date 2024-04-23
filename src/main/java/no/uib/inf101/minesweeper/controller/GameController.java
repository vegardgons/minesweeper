package no.uib.inf101.minesweeper.controller;

import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JButton;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.minesweeper.model.GameState;
import no.uib.inf101.minesweeper.view.GameView;

/**
 * Represents the controller.
 */
public class GameController extends MouseAdapter {

  private ControllableGameModel controller;
  private GameView view;
  private Timer timer;

  /**
   * Creates a new GameController.
   * 
   * @param controller the controllable game model
   * @param view       the view
   */
  public GameController(ControllableGameModel controller, GameView view) {
    this.controller = controller;
    this.view = view;
    this.view.addMouseListener(this);
    this.timer = new Timer(controller.getTimerDelay(), this::clockTick);
    this.timer.start();
  }

  @Override
  public void mouseClicked(MouseEvent e) {
    if (this.controller.getGameState() == GameState.GAME_LOST || this.controller.getGameState() == GameState.GAME_WON) {
      System.out.println("Cannot interact, game is over.");
      return;
    }

    JButton button = (JButton) e.getSource();
    CellPosition pos = this.view.getPosFromButton(button);

    if (SwingUtilities.isLeftMouseButton(e)) {
      this.controller.openCell(pos);
    } else if (SwingUtilities.isRightMouseButton(e)) {
      this.controller.toggleFlag(pos);
    }
    this.view.repaint();
  }

  private void clockTick(ActionEvent e) {
    if (this.controller.getGameState() == GameState.ACTIVE_GAME) {
      this.controller.clockTick();
      this.timer.setDelay(this.controller.getTimerDelay());
      this.view.repaint();
    } else {
      this.timer.stop();
    }
  }
}