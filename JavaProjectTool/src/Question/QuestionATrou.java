package Question;

/*
 * Question avec un mot manquant dans un texte
 */
public class QuestionATrou extends Question
{
	private String motAttendu;

	public QuestionATrou(String enonce, String notion, int niveau, String motAttendu)
	{
		super(enonce, notion, niveau);
		this.motAttendu = motAttendu;
	}

	@Override
	public boolean verifier(String reponse)
	{
		if (reponse == null)
			return false;

		// On ignore les espaces autour et les majuscules
		return reponse.trim().equalsIgnoreCase(motAttendu);
	}
}
