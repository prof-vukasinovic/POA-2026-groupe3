package Quizz;

import java.awt.Font;
import java.awt.Point;
import java.util.ArrayList;

import EventManager.QuizzEvent;
import Question.*;
import SceneComponent.*;

public class Quizz
{
	public interface Callbacks
	{
		void OnQuizFinished();
		void OnLevelCompleted(int level);
	}

	private Callbacks callbacks;
	private BanqueQuestions banque;
	private QuizzEvent eventManager;

	public SceneComponent scene;
	private Niveau niveau;
	private int questionIndex;
	private TextArea answerInput;
	private boolean resultDisplayed;

	public Quizz(Callbacks callbacks)
	{
		this.callbacks = callbacks;
		this.banque = new BanqueQuestions();
		this.eventManager = new QuizzEvent(this);
		this.scene = new SceneComponent();
		this.questionIndex = 0;
		this.resultDisplayed = false;
	}

	public void Quit()
	{
		callbacks.OnQuizFinished();
	}

	public void StartLevel(int levelNumber)
	{
		niveau = banque.getNiveau(levelNumber);
		questionIndex = 0;
		resultDisplayed = false;

		if (niveau == null)
		{
			ShowMissingLevel(levelNumber);
			return;
		}
		niveau.recommencer(); // méthode de la classe Niveau , important pour que le score démarre à 0 !!

		ShowQuestion();
	}

	private void ClearScene()
	{
		scene.sprite.clear();
		scene.button.clear();
		scene.label.clear();
		scene.text.clear();
		scene.password.clear();
		answerInput = null;
	}

	private void AddTopBar()
	{
		Button quit = new Button(new Point(20, 20), 70, 40, "X");
		quit.AddEvent(eventManager.Quit());
		scene.button.add(quit);
	}

	private void ShowMissingLevel(int levelNumber)
	{
		ClearScene();
		AddTopBar();
		scene.label.add(new Label(
			new Point(100, 100),
			"Niveau " + levelNumber + " non disponible",
			new Font("Arial", Font.BOLD, 30)
		));
	}

	public void ShowQuestion()
	{
		ClearScene();
		AddTopBar();

		if (niveau == null)
			return;

		if (questionIndex >= niveau.getQuestions().size())
		{
			ShowResult();
			return;
		}

		Question question = niveau.getQuestions().get(questionIndex);

		scene.label.add(new Label(
			new Point(100, 100),
			niveau.getNumero() + " - " + niveau.getNotion(),
			new Font("Arial", Font.BOLD, 26)
		));
		scene.label.add(new Label(
			new Point(100, 150),
			question.getEnonce(),
			new Font("Arial", Font.PLAIN, 20)
		));

		if (question instanceof QuestionQCM)
			ShowQCM((QuestionQCM) question);
		else if (question instanceof QuestionATrou)
			ShowATrou();
		else if (question instanceof QuestionCorrection)
			ShowCorrection((QuestionCorrection) question);
	}

	private void ShowQCM(QuestionQCM question)
	{
		ArrayList<String> choices = question.getChoix();
		for (int i = 0; i < choices.size(); i++)
		{
			Button choice = new Button(
				new Point(100, 220 + i * 70),
				500,
				50,
				(i + " - " + choices.get(i))
			);
			choice.AddEvent(eventManager.AnswerQCM(i));
			scene.button.add(choice);
		}
	}

	private void ShowATrou()
	{
		answerInput = new TextArea(new Point(100, 220), 500, 50, "");
		scene.text.add(answerInput);

		Button validate = new Button(new Point(100, 290), 200, 50, "Valider");
		validate.AddEvent(eventManager.ValidateAnswer());
		scene.button.add(validate);
	}

	private void ShowCorrection(QuestionCorrection question)
	{
		scene.label.add(new Label(
			new Point(100, 210),
			question.getCodeErrone(),
			new Font("Consolas", Font.PLAIN, 18)
		));

		answerInput = new TextArea(new Point(100, 260), 700, 100, "");
		scene.text.add(answerInput);

		Button validate = new Button(new Point(100, 380), 200, 50, "Valider");
		validate.AddEvent(eventManager.ValidateAnswer());
		scene.button.add(validate);
	}

	public String GetAnswer()
	{
		if (answerInput == null)
			return "";
		return answerInput.GetContent();
	}

	public void Answer(String answer)
	{
		if (resultDisplayed)
			return;

		if (niveau == null || questionIndex >= niveau.getQuestions().size())
			return;

		Question question = niveau.getQuestions().get(questionIndex);
		boolean correct = niveau.repondre(question, answer);
		resultDisplayed = true;
		ShowAnswerResult(correct);
	}

	private void ShowAnswerResult(boolean correct)
	{
		ClearScene();
		AddTopBar();

		scene.label.add(new Label(
			new Point(100, 100),
			correct ? "Bonne reponse" : "Mauvaise reponse",
			new Font("Arial", Font.BOLD, 30)
		));

		Button next = new Button(
			new Point(100, 180),
			200,
			50,
			"SUIVANT"
		);
		next.AddEvent(eventManager.Next());
		scene.button.add(next);
	}

	public void NextQuestion()
	{
		questionIndex++;
		resultDisplayed = false;

		if (niveau != null && questionIndex >= niveau.getQuestions().size())
		{
			ShowResult();
			return;
		}

		ShowQuestion();
	}

	private void ShowResult()
	{
		ClearScene();
		AddTopBar();

		int score = niveau.getScore();
		int total = niveau.getQuestions().size();
		if (score == total)
			callbacks.OnLevelCompleted(niveau.getNumero());

		scene.label.add(new Label(
			new Point(100, 100),
			"Score : " + score + " / " + total,
			new Font("Arial", Font.BOLD, 30)
		));

		Button finish = new Button(new Point(100, 180), 200, 50, "TERMINE");
		finish.AddEvent(eventManager.Quit());
		scene.button.add(finish);
	}
}
