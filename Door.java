/**
 * Représente une porte dans le jeu, reliant deux pièces.
 *
 * @author Alexandre Vialle
 * @version 2025.05.18
 */
public class Door
{
    /**
     * La pièce de destination vers laquelle cette porte mène.
     */
    private Room aDestination;
    /**
     * Indique si la porte est unidirectionnelle.
     */
    private boolean aIsOneWay;
    /**
     * Indique si la porte est verrouillée.
     */
    private boolean aIsLocked;
    /**
     * Nom de la clé nécessaire pour déverrouiller la porte.
     */
    private String aKeyName;

    /**
     * Constructeur
     * Initialiser une porte ses caractéristiques.
     * @param pDestination la pièce à laquelle la porte mène.
     * @param pIsOneWay true si la porte est unidirectionnelle et false si
     * la porte bidirectionnelle.
     * @param pIsLocked indique si la porte est verrouillée initialement.
     * @param pKeyName le nom de la clé nécessaire pour déverrouiller la porte.
     */
    public Door (final Room pDestination, final boolean pIsOneWay, final boolean pIsLocked, final String pKeyName)
    {
        this.aDestination = pDestination;
        this.aIsOneWay = pIsOneWay;
        this.aIsLocked = pIsLocked;
        this.aKeyName = pKeyName;
    } // Door()

    /**
     * Récupère la pièce de destination de cette porte.
     * @return la pièce de destination.
     */
    public Room getDestination()
    {
        return this.aDestination;
    } // getDestination()

    /**
     * Vérifie si la porte est unidirectionnelle.
     * @return true si la porte est unidirectionnelle, sinon false.
     */
    public boolean isOneWay()
    {
        return this.aIsOneWay;
    } // isOneWay()
    
    /**
     * Vérifie si la porte est verrouillée.
     * @return true si la porte est verrouillée, sinon false.
     */
    public boolean isLocked()
    {
        return this.aIsLocked;
    } // isLocked()
    
    /**
     * Récupère le nom de la clé nécessaire pour déverrouiller la porte.
     * @return le nom de la clé.
     */
    public String getKeyName()
    {
        return this.aKeyName;
    } // getKeyName()
    
    /**
     * Change l'état de la porte pour la déverrouillée.
     */
    public void unlock()
    {
        this.aIsLocked = false;
    } // unlock()
    
} // Door()
