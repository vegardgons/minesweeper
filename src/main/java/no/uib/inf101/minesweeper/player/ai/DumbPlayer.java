package no.uib.inf101.minesweeper.player.ai;

import no.uib.inf101.minesweeper.model.Game;
import no.uib.inf101.minesweeper.player.AbstractPlayer;

public class DumbPlayer extends AbstractPlayer {

	static int counter = 1;

	public DumbPlayer(char symbol) {
		super(symbol, "DumbPlayer " + counter++);
	}

	@Override
	public <T> T getMove(Game<T> game) {
		for (T move : game.getPossibleMoves()) {
			return move;
		}
		return null;
	}

}
