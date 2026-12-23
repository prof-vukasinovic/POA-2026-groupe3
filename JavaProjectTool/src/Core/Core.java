package Core;

import java.util.ArrayList;
import java.util.Arrays;

import Compilateur.Compilateur;
import Input.Input;
import Menu.Menu;
import Menu.Advancement.Advance;
import Setting.InputConst;

/*
 * Corp du jeu
 */
public class Core 
{
	
	private Input input;
	
	public int currentLvl;
	public int topLvl;
	
	public Advance advance;
	public Menu menu;
	public Compilateur compilateur;
	
	public CoreScene coreScene;
	
	public Core(Input input) 
	{
		this.input = input;
		
		currentLvl = 1;
		topLvl = Math.max(currentLvl, topLvl);
		
		advance = new Advance(this);
		menu = new Menu(this);
		compilateur = new Compilateur(this);
		
		coreScene = new CoreScene(this);
		coreScene.SetScenes(
				Arrays.asList(
						CoreScene.Scene.MENU
					)
			);
	}
	
	// Boucle de mise a jour
	public void Update() 
	{
		
		if(input.mouse.click(InputConst.LEFT_CLICK))
			System.out.println("click gauche");
		if(input.mouse.click(InputConst.RIGHT_CLICK))
			System.out.println("click droit");
		if(input.mouse.click(InputConst.WHEEL_CLICK))
			System.out.println("click molette");
		if(input.keys.pressed(InputConst.ENTER))
			System.out.println("entré");
	}
}
