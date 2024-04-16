package no.uib.inf101.minesweeper.view;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Image;

import no.uib.inf101.grid.Cell;
import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.minesweeper.model.CellState;
import no.uib.inf101.minesweeper.model.GameBoard;
import no.uib.inf101.minesweeper.model.GameModel;
import no.uib.inf101.minesweeper.model.GameObserver;

public class ClickableGrid extends JPanel implements GameObserver {

  private GameBoard board;
  private GameModel model;
  private JButton[][] buttons;

  public ClickableGrid(GameBoard board, GameModel model) {
    this.board = board;
    this.model = model;
    model.addObserver(this);
    buttons = new JButton[board.rows()][board.cols()];
    setLayout(new GridLayout(board.rows(), board.cols()));
    setBorder(new EmptyBorder(10, 10, 10, 10)); // Add a 10-pixel margin to all sides
    this.setFocusable(true);
    this.setPreferredSize(new Dimension(600, 600));
    createButtons();
  }

  public void createButtons() {

    for (GridCell<Cell> cell : board) {
      JButton button = new JButton();
      button.setBorder(BorderFactory.createLineBorder(Color.BLACK)); // Add border to cells
      button.addMouseListener(new GridMouseListener(model, cell.pos()));
      System.out.println("Model is: " + model);
      add(button);
      buttons[cell.pos().row()][cell.pos().col()] = button;
    }
  }

  // Method to display a bomb icon on a cell
  public void showBomb(CellPosition pos) {
    ImageIcon bombIcon = new ImageIcon(new ImageIcon("~/uib/inf101.Vegard.G.Gonsholt_minesweeper/resources/bomb.png")
        .getImage().getScaledInstance(30, 30, Image.SCALE_DEFAULT));
    buttons[pos.row()][pos.col()].setIcon(bombIcon);
  }

  public void showNumber(CellPosition pos, int number) {
    buttons[pos.row()][pos.col()].setText(String.valueOf(number));
    buttons[pos.row()][pos.col()].setForeground(colorByNumber(number)); // Set the text color based on the number
  }

  private Color colorByNumber(int number) {
    switch (number) {
      case 1:
        return Color.BLUE;
      case 2:
        return Color.GREEN;
      case 3:
        return Color.RED;
      case 4:
        return new Color(0x000080); // Navy
      case 5:
        return new Color(0x800080); // Purple
      default:
        return Color.BLACK;
    }
  }

  @Override
  public void updateCell(CellPosition position, CellState state, int adjacentBombs) {
    JButton button = buttons[position.row()][position.col()];
    switch (state) {
      case BOMB:
        button.setText("B");
      case REVEALED:
        if (adjacentBombs > 0) {
          button.setText(String.valueOf(adjacentBombs));
        }
        break;
      case FLAGGED:
      
        button.setText("F");
        break;
      default:
        button.setText("Empty");
        break;
    }
  }
}
