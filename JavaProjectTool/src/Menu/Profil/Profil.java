package Menu.Profil;

import java.awt.Font;
import java.awt.Point;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import AssetManager.Asset;
import EventManager.MenuEvent;
import Menu.Menu;
import SaveData.Sauvegarde;
import SceneComponent.*;

public class Profil
{
	private MenuEvent eventManager;
	public SceneComponent currentScene;

	public String name;
	public String grade;

	private SceneComponent sceneInitiale;
	private SceneComponent sceneEdition;
	private SceneComponent sceneSecurite;
	private SceneComponent sceneOptions;

	public ArrayList<BufferedImage> listIm;
	private BufferedImage Pdp;

	public Sprite SpritePdp;
	public Button ButtonPdp1;
	public Button ButtonPdp2;

	private Menu menu;
	private Label nameLabel;
	private Label gradeLabel;
	private Label levelLabel;
	private TextArea descriptionInitiale;
	private TextArea descriptionEdition;
	private TextArea pseudoEdition;
	private Label optionsMessage;

	public Profil(Menu menu)
	{
		this.menu = menu;
		this.eventManager = menu.eventManager;
		this.name = "Moi";
		SetGrade(menu.HighestLevel);

		this.listIm = new ArrayList<BufferedImage>();
		SetListImage();
		this.Pdp = listIm.get(0);

		this.sceneInitiale = new SceneComponent();
		this.sceneEdition = new SceneComponent();
		this.sceneSecurite = new SceneComponent();
		this.sceneOptions = new SceneComponent();

		SetInitialScene();
		SetEditionScene();
		SetSecuriteScene();
		SetOptionsScene();

		currentScene = sceneInitiale;
	}

	private void SetGrade(int topLevel)
	{
		if (topLevel < 0)
			this.grade = "Tricheur";
		else if (topLevel < 5)
			this.grade = "Debutant";
		else
			this.grade = "PoleEmploie";
	}

	private void SetListImage()
	{
		listIm.add(Asset.GetIm("F1"));
		listIm.add(Asset.GetIm("F2"));
	}

	private void AddTopBar(SceneComponent scene)
	{
		Button buttonQuitter = new Button(new Point(20, 10), 70, 40, "X");
		buttonQuitter.AddEvent(eventManager.SaveAndShowAdvance());
		scene.button.add(buttonQuitter);

		Button buttonAccueil = new Button(new Point(110, 10), 150, 40, "Accueil");
		buttonAccueil.AddEvent(eventManager.SwitchCurrentScene(sceneInitiale));
		scene.button.add(buttonAccueil);

		Button buttonProfil = new Button(new Point(280, 10), 150, 40, "Profil");
		buttonProfil.AddEvent(eventManager.SwitchCurrentScene(sceneEdition));
		scene.button.add(buttonProfil);

		Button buttonSecurite = new Button(new Point(450, 10), 150, 40, "Securite");
		buttonSecurite.AddEvent(eventManager.SwitchCurrentScene(sceneSecurite));
		scene.button.add(buttonSecurite);

		Button buttonOptions = new Button(new Point(620, 10), 150, 40, "Options");
		buttonOptions.AddEvent(eventManager.SwitchCurrentScene(sceneOptions));
		scene.button.add(buttonOptions);
	}

	private void SetInitialScene()
	{
		AddTopBar(sceneInitiale);

		ButtonPdp1 = new Button(new Point(50, 100), 400, 400, Pdp);
		ButtonPdp1.AddEvent(eventManager.SwitchCurrentScene(sceneEdition));
		sceneInitiale.button.add(ButtonPdp1);

		nameLabel = new Label(
			new Point(500, 100),
			"Name : " + name,
			new Font("Arial", Font.BOLD, 26)
		);
		sceneInitiale.label.add(nameLabel);
		gradeLabel = new Label(
			new Point(500, 145),
			"Grade : " + grade,
			new Font("Arial", Font.PLAIN, 22)
		);
		sceneInitiale.label.add(gradeLabel);
		levelLabel = new Label(
			new Point(500, 185),
			"Highest Level : " + menu.HighestLevel,
			new Font("Arial", Font.PLAIN, 22)
		);
		sceneInitiale.label.add(levelLabel);

		descriptionInitiale = new TextArea(
			new Point(500, 230),
			600,
			270,
			""
		);
		descriptionInitiale.setEditable(false);
		sceneInitiale.text.add(descriptionInitiale);
	}

