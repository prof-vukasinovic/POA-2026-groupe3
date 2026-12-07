package Menu.Login;

import java.awt.Font;
import java.awt.Point;

import Menu.Menu;
import SceneComponent.Button;
import SceneComponent.Label;
import SceneComponent.SceneComponent;
import SceneComponent.TextArea;

public class Login
{
	private Menu menu;
	public SceneComponent scene;
	private TextArea nameInput;

	public Login(Menu menu)
	{
		this.menu = menu;
		this.scene = new SceneComponent();
		SetScene();
	}

	private void SetScene()
	{
		scene.label.add(new Label(
			new Point(20, 20),
			"Connexion",
			new Font("Arial", Font.BOLD, 30)
		));

		nameInput = new TextArea(new Point(20, 80), 250, 40, "Moi");
		scene.text.add(nameInput);

		Button profilButton = new Button(new Point(20, 140), 250, 50, "Ouvrir le profil");
		//	profilButton.AddEvent(() -> menu.ShowProfil());
		scene.button.add(profilButton);
	}

	public String GetName()
	{
		String name = nameInput.GetContent().trim();
		return name.isEmpty() ? "Moi" : name;
	}
}
