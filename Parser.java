import java.util.StringTokenizer;

/**
 * Cette classe fait partie du jeu "World of Zuul".
 * "World of Zuul" est un jeu d'aventure très simple basé sur du texte.
 * 
 * Ce parseur lit les entrées utilisateur et essaie de les interpréter comme une
 * commande "Aventure". Chaque fois qu'il est appelé, il lit une ligne depuis le
 * terminal et essaie d'interpréter cette ligne comme une commande de deux mots.
 * Il retourne la commande sous forme d'objet de la classe Command.
 *
 * Le parseur a un ensemble de mots de commande connus. Il vérifie l'entrée
 * utilisateur par rapport aux commandes connues, et si l'entrée ne correspond pas
 * à l'une des commandes connues, il retourne un objet de commande marqué comme une
 * commande inconnue.
 * 
 * @author  Michael Kolling and David J. Barnes + D.Bureau
 * @version 2008.03.30 + 2013.09.15 + 2025.04.08
 */
public class Parser 
{
    /**
     * Liste des mots de commande reconnus par le parseur.
     */
    private CommandWords aCommandWords;

    /**
     * Constructeur par defaut qui crée les 2 objets prévus pour les attributs
     */
    public Parser() 
    {
        this.aCommandWords = new CommandWords();
    } // Parser()

    /**
     * La commande est lue en analysant 'inputLine'.
     * @param pInputLine la chaine saisie par l'utilisateur
     * @return obtenir une nouvelle commande de l'utilisateur.
     */
    public Command getCommand (final String pInputLine) 
    {
        String vWord1;
        String vWord2;

        StringTokenizer tokenizer = new StringTokenizer(pInputLine);

        if (tokenizer.hasMoreTokens())
            vWord1 = tokenizer.nextToken(); // obtenir le premier mot
        else
            vWord1 = null;

        if (tokenizer.hasMoreTokens())
            vWord2 = tokenizer.nextToken(); // obtenir le second mot
        else
            vWord2 = null;

        // remarque : on ignore simplement le reste de la ligne d'entrée

        /* Maintenant, on vérifie si ce mot est connu.
        Si oui, créez une commande avec celui-ci.
        Sinon, créez une commande "nulle" (pour une commande inconnue). */

        if (this.aCommandWords.isCommand(vWord1))
            return new Command(vWord1, vWord2);
        else
            return new Command(null, vWord2);
    } // getCommand()
    
    /**
     * @return la liste des commandes valides.
     */
    public String getCommandString()
    {
        return this.aCommandWords.getCommandList();
    } // getCommands()

} // Parser
