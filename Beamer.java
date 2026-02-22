/**
 * Cette classe représente un beamer (téléporteur) dans le jeu, avec les mêmes
 * attributs qu'un Item ainsi que le pouvoir d'être chargé avec une pièce et utilisé
 * pour effectuer un transport instantané.
 *
 * @author Alexandre Vialle
 * @version 2025.05.18
 */
public class Beamer extends Item
{
    /**
     * La pièce chargée dans le beamer, vers laquelle il peut transporter.
     */
    private Room aChargedRoom;
    /**
     * Indique si le beamer est chargé et prêt à être utilisé.
     */
    private boolean aIsCharged;
    
    /**
     * Constructeur
     * Initialise un beamer avec un nom, une description, un prix, des
     * booléens indiquant s'il est comestible ou buvable et qu'il n'est pas chargé.
     * La pièce chargée est initialisée à null.
     * @param pName le nom du beamer.
     * @param pDescription la description du beamer.
     * @param pPrice le prix du beamert.
     * @param pEatable indique si le beamer est comestible.
     * @param pDrinkable indique si le beamer est buvable.
     */
    public Beamer (final String pName, final String pDescription, final int pPrice, final boolean pEatable, final boolean pDrinkable)
    {
        super(pName, pDescription, pPrice, pEatable, pDrinkable);
        this.aChargedRoom = null;
        this.aIsCharged = false;
    } // Beamer()
    
    /**
     * Charge le beamer avec une pièce spécifiée.
     * @param pRoom la pièce à charger dans le beamer.
     */
    public void charge (final Room pRoom)
    {
        this.aChargedRoom = pRoom;
        this.aIsCharged = true;
    } // charge()
    
    /**
     * Active le beamer et retourne la pièce chargée.
     * @return la pièce chargée si le beamer est chargé, sinon null.
     */
    public Room fire()
    {
        if (!this.aIsCharged) {
            return null;
        }
        this.aIsCharged = false;
        return this.aChargedRoom;
    } // fire()
    
    /**
     * Vérifie si le beamer est actuellement chargé.
     * @return true si le beamer est chargé, sinon false.
     */
    public boolean isCharged()
    {
        return this.aIsCharged;
    } // isCharged()
    
} // Beamer()
