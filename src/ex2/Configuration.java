package ex2;

import java.util.*;

public class Configuration {
	public int interval;

	public int duration;

	public int departure;

	public void load(Properties props) throws ConfigurationException {
		interval = readPositiveInt(props, "interval", "monitor interval", "monitor interval > 0");

		duration = readPositiveInt(props, "duration", "duration", "duration > 0");
		requireMultipleOf(duration, interval, "duration % interval");

		departure = readPositiveInt(props, "departure", "departure offset", "departure > 0");
		requireMultipleOf(departure, interval, "departure % interval");
	}

	private int readPositiveInt(Properties props, String key,
			String missingMessage, String positiveMessage)
			throws ConfigurationException {
		String valueString = props.getProperty(key);
		if (valueString == null) {
			throw new ConfigurationException(missingMessage);
		}
		int value = Integer.parseInt(valueString);
		if (value <= 0) {
			throw new ConfigurationException(positiveMessage);
		}
		return value;
	}

	private void requireMultipleOf(int value, int interval, String message)
			throws ConfigurationException {
		if ((value % interval) != 0) {
			throw new ConfigurationException(message);
		}
	}
}
