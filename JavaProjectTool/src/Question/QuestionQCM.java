package Question;

import java.util.ArrayList;

/*
 * Question à choix multiples
 */
public class QuestionQCM extends Question
{
	private ArrayList<String> choix;
	private int bonneReponse;		// numéro du bon choix (0 = premier choix)

	public QuestionQCM(String enonce, String notion, int niveau, ArrayList<String> choix, int bonneReponse)
	{
		super(enonce, notion, niveau);
		this.choix = choix;
		this.bonneReponse = bonneReponse;
	}

	public ArrayList<String> getChoix() { return choix; }

	@Override
	public boolean verifier(String reponse)
	{
		if (reponse == null || reponse.isEmpty())
			return false;

		// La réponse doit être un numéro de choix
		try
		{
			return Integer.parseInt(reponse) == bonneReponse;
		}
		catch (NumberFormatException e)
		{
			return false;
		}
	}
}
