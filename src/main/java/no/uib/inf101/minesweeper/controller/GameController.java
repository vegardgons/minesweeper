package no.uib.inf101.minesweeper.controller;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.minesweeper.model.GameState;
import no.uib.inf101.minesweeper.view.GameView;
import no.uib.inf101.minesweeper.view.MenuView;

/**
 * Represents the controller.
 */
public class GameController extends MouseAdapter implements java.awt.event.KeyListener {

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
    this.view.addKeyListener(this);

    this.timer = new Timer(controller.getTimerDelay(), this::clockTick);
    this.timer.start();
  }

  @Override
  public void mouseClicked(MouseEvent e) {
    this.view.requestFocusInWindow();
    if (this.controller.getGameState() == GameState.GAME_LOST || this.controller.getGameState() == GameState.GAME_WON) {
      System.out.println("Cannot interact, game is over.");
      return;
    }

    JButton button = (JButton) e.getSource();
    CellPosition pos = this.view.getPosFromButton(button);

    if (SwingUtilities.isLeftMouseButton(e)) {
      this.controller.revealCell(pos);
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

  @Override
  public void keyTyped(KeyEvent e) {
  }

  @Override
  public void keyPressed(KeyEvent e) {
    if (e.getKeyCode() == KeyEvent.VK_R) {
      if (this.controller.getGameState() != GameState.ACTIVE_GAME) {
        System.out.println("Returning to main menu.");
        resetGame();
      }
    }
  }

  private void resetGame() {
    JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this.view);
    if (frame != null) {
      frame.dispose(); // Close current game
    }
    new MenuView(); // Open new menu
  }

  @Override
  public void keyReleased(KeyEvent e) {
  }
}