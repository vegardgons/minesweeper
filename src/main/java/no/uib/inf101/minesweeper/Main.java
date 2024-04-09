package no.uib.inf101.minesweeper;

import javax.swing.JFrame;

public class Main {

  public static final String WINDOW_TITLE = "INF101 Minesweeper";

  public static void main(String[] args) {
    // Creates a tetris board with 20 rows and 10 columns
    MsBoard board = new MsBoard(20, 10);

    // Creates a factory for creating random Tetrominos
    TetrominoFactory tFactory = new RandomTetrominoFactory();

    // Creates a model with the board and factory
    MsModel model = new MsModel(board, tFactory);

    // Creates a viewable model
    MsView view = new MsView(model);
    
    // Creates a controller with the model and view
    new MsController(model, view);

    // The JFrame is the "root" application window.
    // We here set som properties of the main window,
    // and tell it to display our MsView
    JFrame frame = new JFrame(WINDOW_TITLE);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    // Here we set which component to view in our window
    frame.setContentPane(view);

    // Call these methods to actually display the window
    frame.pack();
    frame.setVisible(true);
  }
}
