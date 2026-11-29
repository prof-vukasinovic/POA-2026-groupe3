package Question;

/*
 * Classe mère de toutes les questions (QCM, texte à trous...)
 */
public abstract class Question
{
	private String enonce;
	private String notion;
	private int niveau;

	public Question(String enonce, String notion, int niveau)
	{
		this.enonce = enonce;
		this.notion = notion;
		this.niveau = niveau;
	}

	public String getEnonce() { return enonce; }
	public String getNotion() { return notion; }
	public int getNiveau() { return niveau; }

	// Chaque type de question vérifie la réponse à sa façon
	public abstract boolean verifier(String reponse);
}
