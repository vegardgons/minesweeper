package no.uib.inf101.minesweeper.view;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Image;

import no.uib.inf101.grid.Cell;
import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.minesweeper.controller.GameController;
import no.uib.inf101.minesweeper.model.CellState;
import no.uib.inf101.minesweeper.model.GameBoard;
import no.uib.inf101.minesweeper.model.GameModel;
import no.uib.inf101.minesweeper.model.GameObserver;

public class GameView extends JPanel implements GameObserver {

  private GameBoard board;
  private GameModel model;
  private ColorTheme colorTheme;
  private JButton[][] buttons;
  private JPanel overlayPanel;
  private JLabel messageLabel;
  private JButton playAgainButton;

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
    this.setFocusable(true);
    this.setPreferredSize(new Dimension(600, 600));
    createButtons();
} 

  private void createButtons() {
    for (GridCell<Cell> cell : board) {
      JButton button = new JButton();
      button.setBorder(BorderFactory.createLineBorder(Color.BLACK));
      button.setBackground(this.colorTheme.getGridColor());
      button.setOpaque(true);
      button.addMouseListener(new GameController(model, cell.pos()));
      add(button);
      this.buttons[cell.pos().row()][cell.pos().col()] = button;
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

  private void setupOverlay() {
        overlayPanel = new JPanel();
        overlayPanel.setLayout(new BoxLayout(overlayPanel, BoxLayout.Y_AXIS));
        overlayPanel.setOpaque(false);

        messageLabel = new JLabel("", SwingConstants.CENTER);
        messageLabel.setForeground(Color.WHITE);

        playAgainButton = new JButton("Play Again");
        playAgainButton.addActionListener(e -> model.newGame());

        overlayPanel.add(messageLabel);
        overlayPanel.add(playAgainButton);
        overlayPanel.setVisible(false);

        add(overlayPanel); // Add the overlay panel on top of the grid
    }

    private void disableButtons() {
      for (JButton[] buttonRow : buttons) {
          for (JButton button : buttonRow) {
              button.setEnabled(false);
          }
      }
  }

  @Override
  public void drawGameWon() {
    overlayPanel.setVisible(true);
    messageLabel.setText("You won!");
    disableButtons();
  }

  @Override
  public void drawGameOver() {
    overlayPanel.setVisible(true);
    messageLabel.setText("Game over!");
    disableButtons();
  }

  
}
