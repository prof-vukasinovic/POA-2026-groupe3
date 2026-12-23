package EventManager;

import Menu.Menu;

public class MenuEvent
{
	private Menu menu;

	public MenuEvent(Menu menu)
	{
		this.menu = menu;
	}

	public Runnable ShowIdentifiant()
	{
		return () -> menu.ShowIdentifiant();
	}

	public Runnable ShowProfil()
	{
			return () -> menu.ShowProfil();
	}
}
