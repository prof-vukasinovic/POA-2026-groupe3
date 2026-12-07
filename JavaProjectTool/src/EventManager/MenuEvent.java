package EventManager;

import Menu.Menu;

public class MenuEvent
{
	private Menu menu;

	public MenuEvent(Menu menu)
	{
		this.menu = menu;
	}

	public Runnable ShowLogin()
	{
		return null;
		//	return () -> menu.ShowLogin();
	}

	public Runnable ShowProfil()
	{
		return null;
		//	return () -> menu.ShowProfil();
	}
}
