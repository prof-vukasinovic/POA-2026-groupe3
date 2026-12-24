package EventManager;

import Menu.Quizz.Quizz;

public class QuizzEvent
{
	private Quizz quizz;

	public QuizzEvent(Quizz quizz)
	{
		this.quizz = quizz;
	}

	public Runnable AnswerQCM(int choice)
	{
		return () -> quizz.Answer(String.valueOf(choice));
	}

	public Runnable ValidateAnswer()
	{
		return () -> quizz.Answer(quizz.GetAnswer());
	}

	public Runnable Next()
	{
		return () -> quizz.NextQuestion();
	}

	public Runnable Quit()
	{
		return () -> quizz.GetMenu().ShowAdvance();
	}
}
