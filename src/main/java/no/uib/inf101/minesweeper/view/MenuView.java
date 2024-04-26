package no.uib.inf101.minesweeper.view;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import no.uib.inf101.minesweeper.controller.GameController;
import no.uib.inf101.minesweeper.model.GameBoard;
import no.uib.inf101.minesweeper.model.GameModel;

/**
 * Represents the menu view.
 */
public class MenuView implements ActionListener {

  private final JButton beginnerButton;
  private final JButton intermediateButton;
  private final JButton expertButton;

  private JFrame frame;

  /**
   * Creates a new MenuView.
   */
  public MenuView() {
    frame = new JFrame();
    frame.setTitle("Menu");

    JPanel buttons = new JPanel();
    buttons.setLayout(new BoxLayout(buttons, BoxLayout.Y_AXIS));
    buttons.setBorder(new EmptyBorder(0, 10, 20, 10));
    this.beginnerButton = addButton(buttons, "Beginner");
    this.intermediateButton = addButton(buttons, "Intermediate");
    this.expertButton = addButton(buttons, "Expert");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.add(buttons);
    frame.pack();
    frame.setLocationRelativeTo(null);
    frame.setVisible(true);
  }

  @Override
  public void actionPerformed(ActionEvent e) {
    frame.dispose();
    JFrame gameFrame = new JFrame("Minesweeper");
    GameBoard board = null;
    if (e.getSource() == beginnerButton) {
      System.out.println("Set gamemode to beginner");
      board = new GameBoard(9, 9, 10);
      gameFrame.setPreferredSize(new Dimension(500, 600));
    } else if (e.getSource() == intermediateButton) {
      System.out.println("Set gamemode to intermediate");
      board = new GameBoard(16, 16, 40);
      gameFrame.setPreferredSize(new Dimension(600, 700));
    } else if (e.getSource() == expertButton) {
      System.out.println("Set gamemode to expert");
      board = new GameBoard(22, 22, 90);
      gameFrame.setPreferredSize(new Dimension(750, 850));
    }
    GameModel model = new GameModel(board);
    GameView view = new GameView(model);
    new GameController(model, view);
    gameFrame.setContentPane(view);
    gameFrame.setResizable(false);
    gameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    gameFrame.pack();
    gameFrame.setLocationRelativeTo(null);
    gameFrame.setVisible(true);

  }

  /**
   * Adds buttons with a fixed style and add it to the panel
   * 
   * @param buttons - The JPanel containing all the buttons.
   * @param name    - The name to be displayed on the button.
   * @return
   */
  private JButton addButton(JPanel buttons, String name) {
    JButton button = new JButton();
    button.setText(name);
    button.setFont(new Font("Arial", Font.PLAIN, 40));
    button.addActionListener(this);
    button.setAlignmentX(Component.CENTER_ALIGNMENT);
    button.setBorder(new RoundedBorder(20));
    buttons.add(Box.createRigidArea(new Dimension(20, 20)));
    buttons.add(button);
    return button;
  }

}