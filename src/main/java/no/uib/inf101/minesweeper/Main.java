package no.uib.inf101.minesweeper;

import javax.swing.JFrame;

import no.uib.inf101.minesweeper.view.MainMenu;

public class Main {

  public static final String WINDOW_TITLE = "INF101 Minesweeper";

  public static void main(String[] args) {
    MainMenu menu = new MainMenu();
    menu.run();
  }
}
