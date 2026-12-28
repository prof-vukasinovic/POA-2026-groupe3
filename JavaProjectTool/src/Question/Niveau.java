package Question;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/*
 * Un niveau regroupe les questions sur une même notion
 */
public class Niveau
{
	private int numero;
	private String notion;
	private ArrayList<Question> questions;
	private int score;
	private Set<Question> questionsRepondues;

	public Niveau(int numero, String notion){
		this.numero = numero;
		this.notion = notion;
		this.questions = new ArrayList<Question>();
		this.score = 0;
		this.questionsRepondues = new HashSet<Question>();
	}
	
	public void ajouterQuestion(Question q) { questions.add(q); }

	public int getNumero() { return numero; }
	public String getNotion() { return notion; }
	public ArrayList<Question> getQuestions() { return questions; }
	public int getScore() { return score; }

	// Remet le score et le suivi des réponses à zéro pour rejouer le niveau
	public void recommencer(){
		score = 0;
		questionsRepondues.clear();
	}

	// Ajoute un point si la réponse est juste et pas encore comptabilisée
	public boolean repondre(Question q, String reponse){
		if (q == null || !questions.contains(q))
			return false;

		boolean juste = q.verifier(reponse);
		if (questionsRepondues.add(q) && juste)
			score++;
		return juste;
	}
}

