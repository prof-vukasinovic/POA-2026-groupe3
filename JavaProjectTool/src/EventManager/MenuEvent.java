package EventManager;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import Menu.Menu;
import Menu.Identifiant.Identifiant;
import SceneComponent.SceneComponent;

public class MenuEvent
{
	private Menu menu;

	public MenuEvent(Menu menu)
	{
		this.menu = menu;
	}

	/*
	Identifiant
	*/
	public Runnable ShowIdentifiant()
	{
		return () -> menu.ShowIdentifiant();
	}

	public Runnable ShowProfil()
	{
			return () -> menu.ShowProfil();
	}

	public Runnable ShowAdvance()
	{
		return () -> menu.ShowAdvance();
	}

	public Runnable ShowQuizz(int level)
	{
		return () -> menu.ShowQuizz(level);
	}

	public Runnable ShowOptionsSupportMessage()
	{
		return () -> menu.profil.SetOptionsMessage(
			"Le service support n'est pas disponible. Veuillez nous contacter ulterieurement."
		);
	}

	public Runnable ShowOptionsDonationMessage()
	{
		return () -> menu.profil.SetOptionsMessage(
			"Envoyer un don a : "
		);
	}

	public Runnable Disconnect()
	{
		return () -> menu.ShowIdentifiant();
	}
	
	/*
	Identifiant
	 */
	public Runnable ValidateIdentifiant()
	{
		return () ->
		{
			Identifiant identifiant = menu.identifiant;
			String identification = identifiant.GetIdentification().trim();
			String password = identifiant.GetPassword();

			if (identification.isEmpty())
			{
				identifiant.SetErrorMessage("Veuillez saisir un identifiant.");
				return;
			}

			if (password.isEmpty())
			{
				identifiant.SetErrorMessage("Veuillez saisir un mot de passe.");
				return;
			}

			if (AccountIsValid(identification, password))
			{
				identifiant.SetErrorMessage("");
				menu.ShowAdvance(identification);
			}
			else
			{
				identifiant.SetErrorMessage("Identifiant ou mot de passe incorrect.");
			}
		};
	}

	private boolean AccountIsValid(String identification, String password)
	{
		InputStream resource = Identifiant.class.getResourceAsStream("secret.txt");
		if (resource != null)
		{
			try (BufferedReader reader = new BufferedReader(
				new InputStreamReader(resource, StandardCharsets.UTF_8)
			))
			{
				if (ReadAccounts(reader, identification, password))
					return true;
			}
			catch (IOException e)
			{
				menu.identifiant.SetErrorMessage("Impossible d'acceder au fichier des identifiants.");
				return false;
			}
		}

		Path accountFile = FindAccountFile();
		if (accountFile == null)
		{
			menu.identifiant.SetErrorMessage("Le fichier secret.txt est introuvable.");
			return false;
		}

		try (BufferedReader reader = Files.newBufferedReader(
			accountFile,
			StandardCharsets.UTF_8
		))
		{
			return ReadAccounts(reader, identification, password);
		}
		catch (IOException e)
		{
			menu.identifiant.SetErrorMessage("Impossible d'acceder au fichier des identifiants.");
			return false;
		}
	}

	private boolean ReadAccounts(BufferedReader reader, String identification, String password)
		throws IOException
	{
		String line;
		while ((line = reader.readLine()) != null)
		{
			line = line.trim();
			if (line.isEmpty())
				continue;

			String[] account = line.split("\\s+", 2);
			if (account.length != 2)
				continue;

			String savedIdentification = account[0].trim();
			String savedPassword = account[1].trim();

			if (savedIdentification.equals(identification) &&
				savedPassword.equals(password))
				return true;
		}

		return false;
	}

	private Path FindAccountFile()
	{
		Path workingDirectory = Path.of(System.getProperty("user.dir"));
		Path[] candidates =
		{
			workingDirectory.resolve("src").resolve("Menu").resolve("Identifiant").resolve("secret.txt"),
			workingDirectory.resolve("JavaProjectTool").resolve("src").resolve("Menu").resolve("Identifiant").resolve("secret.txt"),
			workingDirectory.resolve("Menu").resolve("Identifiant").resolve("secret.txt"),
			workingDirectory.resolve("secret.txt")
		};

		for (Path candidate : candidates)
		{
			if (Files.exists(candidate))
				return candidate;
		}

		return null;
	}

	/*
	Profil
	*/
	public Runnable SwitchCurrentScene(SceneComponent scene)
	{
		Runnable act = () -> 
		{
            menu.profil.ChangeCurrentScene(scene);
        };
		
		return act;
	}
	
	public Runnable SwitchPdp(boolean right) {
	    return () -> {

	        int index = menu.profil.listIm.indexOf(menu.profil.SpritePdp.im);

	        // true = droite, false = gauche
	        if (right)
	            index++;
	        else
	            index--;

	        // Boucler sur la liste
	        if (index >= menu.profil.listIm.size())
	            index = 0;

	        if (index < 0)
	            index = menu.profil.listIm.size() - 1;

	        // Changer uniquement l'image
	        menu.profil.SetProfileImage(menu.profil.listIm.get(index));

	        System.out.println(index);
	    };
	}
}
