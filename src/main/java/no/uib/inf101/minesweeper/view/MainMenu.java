package no.uib.inf101.minesweeper.view;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import no.uib.inf101.minesweeper.model.GameModel;
import no.uib.inf101.minesweeper.player.GameEndedException;
import no.uib.inf101.minesweeper.player.GuiPlayer;
import no.uib.inf101.minesweeper.player.Player;
import no.uib.inf101.minesweeper.player.RestartException;
import no.uib.inf101.minesweeper.player.ai.AlphaBetaPlayer;
import no.uib.inf101.minesweeper.player.ai.DumbPlayer;
import no.uib.inf101.minesweeper.model.Game;
import no.uib.inf101.minesweeper.model.games.*;



/**
 * This class is a Game menu which lets you choose which game to play.
 *
 * @author Martin Vatshelle - martin.vatshelle@uib.no
 */
public class MainMenu implements ActionListener {

	private final JButton playButton; // Button to start new minesweeper game
	private final JFrame frame;
	public Game<?> game;
	public GameView gui;
	boolean start;

	public MainMenu() {
		// make new main window for the game
		frame = new JFrame();
		frame.setTitle("Game menu");

		// make panel for game buttons
		JPanel buttons = new JPanel();
		buttons.setLayout(new BoxLayout(buttons, BoxLayout.Y_AXIS));
		buttons.setBorder(new EmptyBorder(10, 10, 20, 10));

		// add button for starting the game
		playButton = addButton(buttons, "Start game");

		// add buttons to the window
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.add(buttons);
		frame.pack();
		frame.setVisible(true);
	}

	/**
	 * Adds buttons with a fixed style and add it to the panel
	 * 
	 * @param buttons - The JPanel containing all the buttons.
	 * @param name    - The name to be displayed on the button.
	 * @return
	 */
	JButton addButton(JPanel buttons, String name) {
		JButton button = new JButton();
		button.setText(name);
		button.setFont(new Font("Arial", Font.PLAIN, 40));
		button.addActionListener(this);
		button.setAlignmentX(Component.CENTER_ALIGNMENT);
		button.setBorder(new RoundedBorder(20)); // 10 is the radius
		buttons.add(Box.createRigidArea(new Dimension(400, 300)));
		buttons.add(button);
		return button;
	}

	// this method is inherited from ActionListener and is the method
	// that gets called when buttons are clicked.
	@Override
	public void actionPerformed(ActionEvent e) {
    /** if (game != null) {
			System.err.println("Game is in progress");
			return;
		}

		Iterable<Player> players = getPlayers();
		GameView graphics = new GameView(players);
		if (e.getSource() == playButton) {
			game = new ConnectFour(graphics, players);
		}
		if (game == null) {
			System.err.println("Button not recognized, no game created.");
		} else {
			gui = graphics;
			gui.ended = false;
			gui.wantRestart = false;
			start = true;
			graphics.display(game.getGameBoard());
		}*/
    GameView graphics = new GameView();
		if (e.getSource() == playButton) {
      System.out.println("start game");
      new GameModel(gui);
      gui = graphics;
			gui.ended = false;
			gui.wantRestart = false;
			start = true;
			graphics.display(game.getGameBoard());
    }
	}

	/**
	 * Generates a list of players based on user input
	 *
	 * @return an Iterable of 2 Players
	 */
	public static Iterable<Player> getPlayers() {
		List<Player> players = new ArrayList<>();
		// add player1
		players.add(new GuiPlayer('X'));
		// add player2
		if (promptMultiplayer()) {
			players.add(new GuiPlayer('O'));
		} else {
			// make AI
			// TODO: prompt for level of intelligence in AI player
			players.add(new AlphaBetaPlayer('O', 5));
			// players.add(new DumbPlayer('O'));
		}
		return players;
	}

	/**
	 * Helper method that prompts for multiplayer or not
	 *
	 * @return true if multiplayer is selected, false otherwise
	 */
	private static boolean promptMultiplayer() {
		String[] possibilities = { "Multiplayer", "Single Player (against AI)" };
		String s = (String) JOptionPane.showInputDialog(
				null,
				"Welcome:\n" + "Select one or two players",
				"MKGame StartUp",
				JOptionPane.PLAIN_MESSAGE,
				null,
				possibilities,
				null);

		// If a string was returned, say so.
		if ((s != null) && (s.length() > 0)) {
			System.out.println("Received " + s);
		}
		return s.equals(possibilities[0]);
	}

	/**
	 * This method runs an infinite loop checking if a button
	 * has been clicked.
	 */
	public void run() {
		while (true) {
			if (gui != null && gui.ended) {
				game = null;
				start = false;
			}

			if (gui != null && gui.wantRestart) {
				game.restart();
				gui.wantRestart = false;
				start = true;
			}

			if (start) {
				try {
					System.err.println("Starting the game");
					start = false;
					game.run();
				} catch (RestartException e) {
					System.err.println("Restarting the game");
				} catch (GameEndedException e) {
					System.err.println("Game ended");
				}
			} else {
				try {
					Thread.sleep(100);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}

		}
	}
}
