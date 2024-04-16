package no.uib.inf101.minesweeper.view;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import no.uib.inf101.grid.GridCell;
import no.uib.inf101.minesweeper.model.GameBoard;
import no.uib.inf101.minesweeper.model.GameModel;

public class ClickableGrid extends JPanel {

  private GameModel model;
  private int rows = 30;
  private int cols = 30;

  public ClickableGrid(GameModel model) {
    this.model = model;
    setLayout(new GridLayout(rows, cols));
    setBorder(new EmptyBorder(10, 10, 10, 10)); // Add a 10-pixel margin to all sides
  }

  public void createButtons() {

    for (GridCell<Character> cell : model.getCellsOnBoard()) {
      
      JPanel button = new JPanel();
      button.setBorder(BorderFactory.createLineBorder(Color.BLACK)); // Add border to cells
      button.addMouseListener(new GridMouseListener(cell.pos()));
      add(button);
    }
  }
}


