package Menu;

import Advancement.Advance;
import Core.Core;
import Menu.Login.Login;
import Menu.Profil.Profil;
import SceneComponent.SceneComponent;

/*
 * Conteneur des écrans liés au menu.
 * Login et Profil sont gérés par cette même classe.
 */
public class Menu
{
	private Core core;
	
	public SceneComponent sceneMenu;
	
	public Login login;
	public Profil profil;
	public Advance advance;
	
	public Menu(Core core)
	{
		this.core = core;
		this.login = new Login(this);
		this.profil = new Profil(core, "Moi", this);
		
	}
	
}
