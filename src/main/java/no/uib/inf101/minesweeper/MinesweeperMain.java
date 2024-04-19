package no.uib.inf101.minesweeper;

import java.awt.BorderLayout;

import javax.swing.JFrame;

import no.uib.inf101.minesweeper.controller.GameController;
import no.uib.inf101.minesweeper.model.GameBoard;
import no.uib.inf101.minesweeper.model.GameModel;
import no.uib.inf101.minesweeper.view.GameView;

public class MinesweeperMain {
  public static void main(String[] args) {  

    GameBoard board = new GameBoard(10, 10, 1); // Assuming you have 15 mines

    // Create the game model with initial parameters
    GameModel model = new GameModel(board); // Assuming you have 15 mines

    // Create the game view, which also setups the GUI
    GameView view = new GameView(board, model);

    // Create the controller and pass it the model and view
    
    new GameController(model, view);

    JFrame frame = new JFrame("INF101 Minesweeper");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    // Here we set which component to view in our window
    frame.setContentPane(view);

    // Call these methods to actually display the window
    frame.pack();
    frame.setVisible(true);
  }
}