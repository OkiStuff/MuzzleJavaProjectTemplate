package utils.color;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Palette
{
	public static List<RGBA> fromLospecHexFile(String filepath) throws IOException
	{
		List<RGBA> colors = new ArrayList<>();

		try (BufferedReader reader = new BufferedReader(new InputStreamReader(Files.newInputStream(Path.of(filepath)))))
		{
			String line;

			while ((line = reader.readLine()) != null)
			{
				int hex = Integer.parseUnsignedInt(line, 16);
				colors.add(RGBA.fromHexRGB(hex));
			}
		}

		return Collections.unmodifiableList(colors);
	}
}