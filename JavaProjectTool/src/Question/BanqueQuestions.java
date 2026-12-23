package Question;

import java.util.ArrayList;

/*
 * Crée les niveaux du jeu avec leurs questions
 */
public class BanqueQuestions
{
	private ArrayList<Niveau> niveaux;

	public BanqueQuestions()
	{
		niveaux = new ArrayList<Niveau>();
		creerNiveau1();
		creerNiveau2();
		creerNiveau3();
	}

	public ArrayList<Niveau> getNiveaux() { return niveaux; }

	public Niveau getNiveau(int numero)
	{
		for (Niveau n : niveaux)
		{
			if (n.getNumero() == numero)
				return n;
		}
		return null;
	}

	private void creerNiveau1()
	{
		Niveau n = new Niveau(1, "Héritage");

		ArrayList<String> choix = new ArrayList<String>();
		choix.add("implements");
		choix.add("extends");
		choix.add("super");
		n.ajouterQuestion(new QuestionQCM("Quel mot-clé permet d'hériter d'une classe ?", "Héritage", 1, choix, 1));

		n.ajouterQuestion(new QuestionATrou("Dans le constructeur de la classe fille, on appelle le constructeur de la mère avec ...(...)", "Héritage", 1, "super"));

		n.ajouterQuestion(new QuestionCorrection("Corrigez cette ligne :", "Héritage", 1, "public class Chat implements Animal", "public class Chat extends Animal"));

		niveaux.add(n);
	}

	private void creerNiveau2()
	{
		Niveau n = new Niveau(2, "Classe abstraite");

		ArrayList<String> choix = new ArrayList<String>();
		choix.add("Oui");
		choix.add("Non");
		n.ajouterQuestion(new QuestionQCM("Peut-on instancier une classe abstraite avec new ?", "Classe abstraite", 2, choix, 1));

		n.ajouterQuestion(new QuestionATrou("Une méthode sans corps dans une classe abstraite est déclarée avec le mot-clé ...", "Classe abstraite", 2, "abstract"));

		n.ajouterQuestion(new QuestionCorrection("Corrigez cette ligne :", "Classe abstraite", 2, "public abstract void crier() { }", "public abstract void crier();"));

		niveaux.add(n);
	}

	private void creerNiveau3()
	{
		Niveau n = new Niveau(3, "Interface");

		ArrayList<String> choix = new ArrayList<String>();
		choix.add("Une seule");
		choix.add("Plusieurs");
		n.ajouterQuestion(new QuestionQCM("Combien d'interfaces une classe peut-elle implémenter ?", "Interface", 3, choix, 1));

		n.ajouterQuestion(new QuestionATrou("Une classe utilise une interface avec le mot-clé ...", "Interface", 3, "implements"));

		n.ajouterQuestion(new QuestionCorrection("Corrigez cette ligne :", "Interface", 3, "public class Lion extends Affichable", "public class Lion implements Affichable"));

		niveaux.add(n);
	}
}
