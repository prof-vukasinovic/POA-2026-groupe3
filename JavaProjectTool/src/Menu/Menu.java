package Menu;

import Core.Core;
import EventManager.MenuEvent;
import Menu.Identifiant.Identifiant;
import Menu.Profil.Profil;
import Menu.Advancement.Advance;
import SceneComponent.SceneComponent;

/*
 * Conteneur des écrans liés au menu.
 * Identifiant et Profil sont gérés par cette même classe.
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
		this.sceneMenu = this.identifiant.scene;
	}

	public void ShowProfil()
	{
		this.profil.SetName(this.identifiant.GetIdentification());
		this.sceneMenu = this.profil.currentScene;
	}

	public void ShowProfil(String name)
	{
		this.profil.SetName(name);
		this.sceneMenu = this.profil.currentScene;
	}

	public void ShowAdvance()
	{
		this.advance.SetName(this.identifiant.GetIdentification());
		this.sceneMenu = this.advance.scene;
	}

	public void ShowAdvance(String name)
	{
		this.profil.SetName(name);
		this.advance.SetName(name);
		this.sceneMenu = this.advance.scene;
	}
	
}
