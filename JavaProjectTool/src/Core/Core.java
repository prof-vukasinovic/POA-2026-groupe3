package Core;

import java.util.Arrays;

import Compilateur.Compilateur;
import Input.Input;
import Menu.Menu;
import Quizz.Quizz;
import Setting.InputConst;

/*
 * Corp du jeu
 */
public class Core implements Quizz.Callbacks
{
	
	private Input input;
	
	public Menu menu;
	public Compilateur compilateur;
	public Quizz quizz;
	
	public CoreScene coreScene;
	
	public Core(Input input) 
	{
		this.input = input;
		
		menu = new Menu(this);
		quizz = new Quizz(this);
		compilateur = new Compilateur(this);
		
		coreScene = new CoreScene(this);
		coreScene.SetScenes(
				Arrays.asList(
						CoreScene.Scene.MENU
					)
			);
	}

	public void StartQuizz(int level)
	{
			quizz.StartLevel(level);
			coreScene.SetScenes(Arrays.asList(CoreScene.Scene.QUIZZ));
	}

	@Override
	public void OnQuizFinished()
	{
			menu.ShowAdvance();
	}

	@Override
	public void OnLevelCompleted(int level)
	{
			menu.advance.UnlockNextLevel(level);
	}
	
	// Boucle de mise a jour
	public void Update() 
	{
		
	}
}
