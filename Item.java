/**
 * Cette classe représente un objet dans le jeu, avec des attributs tels
 * que son nom, sa description et son prix et ses caractéristiques.
 *
 * @author Alexandre Vialle
 * @version 2025.04.08
 */
public class Item
{
    /**
     * Nom de l'objet.
     */
    private String aName;
    /**
     * Description de l'objet.
     */
    private String aDescription;
    /**
     * Prix de l'objet.
     */
    private int aPrice;
    /**
     * Indique si l'objet est comestible.
     */
    private boolean aEatable;
    
    /**
     * Indique si l'objet est buvable.
     */
    private boolean aDrinkable;

    /**
     * Constructeur
     * Initialise un nouvel objet Item avec une description et un prix spécifié.
     * @param pName le nom de l'objet.
     * @param pDescription la description de l'objet.
     * @param pPrice le prix de l'objet.
     * @param pEatable indique si l'objet est comestible.
     * @param pDrinkable indique si l'objet est buvable.
     */
    public Item (final String pName, final String pDescription, final int pPrice, final boolean pEatable, final boolean pDrinkable)
    {
        this.aName = pName;
        this.aDescription = pDescription;
        this.aPrice = pPrice;
        this.aEatable = pEatable;
        this.aDrinkable = pDrinkable;
    } // Item()

    /**
     * Récupère le nom de l'objet.
     * @return le nom de l'objet.
     */
    public String getName()
    {
        return this.aName;
    } // getName()
    
    /**
     * Récupère la description de l'objet.
     * @return la description de l'objet.
     */
    public String getDescription()
    {
        return this.aDescription;
    } // getDescription()
    
    /**
     * Retourne une description détaillée de l'objet incluant
     * la description de l'objet et son prix.
     * @return une chaîne décrivant l'objet avec son prix.
     */
    public String getLongDescription()
    {
        return "Cet objet est " + this.aDescription +
        ". Son prix est de " + this.aPrice + " pièces.";
    } // getLongDescription()
    
    /**
     * Récupère le prix de l'objet.
     * @return le prix de l'objet.
     */
    public int getPrice()
    {
        return this.aPrice;
    } // getPrice()
    
    /**
     * Retourne une représentation sous forme de chaîne de caractères de l'objet.
     * @return une chaîne contenant le nom et le prix de l'objet.
     */
    @Override
    public String toString()
    {
        return this.aName + " (Prix : " + this.aPrice + ")";
    } // toString()
    
    /**
     * Vérifie si l'objet est comestible.
     * 
     * @return true si l'objet est comestible, false sinon.
     */
    public boolean isEatable() {
        return this.aEatable;
    } // isEatable()
    
    /**
     * Vérifie si l'objet est buvable.
     * 
     * @return true si l'objet est buvable, false sinon.
     */
    public boolean isDrinkable() {
        return this.aDrinkable;
    } // isDrinkable()
    
} // Item()
