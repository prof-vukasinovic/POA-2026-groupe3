package EventManager;

import Menu.Menu;
import Menu.Identifiant.Identifiant;
import SceneComponent.SceneComponent;
import SaveData.Sauvegarde;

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

	public Runnable SaveAndShowAdvance()
	{
		return () ->
		{
			menu.profil.Enregistrer();
			menu.ShowAdvance();
		};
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
		return () ->
		{
			menu.profil.Enregistrer();
			menu.ShowIdentifiant();
		};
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

			if (Sauvegarde.Connecter(identification, password))
			{
				identifiant.SetErrorMessage("");
				menu.Connexion(identification);
			}
			else
			{
				identifiant.SetErrorMessage("Identifiant ou mot de passe incorrect.");
			}
		};
	}

	/*
	Creation de compte
	*/
	public Runnable AfficherCreation()
	{
		return () -> menu.identifiant.AfficherCreation();
	}

	public Runnable CreerCompte()
	{
		return () ->
		{
			Identifiant identifiant = menu.identifiant;
			String identification = identifiant.GetNouvelIdentifiant();
			String password = identifiant.GetNouveauPassword();

			if (!identification.matches("[A-Za-z0-9_-]+"))
			{
				identifiant.SetCreationErrorMessage("Identifiant : lettres, chiffres, _ ou - uniquement.");
				return;
			}

			if (password.isEmpty())
			{
				identifiant.SetCreationErrorMessage("Veuillez saisir un mot de passe.");
				return;
			}

			if (!password.equals(identifiant.GetConfirmationPassword()))
			{
				identifiant.SetCreationErrorMessage("Les mots de passe sont differents.");
				return;
			}

			if (!Sauvegarde.CreerCompte(identification, password))
			{
				identifiant.SetCreationErrorMessage("Cet identifiant existe deja.");
				return;
			}

			Sauvegarde.Connecter(identification, password);
			menu.Connexion(identification);
		};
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
	        menu.profil.Enregistrer();
	    };
	}
}