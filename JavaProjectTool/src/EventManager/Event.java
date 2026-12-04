<<<<<<< HEAD
package EventManager;

public class Event 
{
	private Runnable act;
	
	public Event(Runnable act) 
	{
		this.act = act;
	}

	public void Execute() 
	{
		act.run();
		
	}
}
=======
package EventManager;

public class Event 
{
	private Runnable act;
	
	public Event(Runnable act) 
	{
		this.act = act;
	}

	public void Execute() 
	{
		act.run();
		
	}
}
>>>>>>> 3b67fd294f013a080c784c57b8558c080e6976dd
