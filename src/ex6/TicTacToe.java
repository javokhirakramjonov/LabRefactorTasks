package ex6;

public class TicTacToe {
	private static final int BOARD_SIZE = 9;

	private static final char EMPTY = '-';

	private static final int[][] WINNING_LINES = {
			{ 0, 1, 2 }, { 3, 4, 5 }, { 6, 7, 8 }, // rows
			{ 0, 3, 6 }, { 1, 4, 7 }, { 2, 5, 8 }, // columns
			{ 0, 4, 8 }, { 2, 4, 6 }, // diagonals
	};

	private final String board;

	public TicTacToe(String s) {
		this.board = s;
	}

	public TicTacToe(String s, int position, char player) {
		StringBuilder next = new StringBuilder(s);
		next.setCharAt(position, player);
		this.board = next.toString();
	}

	public int suggestMove(char player) {
		for (int i = 0; i < BOARD_SIZE; i++) {
			if (board.charAt(i) == EMPTY) {
				TicTacToe game = makeMove(i, player);
				if (game.winner() == player)
					return i;
			}
		}

		for (int i = 0; i < BOARD_SIZE; i++) {
			if (board.charAt(i) == EMPTY)
				return i;
		}

		return -1;
	}

	public TicTacToe makeMove(int i, char player) {
		return new TicTacToe(board, i, player);
	}

	public char winner() {
		for (int[] line : WINNING_LINES) {
			char w = lineWinner(line[0], line[1], line[2]);
			if (w != EMPTY)
				return w;
		}
		return EMPTY;
	}

	private char lineWinner(int a, int b, int c) {
		char first = board.charAt(a);
		if (first != EMPTY && board.charAt(b) == first && board.charAt(c) == first)
			return first;
		return EMPTY;
	}
}
