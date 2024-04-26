package no.uib.inf101.minesweeper.view;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import java.awt.FontMetrics;
import java.awt.Color;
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
import no.uib.inf101.minesweeper.model.GameObserver;
import no.uib.inf101.minesweeper.model.GameState;

/**
 * Represents the view of minesweeper.
 */
public class GameView extends JPanel implements GameObserver {

  private GameBoard board;
  private ViewableGameModel model;
  private ColorTheme colorTheme;
  private JButton[][] buttons;

  /**
   * Creates a new GameView.
   * 
   * @param model the model to create the view from
   */
  public GameView(ViewableGameModel model) {
    this.model = model;
    this.board = model.getBoard();
    this.model.addObserver(this);
    initializeUI();
  }

  private void initializeUI() {
    int rows = this.board.rows();
    int cols = this.board.cols();
    this.buttons = new JButton[rows][cols];
    setLayout(new GridLayout(rows, cols));
    setBorder(new EmptyBorder(60, 10, 60, 10));
    this.colorTheme = new DefaultColorTheme();
    this.setBackground(this.colorTheme.getBackgroundColor());
    setFocusable(true);
    requestFocusInWindow();
    createButtons();
  }

  private void createButtons() {
    for (GridCell<Cell> cell : this.board) {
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

  private void setBombIcon(JButton button) {
    ImageIcon bombIcon = new ImageIcon(getClass().getResource("/bomb.png"));
    button.setIcon(resizeIcon(bombIcon, button.getWidth() - 10, button.getHeight() - 10));
  }

  private void setWrongFlagIcon(JButton button) {
    ImageIcon bombIcon = new ImageIcon(getClass().getResource("/no_bomb.png"));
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
        button.setBackground(this.colorTheme.getRevealedCellColor());
        setBombIcon(button);
        break;
      case INCORRECT_FLAG:
        button.setBackground(this.colorTheme.getRevealedCellColor());
        setWrongFlagIcon(button);
        break;
      case REVEALED:
        if (adjacentBombs > 0) {
          button.setText(Integer.toString(adjacentBombs));
          button.setForeground(this.colorTheme.getColorByNumber(adjacentBombs));
          button.setBackground(this.colorTheme.getRevealedCellColor());
          button.setFont(new Font("TimesRoman", Font.PLAIN, 30));
        } else {
          button.setBackground(this.colorTheme.getRevealedCellColor());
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

  @Override
  protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    Graphics2D g2 = (Graphics2D) g;
    bombStatus(g2);
    timer(g2);
    if (this.model.getGameState() == GameState.GAME_WON) {
      this.setBackground(this.colorTheme.getBackgroundWinColor());
      gameEnd(g2, "You won");
    }
    if (this.model.getGameState() == GameState.GAME_LOST) {
      this.setBackground(this.colorTheme.getBombColor());
      gameEnd(g2, "You lost");

    }
  }

  private void gameEnd(Graphics2D g2, String message) {
    Font font = new Font("TimesRoman", Font.BOLD, 40);
    g2.setFont(font);
    g2.setColor(Color.BLACK);
    FontMetrics fm = g2.getFontMetrics();
    int textWidth = fm.stringWidth(message);
    int x = (getWidth() - textWidth) / 2;
    g2.drawString(message, x, 50);
    playAgainText(g2);
  }

  private void bombStatus(Graphics2D g2) {
    String bombCount = String.valueOf(this.model.getBombsRemaining());
    if (this.model.getGameState() == GameState.GAME_WON) {
      bombCount = "0";
    }
    Font font = new Font("TimesRoman", Font.BOLD, 25);
    g2.setFont(font);
    g2.setColor(Color.BLACK);
    int x = getWidth() - 125;
    g2.drawString("Mines: " + bombCount, x, 50);
  }

  private void playAgainText(Graphics2D g2) {
    String playAgain = "Press R to play again";
    Font font = new Font("TimesRoman", Font.BOLD, 40);
    g2.setFont(font);
    g2.setColor(Color.BLACK);
    FontMetrics fm = g2.getFontMetrics();
    int textWidth = fm.stringWidth(playAgain);
    int x = (getWidth() - textWidth) / 2;
    int y = getHeight() - 20;
    g2.drawString(playAgain, x, y);
  }

  private void timer(Graphics2D g2) {
    String timerCount = String.valueOf(this.model.getTimer());
    Font font = new Font("TimesRoman", Font.BOLD, 25);
    g2.setFont(font);
    g2.setColor(Color.BLACK);
    g2.drawString("Time: " + timerCount, 15, 50);
  }

  @Override
  public void addMouseListener(MouseListener listener) {
    for (JButton[] buttonRow : this.buttons) {
      for (JButton button : buttonRow) {
        button.addMouseListener(listener);
      }
    }
  }

  /**
   * Get the position of a button in the grid.
   * 
   * @param button the button to get the position of.
   * @return the position of the button in the grid.
   */
  public CellPosition getPosFromButton(JButton button) {
    for (int row = 0; row < this.buttons.length; row++) {
      for (int col = 0; col < this.buttons[row].length; col++) {
        if (this.buttons[row][col] == button) {
          return new CellPosition(row, col);
        }
      }
    }
    return null;
  }

}
