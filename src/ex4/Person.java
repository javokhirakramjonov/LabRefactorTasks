package ex4;

public class Person {
	private final String last;

	private final String first;

	private final String middle;

	public Person(String last, String first, String middle) {
		this.last = last;
		this.first = first;
		this.middle = middle;
	}

	/** Natural order, e.g. "Jenny J Jones" (middle name omitted if absent). */
	public String displayName() {
		StringBuilder name = new StringBuilder(first);
		if (middle != null) {
			name.append(" ").append(middle);
		}
		name.append(" ").append(last);
		return name.toString();
	}

	/** Sorted order, e.g. "Jones, Jenny J" (middle name omitted if absent). */
	public String sortableName() {
		StringBuilder name = new StringBuilder();
		name.append(last).append(", ").append(first);
		if (middle != null) {
			name.append(" ").append(middle);
		}
		return name.toString();
	}
}
