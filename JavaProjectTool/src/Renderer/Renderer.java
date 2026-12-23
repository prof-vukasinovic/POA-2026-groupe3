package Renderer;

import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;
import Core.Core;
import SceneComponent.*;

/*
 * Zone pour dessiner le Panel de la situation Core
 */


@SuppressWarnings("serial")
public class Renderer extends JPanel
{
	
	private Core core;
	
	private Draw draw;
	
	public Renderer(Core core) 
	{
		this.core = core;
		draw = new Draw();
		
		this.setLayout(null);
	}
	
	
	
	@Override
	public void paintComponent(Graphics g)
	{
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        
        /*
         * Zone pour dessiner
         */
        CleanComponent(g2);
        
        for (SceneComponent scene : core.coreScene.GetScenes())
        {
            DrawScene(g2, scene);
        }
        
    }
	
	/*
	 * Clean
	 */
	private void CleanComponent(Graphics2D g2) 
	{
		for(Component c : this.getComponents().clone())
		{
			boolean componentIsActive = false;
			for (SceneComponent scene : core.coreScene.GetScenes())
			{
				if (ComponentInScene(c, scene))
				{
					componentIsActive = true;
					break;
				}
			}
			
			if (!componentIsActive)
				this.remove(c);
		}
	}
	
	private boolean ComponentInScene(Component c, SceneComponent scene)
	{
		for(Button b : scene.button)
		{
			if(c == b)
				return true;
		}
		for(Label l : scene.label)
		{
			if(c == l)
				return true;
		}
		for(TextArea t : scene.text)
		{
			if(c == t)
				return true;
		}
		for(PasswordArea p : scene.password)
		{
			if(c == p)
				return true;
		}
		
		return false;
	}
	
	/*
	 * SceneComponent
	 */
	private void DrawScene(Graphics2D g2, SceneComponent scene)
	{
		for(Sprite s : scene.sprite)
		{
			draw.DrawSprite(g2, s);
		}
		for(Button b : scene.button)
		{
			if (b.getParent() != this)
				AddComponent(b);
				
				
			draw.DrawButton(g2, b);
		}
		for(Label l : scene.label)
		{
			if (l.getParent() != this)
				AddComponent(l);
				
				
			draw.DrawLabel(g2, l);
		}
		for(TextArea t : scene.text)
		{
			if (t.getParent() != this)
				AddComponent(t);
			
			draw.DrawText(g2, t);
		}
		for(PasswordArea p : scene.password)
		{
			if (p.getParent() != this)
				AddComponent(p);
		}
	}

	/*
	 * Ajout d'un composant Swing au panneau.
	 */
	private void AddComponent(Component component)
	{
		this.add(component);
		this.setComponentZOrder(component, 0);
	}
}