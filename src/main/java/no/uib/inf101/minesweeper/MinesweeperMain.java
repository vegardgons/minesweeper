package no.uib.inf101.minesweeper;

import javax.swing.JFrame;

import no.uib.inf101.minesweeper.model.MinesweeperBoard;
import no.uib.inf101.minesweeper.model.MinesweeperModel;
import no.uib.inf101.minesweeper.view.MinesweeperView;

public class MinesweeperMain {
  public static final String WINDOW_TITLE = "INF101 Minesweeper";
  public static final int WINDOW_SIZE = 600;

  public static void main(String[] args) {
    MinesweeperBoard board = new MinesweeperBoard(30, 30);


    MinesweeperModel model = new MinesweeperModel(board);
    MinesweeperView view = new MinesweeperView(model);

    // The JFrame is the "root" application window.
    // We here set som properties of the main window,
    // and tell it to display our minesweeperView
    JFrame frame = new JFrame(WINDOW_TITLE);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    // Here we set which component to view in our window
    frame.setContentPane(view);

    frame.setSize(WINDOW_SIZE, WINDOW_SIZE);

    // Call these methods to actually display the window
    frame.setVisible(true);
  }

}
