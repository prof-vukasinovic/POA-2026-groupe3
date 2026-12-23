package SceneComponent;

import java.awt.Color;
import java.awt.Font;
import java.awt.Point;

import javax.swing.JPasswordField;

@SuppressWarnings("serial")
public class PasswordArea extends JPasswordField
{
	public Point position;

	public PasswordArea(Point p, int width, int height)
	{
		this.position = p;

		setFont(new Font("Consolas", Font.PLAIN, 14));
		setBackground(Color.GRAY);
		setForeground(Color.BLACK);
		setEchoChar('*');
		setBounds(position.x, position.y, width, height);
	}

	public String GetContent()
	{
		return new String(getPassword());
	}
}
