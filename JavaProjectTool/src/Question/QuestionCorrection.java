package Question;

/*
 * Question où il faut corriger une ligne de code qui contient une erreur
 */
public class QuestionCorrection extends Question
{
	private String codeErrone;
	private String codeCorrige;

	public QuestionCorrection(String enonce, String notion, int niveau, String codeErrone, String codeCorrige)
	{
		super(enonce, notion, niveau);
		this.codeErrone = codeErrone;
		this.codeCorrige = codeCorrige;
	}

	public String getCodeErrone() { return codeErrone; }

	@Override
	public boolean verifier(String reponse)
	{
		if (reponse == null)
			return false;


		// On compare sans tenir compte des espaces, tabulations ni sauts de ligne
		return reponse.replaceAll("\\s+", "").equals(codeCorrige.replaceAll("\\s+", ""));
	}
}
