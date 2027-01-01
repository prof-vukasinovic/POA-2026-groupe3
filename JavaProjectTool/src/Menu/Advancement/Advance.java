package Menu.Advancement;

import java.awt.Font;
import java.awt.Point;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import Menu.Menu;
import SaveData.Sauvegarde;
import SceneComponent.*;

public class Advance
{
	private Menu menu;
	public SceneComponent scene;
	private Label profileNameLabel;
	private Button profileButton;
	private ArrayList<Button> levelButtons;

	public Advance(Menu menu)
	{
		this.menu = menu;
		this.scene = new SceneComponent();
		SetScene();
	}

	private void SetScene()
	{
		levelButtons = new ArrayList<Button>();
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
			levelButton.setEnabled(level <= menu.HighestLevel);
			levelButton.AddEvent(menu.eventManager.ShowQuizz(level));
			scene.button.add(levelButton);
			levelButtons.add(levelButton);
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

	public void UnlockNextLevel(int completedLevel)
	{
		int nextLevel = completedLevel + 1;
		if (nextLevel > 10)
			return;

		if (nextLevel > menu.HighestLevel)
		{
			menu.HighestLevel = nextLevel;
			Sauvegarde.Ecrire("niveau", nextLevel);
		}

		Actualiser();
	}

	// Active les boutons jusqu'au niveau debloque
	public void Actualiser()
	{
		for (int i = 0; i < levelButtons.size(); i++)
			levelButtons.get(i).setEnabled(i < menu.HighestLevel);
	}
}