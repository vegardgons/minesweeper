package no.uib.inf101.minesweeper;

import no.uib.inf101.minesweeper.model.GameBoard;
import no.uib.inf101.minesweeper.model.GameModel;
import no.uib.inf101.minesweeper.view.GameMainFrame;

public class MinesweeperMain {
  public static void main(String[] args) {
    GameBoard board = new GameBoard(16, 16, 25);
    GameModel model = new GameModel(board);
    new GameMainFrame(board, model);
  }

}
