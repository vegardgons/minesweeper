package no.uib.inf101.minesweeper.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import no.uib.inf101.minesweeper.model.GameBoard;
import no.uib.inf101.minesweeper.model.GameModel;

import java.awt.*;

public class GameMainFrame extends JFrame {

  private GameBoard board;
  private GameModel model;
  private GameView gameView;
  private JPanel sidebarPanel; // Panel for sidebar buttons and information
  private JButton playAgainButton;

  public GameMainFrame(GameBoard board, GameModel model) {
        super("INF101 Minesweeper");
        this.board = board;
        this.model = model;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 600);  // Adjust the size to fit the sidebar
        // Layout setup
        setLayout(new BorderLayout());

        // Game grid setup
        gameView = new GameView(board, model);  // Assuming GameView initialization
        add(gameView, BorderLayout.CENTER);

        // Sidebar setup
        setupSidebar();

        // Make the window visible
        setVisible(true);
    }

  private void setupSidebar() {
    sidebarPanel = new JPanel();
    sidebarPanel.setLayout(new BoxLayout(sidebarPanel, BoxLayout.PAGE_AXIS)); // Vertical stack
    //sidebarPanel.setBorder(new EmptyBorder(10, 10, 10, 10)); // Padding around the panel

    // Play Again button
    playAgainButton = new JButton("Play Again");
    playAgainButton.addActionListener(e -> {System.out.println("clicked play");model.newGame();}); // Assuming resetGame is a method in GameModel
    sidebarPanel.add(playAgainButton);

    // Additional sidebar elements could be added here

    // Adding the sidebar to the main frame
    add(sidebarPanel, BorderLayout.EAST); // Place sidebar on the right
  }
}