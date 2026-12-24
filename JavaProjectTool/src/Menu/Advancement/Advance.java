package Menu.Advancement;

import java.awt.Font;
import java.awt.Point;
import java.awt.image.BufferedImage;

import Menu.Menu;
import SceneComponent.*;

public class Advance
{
	private Menu menu;
	public SceneComponent scene;
	private Label profileNameLabel;
	private Button profileButton;

	public int HighestLevel = 5;

	public Advance(Menu menu)
	{
		this.menu = menu;
		this.scene = new SceneComponent();
		SetScene();
	}

	private void SetScene()
	{
		scene.label.add(new Label(
			new Point(30, 30),
			"Niveaux",
			new Font("Arial", Font.BOLD, 30)
		));

		for (int level = 1; level <= 10; level++)
		{
			Button levelButton = new Button(
				new Point(30, 80 + (level - 1) * 70),
				200,
				50,
				"Niveau " + level
			);
			levelButton.setEnabled(level <= HighestLevel);
			scene.button.add(levelButton);
		}

		profileButton = new Button(
			new Point(1700, 50),
			200,
			200,
			menu.profil.GetProfileImage()
		);
		profileButton.AddEvent(menu.eventManager.ShowProfil());
		scene.button.add(profileButton);

		profileNameLabel = new Label(
			new Point(1710, 260),
			menu.profil.name,
			new Font("Arial", Font.BOLD, 20)
		);
		scene.label.add(profileNameLabel);
	}

	public void SetName(String name)
	{
		profileNameLabel.ChangeLabel(name);
	}

	public void SetProfileImage(BufferedImage image)
	{
		if (image != null)
			profileButton.ChangeIm(image);
	}
}
