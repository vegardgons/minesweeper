package no.uib.inf101.minesweeper;

import javax.swing.JFrame;

import no.uib.inf101.minesweeper.controller.GameController;
import no.uib.inf101.minesweeper.model.GameBoard;
import no.uib.inf101.minesweeper.model.GameModel;
import no.uib.inf101.minesweeper.view.GameView;
import no.uib.inf101.minesweeper.view.MenuView;

public class MinesweeperMain {
  public static void main(String[] args) {

    GameBoard board = new GameBoard(10, 10, 1);
    GameModel model = new GameModel(board);
    GameView view = new GameView(board, model);
    new MenuView();
    new GameController(model, view);

    JFrame frame = new JFrame("INF101 Minesweeper");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setContentPane(view);
    frame.pack();
    frame.setVisible(true);
  }
}