package no.uib.inf101.minesweeper.view;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import no.uib.inf101.grid.Cell;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.minesweeper.model.GameBoard;
import no.uib.inf101.minesweeper.model.GameModel;

public class ClickableGrid extends JPanel {

  private GameBoard board;
  private GameModel model;

  public ClickableGrid(GameBoard board, GameModel model) {
    this.board = board;
    this.model = model;
    setLayout(new GridLayout(board.rows(), board.cols()));
    setBorder(new EmptyBorder(10, 10, 10, 10)); // Add a 10-pixel margin to all sides
    this.setFocusable(true);
    this.setPreferredSize(new Dimension(600, 600));
    createButtons();
  }

  public void createButtons() {
    for (GridCell<Cell> cell : board) {
      JPanel button = new JPanel();
      button.setBorder(BorderFactory.createLineBorder(Color.BLACK)); // Add border to cells
      button.addMouseListener(new GridMouseListener(model ,cell.pos()));
      System.out.println("Model is: " + model);
      add(button);
    }
  }
}