	private void SetEditionScene()
	{
		AddTopBar(sceneEdition);

		sceneEdition.sprite.add(new Sprite(
			new Point(50, 100),
			400,
			400,
			Pdp
		));
		SpritePdp = (Sprite) sceneEdition.sprite.get(0);

		ButtonPdp2 = new Button(new Point(50, 100), 400, 400, Pdp);
		ButtonPdp2.AddEvent(eventManager.SwitchCurrentScene(sceneEdition));
		sceneEdition.button.add(ButtonPdp2);

		Button buttonLeft = new Button(new Point(50, 520), 70, 50, "<");
		buttonLeft.AddEvent(eventManager.SwitchPdp(false));
		sceneEdition.button.add(buttonLeft);

		Button buttonRight = new Button(new Point(380, 520), 70, 50, ">");
		buttonRight.AddEvent(eventManager.SwitchPdp(true));
		sceneEdition.button.add(buttonRight);

		sceneEdition.label.add(new Label(
			new Point(500, 100),
			"Nom :",
			new Font("Arial", Font.BOLD, 22)
		));
		pseudoEdition = new TextArea(
			new Point(500, 140),
			400,
			40,
			name
		);
		pseudoEdition.setFont(new Font("Arial", Font.PLAIN, 22));
		pseudoEdition.setBackground(java.awt.Color.WHITE);
		sceneEdition.text.add(pseudoEdition);

		sceneEdition.label.add(new Label(
			new Point(500, 200),
			"Description :",
			new Font("Arial", Font.BOLD, 22)
		));
		descriptionEdition = new TextArea(
			new Point(500, 240),
			600,
			330,
			""
		);
		sceneEdition.text.add(descriptionEdition);
	}

	private void SetSecuriteScene()
	{
		AddTopBar(sceneSecurite);
		sceneSecurite.label.add(new Label(
			new Point(50, 100),
			"Securite",
			new Font("Arial", Font.BOLD, 30)
		));
	}

	private void SetOptionsScene()
	{
		AddTopBar(sceneOptions);
		sceneOptions.label.add(new Label(
			new Point(50, 100),
			"Options",
			new Font("Arial", Font.BOLD, 30)
		));

		Button supportButton = new Button(new Point(50, 180), 300, 60, "Support");
		supportButton.AddEvent(eventManager.ShowOptionsSupportMessage());
		sceneOptions.button.add(supportButton);

		Button donationButton = new Button(new Point(50, 260), 300, 60, "Faire un Don");
		donationButton.AddEvent(eventManager.ShowOptionsDonationMessage());
		sceneOptions.button.add(donationButton);

		Button disconnectButton = new Button(new Point(50, 340), 300, 60, "Deconnecter");
		disconnectButton.AddEvent(eventManager.Disconnect());
		sceneOptions.button.add(disconnectButton);

		optionsMessage = new Label(
			new Point(50, 430),
			"",
			new Font("Arial", Font.PLAIN, 18)
		);
		sceneOptions.label.add(optionsMessage);
	}

	public void SetOptionsMessage(String message)
	{
		optionsMessage.ChangeLabel(message);
	}

	// Charge les donnees du compte connecte
	public void Charger(String identification)
	{
		name = Sauvegarde.Lire("nom", identification);
		String description = Sauvegarde.Lire("description", "");
		menu.HighestLevel = Sauvegarde.LireNombre("niveau", 1);

		int pdpId = Sauvegarde.LireNombre("pdp", 0);
		if (pdpId < 0 || pdpId >= listIm.size())
			pdpId = 0;
		SetProfileImage(listIm.get(pdpId));

		pseudoEdition.setText(name);
		descriptionInitiale.setText(description);
		descriptionEdition.setText(description);
	}

	// Revient a l'accueil du profil avec des informations a jour
	public void Afficher()
	{
		SetGrade(menu.HighestLevel);
		nameLabel.ChangeLabel("Name : " + name);
		gradeLabel.ChangeLabel("Grade : " + grade);
		levelLabel.ChangeLabel("Highest Level : " + menu.HighestLevel);
		currentScene = sceneInitiale;
	}

	public void Enregistrer()
	{
		String pseudo = pseudoEdition.GetContent().trim();
		if (!pseudo.isEmpty())
			name = pseudo;

		String description = descriptionEdition.GetContent();

		pseudoEdition.setText(name);
		nameLabel.ChangeLabel("Name : " + name);
		descriptionInitiale.setText(description);
		menu.advance.SetName(name);

		Sauvegarde.Ecrire("nom", name);
		Sauvegarde.Ecrire("description", description);
		Sauvegarde.Ecrire("pdp", listIm.indexOf(Pdp));
	}

	public BufferedImage GetProfileImage()
	{
		return Pdp;
	}

	public void SetProfileImage(BufferedImage image)
	{
		if (image == null)
			return;

		Pdp = image;
		if (SpritePdp != null)
			SpritePdp.ChangeIm(Pdp);
		if (ButtonPdp1 != null)
			ButtonPdp1.ChangeIm(Pdp);
		if (ButtonPdp2 != null)
			ButtonPdp2.ChangeIm(Pdp);
		if (menu != null && menu.advance != null)
			menu.advance.SetProfileImage(Pdp);
	}

	public void ChangeCurrentScene(SceneComponent scene)
	{
		if (scene == null)
			return;

		if (currentScene == sceneEdition)
			Enregistrer();

		if (scene == sceneEdition)
			descriptionEdition.setText(descriptionInitiale.GetContent());

		currentScene = scene;
		if (menu != null)
			menu.sceneMenu = currentScene;
	}
}