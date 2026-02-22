/**
 * Classe Command - une commande du jeu d'aventure Zuul.
 * Cette classe contient des métohdes qui facilitent la vérification de la
 * valididé d'une commande, et l'obtention du premier et du deuxième mot,
 * saisis sous forme de chaines de caractères.
 *
 * @author Alexandre Vialle
 * @version 2025.03.11
 */
public class Command
{
    /**
     * Représente le premier mot de commande dans le jeu.
     */
    private String aCommandWord;
    /**
     * Représente le second mot de commande dans le jeu.
     */
    private String aSecondWord;

    /**
     * Constructeur
     * Crée un objet Command en initialisant le premier et deuxième mot.
     * Le premier et le deuxième mot doivent être fournis, mais l'un ou
     * l'autre peut être null pour indiquer que cette commande n'est pas
     * reconnue par le jeu.
     * @param pCommandWord la chaine désignant le premier mot.
     * @param pSecondWord la chaine désignant le second mot.
     */
    public Command (final String pCommandWord, final String pSecondWord)
    {
        this.aCommandWord = pCommandWord;
        this.aSecondWord = pSecondWord;
    }

    /**
     * @return le premier mot de la commande ou null si le mot n'est pas
     * compris.
     */
    public String getCommandWord()
    {
        return this.aCommandWord;
    }

    /**
     * @return le second mot de la commande ou null si il n'y a pas de
     * second mot.
     */
    public String getSecondWord()
    {
        return this.aSecondWord;
    }

    /**
     * @return true si la commande a un seconde mot, false sinon.
     */
    public boolean hasSecondWord()
    {
        return this.aSecondWord != null;
    }

    /**
     * @return true si la commande n'est pas comprise, false sinon.
     */
    public boolean isUnknown()
    {
        return this.aCommandWord == null;
    }

} // Command
