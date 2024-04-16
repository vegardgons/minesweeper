package no.uib.inf101.minesweeper.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.BorderFactory;
import javax.swing.JPanel;

public class GamePanel extends JPanel {
    private final Color MINE_COLOR = Color.RED;
    private final Color NUMBER_COLOR = Color.BLACK;
    private Color defaultColor = Color.GRAY;

    private boolean isMine;
    private boolean isRevealed;
    private int adjacentMines;

    private static final long serialVersionUID = 1L;

    public GamePanel(MouseListener listener) {
        setPreferredSize(new Dimension(20, 20)); // Larger size for better visibility
        setBorder(BorderFactory.createLineBorder(Color.BLACK));
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                reveal();
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (isRevealed) {
            if (isMine) {
                g.setColor(MINE_COLOR);
                g.fillRect(0, 0, getWidth(), getHeight());
            } else if (adjacentMines > 0) {
                g.setColor(NUMBER_COLOR);
                g.drawString(Integer.toString(adjacentMines), getWidth() / 2, getHeight() / 2);
            } else {
                g.setColor(defaultColor);
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        } else {
            g.setColor(defaultColor);
            g.fillRect(0, 0, getWidth(), getHeight());
        }
    }

    public void setMine(boolean mine) {
        isMine = mine;
    }

    public void reveal() {
        if (!isRevealed) {
            isRevealed = true;
            // Additional logic can be added here for game rules when a mine is revealed
        }
    }

    public void setAdjacentMines(int mines) {
        adjacentMines = mines;
    }

    public boolean isRevealed() {
        return isRevealed;
    }
}
