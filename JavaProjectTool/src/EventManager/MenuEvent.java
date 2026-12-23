package EventManager;

import Menu.Menu;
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
	        menu.profil.SpritePdp.ChangeIm(menu.profil.listIm.get(index));
	        menu.profil.ButtonPdp1.ChangeIm(menu.profil.listIm.get(index));
	        menu.profil.ButtonPdp2.ChangeIm(menu.profil.listIm.get(index));

	        System.out.println(index);
	    };
	}
}
