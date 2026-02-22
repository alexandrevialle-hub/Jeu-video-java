/**
 * Cette classe fait partie du jeu "World of Zuul".
 * "World of Zuul" est un jeu d'aventure très simple basé sur du texte.
 * 
 * Cette classe contient une table d'énumération de tous les mots de commande connus du jeu.
 * Elle est utilisée pour reconnaître les commandes au fur et à mesure de leur saisie.
 *
 * @author  Michael Kolling and David J. Barnes + D.Bureau + Alexandre Vialle
 * @version 2008.03.30 + 2019.09.25 + 2025.04.07
 */
public class CommandWords
{
    /**
     * Liste des commandes valides que le jeu peut reconnait.
     */
    private final String[] aValidCommands = {"aller", "retour", "aide",
    "inventaire", "regarder", "parler", "prendre", "déposer", "donner", "manger",
    "boire", "débloquer", "charger", "activer", "quitter", "test", "alea",
    "sauvegarder", "recharger"};

    /**
     * Vérifie si une chaîne donnée est un mot de commande valide.
     * @param pString la chaîne saisie par l'utilisateur.
     * @return true si la chaîne donnée est une commande valide, false sinon.
     */
    public boolean isCommand (final String pString)
    {
        for ( int vI = 0; vI < this.aValidCommands.length; vI++ ) {
            if (this.aValidCommands[vI].equals(pString))
                return true;
        } // for
        // if we get here, the string was not found in the commands :
        return false;
    } // isCommand()
    
    /**
     * Retourne une chaine contenant toutes les commandes valides.
     * @return chaine contenant toutes les commandes valides.
     */
    public String getCommandList()
    {
        String vReturnString = "";
        for (String vCommand : this.aValidCommands) {
            vReturnString += vCommand + " ";
        }
        return vReturnString;
    } // getCommandList()

} // CommandWords
