package ex5;

import org.junit.Test;

import java.io.IOException;
import java.io.StringWriter;

import static org.junit.Assert.assertEquals;

public class CsvWriterTest {

	@Test
	public void testWriter() throws IOException {
		String[][] lines = new String[][] {
				new String[] {},
				new String[] { "only one field" },
				new String[] { "two", "fields" },
				new String[] { "", "contents", "several words included" },
				new String[] { ",", "embedded , commas, included",
						"trailing comma," },
				new String[] { "\"", "embedded \" quotes",
						"multiple \"\"\" quotes\"\"" },
				new String[] { "mixed commas, and \"quotes\"", "simple field" } };

		StringWriter out = new StringWriter();
		new CsvWriter(out).write(lines);

		String expected = ""
				+ "\n"
				+ "only one field\n"
				+ "two,fields\n"
				+ ",contents,several words included\n"
				+ "\",\",\"embedded , commas, included\",\"trailing comma,\"\n"
				+ "\"\"\"\",\"embedded \"\" quotes\",\"multiple \"\"\"\"\"\" quotes\"\"\"\"\"\n"
				+ "\"mixed commas, and \"\"quotes\"\"\",simple field\n";

		assertEquals(expected, out.toString());
	}
}
