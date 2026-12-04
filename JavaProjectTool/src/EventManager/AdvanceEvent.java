<<<<<<< HEAD
package EventManager;

import Advancement.Advance;

public class AdvanceEvent {
	
	private Advance advance;
	
	public AdvanceEvent(Advance advance)
	{
		this.advance = advance;
	}
	
	public Runnable ChangeScore(int grind)
	{
		Runnable act = () -> 
		{
            advance.score += grind;
            advance.scoreLabel.ChangeLabel(String.valueOf(advance.score));
        };
		
		return act;
	}
}
=======
package EventManager;

import Advancement.Advance;

public class AdvanceEvent {
	
	private Advance advance;
	
	public AdvanceEvent(Advance advance)
	{
		this.advance = advance;
	}
	
	public Runnable ChangeScore(int grind)
	{
		Runnable act = () -> 
		{
            advance.score += grind;
            advance.scoreLabel.ChangeLabel(String.valueOf(advance.score));
        };
		
		return act;
	}
}
>>>>>>> 3b67fd294f013a080c784c57b8558c080e6976dd
