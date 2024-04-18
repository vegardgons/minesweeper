package no.uib.inf101.minesweeper;

import no.uib.inf101.minesweeper.model.GameBoard;
import no.uib.inf101.minesweeper.model.GameModel;
import no.uib.inf101.minesweeper.view.GameMainFrame;

public class MinesweeperMain {
  public static final String WINDOW_TITLE = "INF101 Minesweeper";

  public static void main(String[] args) {
    GameBoard board = new GameBoard(4, 4, 2);
    GameModel model = new GameModel(board);
    new GameMainFrame(board, model);

  }

}
