package Question;

import java.util.ArrayList;

/*
 * Un niveau regroupe les questions sur une même notion
 */
public class Niveau
{
	private int numero;
	private String notion;
	private ArrayList<Question> questions;
	private int score;

	public Niveau(int numero, String notion)
	{
		this.numero = numero;
		this.notion = notion;
		this.questions = new ArrayList<Question>();
		this.score = 0;
	}

	public void ajouterQuestion(Question q) { questions.add(q); }

	public int getNumero() { return numero; }
	public String getNotion() { return notion; }
	public ArrayList<Question> getQuestions() { return questions; }
	public int getScore() { return score; }

	// Remet le score à zéro pour rejouer le niveau
	public void recommencer() { score = 0; }

	// Ajoute un point si la réponse est juste
	public boolean repondre(Question q, String reponse)
	{
		boolean juste = q.verifier(reponse);
		if (juste)
			score++;
		return juste;
	}
}
