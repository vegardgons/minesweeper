package no.uib.inf101.minesweeper;

import java.awt.Menu;

import javax.swing.JFrame;

import no.uib.inf101.minesweeper.controller.GameController;
import no.uib.inf101.minesweeper.model.GameBoard;
import no.uib.inf101.minesweeper.model.GameModel;
import no.uib.inf101.minesweeper.view.GameView;
import no.uib.inf101.minesweeper.view.MenuView;

public class MinesweeperMain {
  public static void main(String[] args) {

    new MenuView();
  }
}