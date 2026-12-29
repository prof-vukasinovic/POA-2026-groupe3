package SaveData;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class IdentificationValidator
{
	public static boolean Validate(String identification, String password)
	{
		if (identification == null || password == null)
			return false;

		try (BufferedReader reader = OpenSecretFile())
		{
			if (reader == null)
				return false;

			String line;
			while ((line = reader.readLine()) != null)
			{
				line = line.trim();
				if (line.isEmpty())
					continue;

				String[] account = line.split("\\s+", 6);
				if (account.length == 6 &&
					account[0].equals(identification) &&
					account[1].equals(password))
				{
					LoadData.Load(account);
					return true;
				}
				
				System.out.println(account[0] + account[0] + "\n" + identification + password);	
			}
		}
		catch (IOException e)
		{
			return false;
		}

		return false;
	}

	private static BufferedReader OpenSecretFile()
	{
		InputStream resource = IdentificationValidator.class.getResourceAsStream(
			"/SaveData/secret.txt");
		if (resource != null)
		{
			return new BufferedReader(
				new InputStreamReader(resource, StandardCharsets.UTF_8));
		}

		Path workingDirectory = Path.of(System.getProperty("user.dir")).toAbsolutePath();
		Path[] candidates =
		{
			workingDirectory.resolve("src").resolve("SaveData").resolve("secret.txt"),
			workingDirectory.resolve("JavaProjectTool").resolve("src").resolve("SaveData").resolve("secret.txt"),
			workingDirectory.resolve("SaveData").resolve("secret.txt"),
			workingDirectory.resolve("secret.txt")
		};

		for (Path candidate : candidates)
		{
			if (Files.isRegularFile(candidate))
			{
				try
				{
					return Files.newBufferedReader(candidate, StandardCharsets.UTF_8);
				}
				catch (IOException e)
				{
					return null;
				}
			}
		}

		return null;
	}
}
