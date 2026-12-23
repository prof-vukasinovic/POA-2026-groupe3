package Menu;

import Advancement.Advance;
import Core.Core;
import Menu.Identifiant.Identifiant;
import Menu.Profil.Profil;
import SceneComponent.SceneComponent;

/*
 * Conteneur des écrans liés au menu.
 * Identifiant et Profil sont gérés par cette même classe.
 */
public class Menu
{
	private Core core;
	
	public SceneComponent sceneMenu;
	
	public Identifiant identifiant;
	public Profil profil;
	public Advance advance;
	
	public Menu(Core core)
	{
		this.core = core;
		this.profil = new Profil(core, "Moi", this);
		this.identifiant = new Identifiant(this);
		this.sceneMenu = this.identifiant.scene;
		
	}

	public void ShowIdentifiant()
	{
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
	
}
