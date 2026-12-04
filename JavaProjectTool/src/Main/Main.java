<<<<<<< HEAD
package Main;

import Core.Core;
import Input.Input;
import Renderer.Renderer;

public class Main 
{
	public static void main(String[] args) 
	{
		
		Input input = new Input();
		
		// Initialisation
		Core core = new Core(input);
		Renderer renderer = new Renderer(core);
		Loop loop = new Loop(core, renderer);
		
		// Create Frame
		Frame frame = new Frame(input);
		frame.add(renderer);
		frame.Visible();
		
		// Start
		loop.StartLoop();
	}
}
=======
package Main;

import Core.Core;
import Input.Input;
import Renderer.Renderer;

public class Main 
{
	public static void main(String[] args) 
	{
		
		Input input = new Input();
		
		// Initialisation
		Core core = new Core(input);
		Renderer renderer = new Renderer(core);
		Loop loop = new Loop(core, renderer);
		
		// Create Frame
		Frame frame = new Frame(input);
		frame.add(renderer);
		frame.Visible();
		
		// Start
		loop.StartLoop();
	}
}
>>>>>>> 3b67fd294f013a080c784c57b8558c080e6976dd
