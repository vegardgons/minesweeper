package no.uib.inf101.minesweeper.view;

import no.uib.inf101.minesweeper.model.GameBoard;
import no.uib.inf101.minesweeper.model.GameModel;

import java.awt.BorderLayout;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JFrame;

public class GameMainFrame extends JFrame {

  private GameModel model;
  private GameView gameView;
  private JPanel sidebarPanel; // Panel for sidebar buttons and information
  private JButton playAgainButton;

  public GameMainFrame(GameBoard board, GameModel model) {
    super("INF101 Minesweeper");
    this.model = model;
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setSize(700, 600); // Adjust the size to fit the sidebar
    // Layout setup
    setLayout(new BorderLayout());

    // Game grid setup
    this.gameView = new GameView(board, this.model); // Assuming GameView initialization
    add(this.gameView, BorderLayout.CENTER);

    // Sidebar setup
    setupSidebar();

    // Make the window visible
    setVisible(true);
  }

  private void setupSidebar() {
    this.sidebarPanel = new JPanel();
    this.sidebarPanel.setLayout(new BoxLayout(this.sidebarPanel, BoxLayout.PAGE_AXIS)); // Vertical stack
    // sidebarPanel.setBorder(new EmptyBorder(10, 10, 10, 10)); // Padding around
    // the panel

    // Play Again button
    this.playAgainButton = new JButton("Play Again");
    this.playAgainButton.addActionListener(e -> {
      System.out.println("clicked play");
      this.model.newGame();
    }); // Assuming resetGame is a method in GameModel
    this.sidebarPanel.add(this.playAgainButton);

    // Additional sidebar elements could be added here

    // Adding the sidebar to the main frame
    add(this.sidebarPanel, BorderLayout.EAST); // Place sidebar on the right
  }
}