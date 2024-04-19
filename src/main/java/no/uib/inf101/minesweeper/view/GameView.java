package no.uib.inf101.minesweeper.view;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import java.awt.FontMetrics;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.MouseListener;

import no.uib.inf101.grid.Cell;
import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.minesweeper.model.CellState;
import no.uib.inf101.minesweeper.model.GameBoard;
import no.uib.inf101.minesweeper.model.GameModel;
import no.uib.inf101.minesweeper.model.GameObserver;
import no.uib.inf101.minesweeper.model.GameState;

public class GameView extends JPanel implements GameObserver {

  private GameBoard board;
  private GameModel model;
  private ColorTheme colorTheme;
  private JButton[][] buttons;

  public GameView(GameBoard board, GameModel model) {
    this.board = board;
    this.model = model;
    this.model.addObserver(this);
    initializeUI();
  }

  private void initializeUI() {
    int rows = board.rows();
    int cols = board.cols();
    this.buttons = new JButton[rows][cols];
    setLayout(new GridLayout(rows, cols));
    setBorder(new EmptyBorder(10, 10, 10, 10));
    this.colorTheme = new DefaultColorTheme();
    this.setBackground(this.colorTheme.getBackgroundColor());
    this.setPreferredSize(new Dimension(600, 600));

    createButtons();
  }

  private void createButtons() {
    for (GridCell<Cell> cell : board) {
      JButton button = new JButton();
      this.buttons[cell.pos().row()][cell.pos().col()] = button;
      button.setBorder(BorderFactory.createLineBorder(Color.BLACK));
      button.setBackground(this.colorTheme.getGridColor());
      button.setOpaque(true);
      add(button);

    }
  }

  private ImageIcon resizeIcon(ImageIcon icon, int width, int height) {
    Image img = icon.getImage();
    Image resizedImage = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
    return new ImageIcon(resizedImage);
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
      case 6:
        return Color.DARK_GRAY;
      case 7:
        return Color.BLACK;
      case 8:
        return Color.BLACK;
      default:
        return Color.BLACK;
    }
  }

  private void setBombIcon(JButton button) {
    ImageIcon bombIcon = new ImageIcon(getClass().getResource("/bomb.png"));
    button.setIcon(resizeIcon(bombIcon, button.getWidth() - 10, button.getHeight() - 10));
  }

  @Override
  public void updateCell(CellPosition position, CellState state, int adjacentBombs) {
    JButton button = this.buttons[position.row()][position.col()];
    switch (state) {
      case TRIGGERED:
        button.setBackground(this.colorTheme.getBombColor());
        setBombIcon(button);

        break;
      case BOMB:
        button.setBackground(this.colorTheme.getCellColor());
        setBombIcon(button);

        break;
      case REVEALED:
        if (adjacentBombs > 0) {
          button.setText(Integer.toString(adjacentBombs));
          button.setForeground(colorByNumber(adjacentBombs));
          button.setBackground(this.colorTheme.getCellColor());
        } else {
          button.setBackground(this.colorTheme.getCellColor());
        }
        break;
      case FLAGGED:
        ImageIcon flagIcon = new ImageIcon(getClass().getResource("/flag.png"));
        button.setIcon(resizeIcon(flagIcon, button.getWidth() - 10, button.getHeight() - 10));
        break;
      default:
        button.setIcon(null);
    }
  }

  private void disableButtons() {
    for (JButton[] buttonRow : buttons) {
      for (JButton button : buttonRow) {
        button.setEnabled(false);
        
      }
    }
  }


  @Override
  protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    Graphics2D g2 = (Graphics2D) g;
    if (model.getGameState() == GameState.GAME_WON) {
      gameWon(g2);
    }
  }
  
  public void gameWon(Graphics2D g2) {
    int fontSize = Math.min(getWidth(), getHeight()) / 7;
    Font font = new Font("TimesRoman", Font.PLAIN, fontSize);
    g2.setFont(font);
    g2.setColor(Color.GREEN);
    FontMetrics fm = g2.getFontMetrics();
    int textWidth = fm.stringWidth("YOU WIN");
    int textHeight = fm.getHeight();
    int x = (getWidth() - textWidth) / 2;
    int y = (getHeight() - textHeight) / 2 + fm.getAscent() - 20;
    g2.drawString("YOU WIN", x, y);
  }



  public void addMouseListener(MouseListener listener) {
    for (JButton[] buttonRow : buttons) {
      for (JButton button : buttonRow) {
        button.addMouseListener(listener);
      }
    }
  }

  public CellPosition getPosFromButton(JButton button) {
    for (int row = 0; row < buttons.length; row++) {
      for (int col = 0; col < buttons[row].length; col++) {
        if (buttons[row][col] == button) {
          return new CellPosition(row, col);
        }
      }
    }
    return null;
  }

}
