package SaveData;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/*
 * Comptes enregistres dans <projet>/data/secret.txt
 * Format : identifiant.cle=valeur
 */
public class Sauvegarde
{
	private static final Path FICHIER =
		Path.of("data", "secret.txt").toAbsolutePath();
	private static final Properties comptes = new Properties();
	private static String identifiant = "";

	static
	{
		Charger();
	}

	private static void Charger()
	{
		if (!Files.exists(FICHIER))
		{
			// Premier lancement : compte par defaut
			comptes.setProperty("admin.password", "admin");
			Enregistrer();
			return;
		}

		try (Reader reader = Files.newBufferedReader(FICHIER, StandardCharsets.UTF_8))
		{
			comptes.load(reader);
		}
		catch (IOException e)
		{
			System.err.println("Lecture impossible : " + e);
		}
	}

	private static void Enregistrer()
	{
		try
		{
			Files.createDirectories(FICHIER.getParent());
			try (Writer writer = Files.newBufferedWriter(FICHIER, StandardCharsets.UTF_8))
			{
				comptes.store(writer, "Comptes du quizz");
			}
		}
		catch (IOException e)
		{
			System.err.println("Enregistrement impossible : " + e);
		}
	}

	public static boolean Connecter(String id, String password)
	{
		if (!password.equals(comptes.getProperty(id + ".password")))
			return false;

		identifiant = id;
		return true;
	}

	public static boolean CreerCompte(String id, String password)
	{
		if (comptes.containsKey(id + ".password"))
			return false;

		comptes.setProperty(id + ".password", password);
		Enregistrer();
		return true;
	}

	public static String Lire(String cle, String defaut)
	{
		return comptes.getProperty(identifiant + "." + cle, defaut);
	}

	public static int LireNombre(String cle, int defaut)
	{
		try
		{
			return Integer.parseInt(Lire(cle, String.valueOf(defaut)));
		}
		catch (NumberFormatException e)
		{
			return defaut;
		}
	}

	public static void Ecrire(String cle, Object valeur)
	{
		if (identifiant.isEmpty())
			return;

		comptes.setProperty(identifiant + "." + cle, String.valueOf(valeur));
		Enregistrer();
	}
}