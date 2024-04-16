package no.uib.inf101.minesweeper;

import javax.swing.JFrame;

import no.uib.inf101.minesweeper.model.GameBoard;
import no.uib.inf101.minesweeper.model.GameModel;
import no.uib.inf101.minesweeper.view.ClickableGrid;

import no.uib.inf101.minesweeper.view.MainMenu;
import no.uib.inf101.minesweeper.view.GameView;
import no.uib.inf101.minesweeper.view.ViewableGameModel;

public class MinesweeperMain {
  public static final String WINDOW_TITLE = "INF101 Minesweeper";
  public static final int WINDOW_SIZE = 600;

  public static void main(String[] args) {
    GameBoard board = new GameBoard(30, 30);
    GameModel model = new GameModel(board);
    ClickableGrid grid = new ClickableGrid(model);
    grid.createButtons();
    
    //GameView view = new GameView(grid);

    // The JFrame is the "root" application window.
    // We here set som properties of the main window,
    // and tell it to display our minesweeperView
    JFrame frame = new JFrame(WINDOW_TITLE);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    // Here we set which component to view in our window
    frame.setContentPane(grid);

    frame.setSize(WINDOW_SIZE, WINDOW_SIZE);

    // Call these methods to actually display the window
    frame.setVisible(true);
  }

}
