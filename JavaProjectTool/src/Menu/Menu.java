package Menu;

import Core.Core;
import Core.CoreScene;
import EventManager.MenuEvent;
import Menu.Identifiant.Identifiant;
import Menu.Profil.Profil;
import Menu.Advancement.Advance;
import SceneComponent.SceneComponent;

/*
 * Conteneur des écrans liés au menu.
 */
public class Menu
{
	public Core core;
	public MenuEvent eventManager;

	public SceneComponent sceneMenu;

	public Identifiant identifiant;
	public Profil profil;
	public Advance advance;

	public int HighestLevel = 1;

	public Menu(Core core)
	{
		this.core = core;
		this.eventManager = new MenuEvent(this);

		this.profil = new Profil(this);
		this.identifiant = new Identifiant(this);
		this.advance = new Advance(this);
		this.sceneMenu = this.identifiant.scene;
	}

	public void ShowIdentifiant()
	{
		this.identifiant.ResetFields();
		AfficherMenu(this.identifiant.scene);
	}

	// Appele apres une connexion reussie
	public void Connexion(String identification)
	{
		this.profil.Charger(identification);
		this.advance.Actualiser();
		ShowAdvance();
	}

	public void ShowProfil()
	{
		this.profil.Afficher();
		AfficherMenu(this.profil.currentScene);
	}

	public void ShowAdvance()
	{
		this.advance.SetName(this.profil.name);
		AfficherMenu(this.advance.scene);
	}

	public void ShowQuizz(int level)
	{
		this.core.StartQuizz(level);
	}

	private void AfficherMenu(SceneComponent scene)
	{
		this.sceneMenu = scene;
		this.core.coreScene.SetScenes(
			java.util.Arrays.asList(CoreScene.Scene.MENU)
		);
	}
}