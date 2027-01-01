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

	public SceneComponent scene;			// connexion
	private SceneComponent sceneCreation;

	private TextArea nouvelIdentifiant;
	private PasswordArea nouveauPassword;
	private PasswordArea confirmationPassword;
	private Label creationErrorLabel;

	public Identifiant(Menu menu)
	{
		this.menu = menu;
		this.eventManager = menu.eventManager;
		this.scene = new SceneComponent();
		this.sceneCreation = new SceneComponent();
		SetScene();
		SetCreationScene();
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

		Button creer = new Button(new Point(20, 330), 300, 50, "Creer un compte");
		creer.AddEvent(eventManager.AfficherCreation());
		scene.button.add(creer);
	}

	private void SetCreationScene()
	{
		sceneCreation.label.add(new Label(
			new Point(20, 20),
			"Creer un compte",
			new Font("Arial", Font.BOLD, 30)
		));

		sceneCreation.label.add(new Label(
			new Point(20, 75),
			"Identification",
			new Font("Arial", Font.PLAIN, 16)
		));
		nouvelIdentifiant = new TextArea(new Point(20, 100), 300, 40, "");
		sceneCreation.text.add(nouvelIdentifiant);

		sceneCreation.label.add(new Label(
			new Point(20, 155),
			"Mot de passe",
			new Font("Arial", Font.PLAIN, 16)
		));
		nouveauPassword = new PasswordArea(new Point(20, 180), 300, 40);
		sceneCreation.password.add(nouveauPassword);

		sceneCreation.label.add(new Label(
			new Point(20, 235),
			"Confirmer le mot de passe",
			new Font("Arial", Font.PLAIN, 16)
		));
		confirmationPassword = new PasswordArea(new Point(20, 260), 300, 40);
		sceneCreation.password.add(confirmationPassword);

		creationErrorLabel = new Label(
			new Point(20, 315),
			"",
			new Font("Arial", Font.PLAIN, 14)
		);
		sceneCreation.label.add(creationErrorLabel);

		Button valider = new Button(new Point(20, 350), 300, 50, "Valider");
		valider.AddEvent(eventManager.CreerCompte());
		sceneCreation.button.add(valider);

		Button retour = new Button(new Point(20, 410), 300, 50, "Retour");
		retour.AddEvent(eventManager.ShowIdentifiant());
		sceneCreation.button.add(retour);
	}

	public void AfficherCreation()
	{
		ResetFields();
		menu.sceneMenu = sceneCreation;
	}

	public void SetCreationErrorMessage(String message)
	{
		creationErrorLabel.ChangeLabel(message);
	}

	public String GetNouvelIdentifiant()
	{
		return nouvelIdentifiant.GetContent().trim();
	}

	public String GetNouveauPassword()
	{
		return nouveauPassword.GetContent();
	}

	public String GetConfirmationPassword()
	{
		return confirmationPassword.GetContent();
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

		nouvelIdentifiant.setText("");
		nouveauPassword.setText("");
		confirmationPassword.setText("");
		SetCreationErrorMessage("");
	}
}