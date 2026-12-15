package ex1;

public class Matcher {
	public Matcher() {
	}

	public boolean match(int[] expected, int[] actual, int clipLimit, int delta) {

		// Check for length differences
		if (actual.length != expected.length)
			return false;

		// Check that each entry is within expected +/- delta, treating
		// "too-large" actual values as clipped WITHOUT modifying the
		// caller's array.
		for (int i = 0; i < actual.length; i++) {
			int clipped = Math.min(actual[i], clipLimit);
			if (Math.abs(expected[i] - clipped) > delta)
				return false;
		}

		return true;
	}
}