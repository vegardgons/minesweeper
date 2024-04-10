package no.uib.inf101.minesweeper.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import no.uib.inf101.minesweeper.view.StartGameButtonListener;

/**
 * A class for clickable panels
 * This is basically a Button with some special design that changes.
 * When this panel is clicked a call to the MouseListener will be made
 * which then changes the color.
 *
 * @author Anna Eilertsen - anna.eilertsen@uib.no
 * @author Martin Vatshelle - martin.vatshelle@uib.no
 */
public class GamePanel extends JFrame {

  private JPanel startPanel;
  private JPanel gamePanel;

  public GamePanel() {
    super("Minesweeper Start Window");
    setSize(300, 200);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);

    JButton startGameButton = new JButton("Start Game");
    startGameButton.addActionListener(new StartGameButtonListener());

    startPanel = new JPanel();
    startPanel.add(startGameButton);

    add(startPanel);
    setVisible(true);
  }

  private void showGamePanel() {
    // Clear startPanel
    getContentPane().remove(startPanel);

    // Create gamePanel
    gamePanel = new JPanel(new GridLayout(8, 8)); // Example: 8x8 grid
    for (int i = 0; i < 64; i++) {
      JButton tileButton = new JButton();
      gamePanel.add(tileButton);
    }

    // Add gamePanel to the content pane
    getContentPane().add(gamePanel);

    // Refresh the content pane
    revalidate();
    repaint();
  }
}