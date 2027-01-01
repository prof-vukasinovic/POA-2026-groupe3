package Core;

import java.util.ArrayList;
import java.util.List;

import Quizz.Quizz;
import SceneComponent.SceneComponent;

/*
 * Liste des scènes qui doivent être affichées dans le Core.
 */
public class CoreScene
{
	
	public enum Scene
	{
		MENU,
		QUIZZ,
		COMPILATEUR
	}
	
	private Core core;
	public ArrayList<Scene> activeScenes;

	public CoreScene(Core core)
	{
		this.core = core;
		this.activeScenes = new ArrayList<Scene>();
	}

	public void SetScenes(List<Scene> list)
	{
		activeScenes.clear();
		for (Scene scene : list)
		{
			if (scene != null)
				activeScenes.add(scene);
		}
	}

	public void AddScene(Scene scene)
	{
		if (scene != null)
			activeScenes.add(scene);
	}

	public void RemoveScene(Scene scene)
	{
		activeScenes.remove(scene);
	}
	
	public List<SceneComponent> GetScenes()
	{
		List<SceneComponent> scene = new ArrayList<SceneComponent>();
		for(Scene s : activeScenes) {
			switch(s)
			{
				case MENU:
					scene.add(core.menu.sceneMenu);
					break;

				case QUIZZ:
					scene.add(core.quizz.scene);
					break;
					
				case COMPILATEUR:
					scene.add(core.compilateur.scene);
					break;
					
					
				default : 
					System.out.println("CoreScene => GetScene() : Scene no found");
					break;
			}
		}
		
		return scene;
	}
	
}
