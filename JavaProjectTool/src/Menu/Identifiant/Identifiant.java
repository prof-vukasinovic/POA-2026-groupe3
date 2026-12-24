package Menu.Identifiant;

import java.awt.Font;
import java.awt.Point;

import EventManager.MenuEvent;
import Menu.Menu;
import SceneComponent.Button;
import SceneComponent.Label;
import SceneComponent.PasswordArea;
import SceneComponent.SceneComponent;
import SceneComponent.TextArea;

public class Identifiant
{
	private Menu menu;
	private TextArea identificationInput;
	private PasswordArea passwordInput;
	private Label errorLabel;
	private MenuEvent eventManager;

	public SceneComponent scene;

	public Identifiant(Menu menu)
	{
		this.menu = menu;
		this.eventManager = menu.eventManager;
		this.scene = new SceneComponent();
		SetScene();
	}

	private void SetScene()
	{
		scene.label.add(new Label(
			new Point(20, 20),
			"Identifiant",
			new Font("Arial", Font.BOLD, 30)
		));

		scene.label.add(new Label(
			new Point(20, 75),
			"Identification",
			new Font("Arial", Font.PLAIN, 16)
		));
		identificationInput = new TextArea(new Point(20, 100), 300, 40, "");
		scene.text.add(identificationInput);

		scene.label.add(new Label(
			new Point(20, 155),
			"Mot de passe",
			new Font("Arial", Font.PLAIN, 16)
		));
		passwordInput = new PasswordArea(new Point(20, 180), 300, 40);
		scene.password.add(passwordInput);

		errorLabel = new Label(
			new Point(20, 235),
			"",
			new Font("Arial", Font.PLAIN, 14)
		);
		scene.label.add(errorLabel);

		Button valider = new Button(new Point(20, 270), 300, 50, "Valider");
		valider.AddEvent(eventManager.ValidateIdentifiant());
		scene.button.add(valider);
	}

	public Menu GetMenu()
	{
		return menu;
	}

	public void SetErrorMessage(String message)
	{
		errorLabel.ChangeLabel(message);
	}

	public String GetIdentification()
	{
		return identificationInput.GetContent();
	}

	public String GetPassword()
	{
		return passwordInput.GetContent();
	}

	public void ResetFields()
	{
		identificationInput.setText("");
		passwordInput.setText("");
		SetErrorMessage("");
	}
}
