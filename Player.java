import java.util.Stack;
import java.util.HashMap;

/**
 * Cette classe représente un joueur dans le jeu, avec des attributs tels
 * que sa position actuelle, son nom et les items qu'il porte.
 *
 * @author Alexandre Vialle
 * @version 2025.05.20
 */
public class Player
{
    /**
     * Pièce actuelle dans laquelle se trouve le joueur.
     */
    private Room aCurrentRoom;
    /**
     * Pile des chambres précédentes pour permettre le retour en arrière.
     */
    private Stack<Room> aPreviousRooms;
    /**
     * Nom du joueur.
     */
    private String aName;
    /**
     * ItemList des objets que le joueur porte (son inventaire).
     */
    private ItemList aInventory;
    /**
     * Maximum de pièces que le joueur peut porter.
     */
    private int aMaxPrice;
    
    /**
     * Constructeur
     * Initialise un joueur avec une pièce de départ, un nom et le maximum
     * de pièces qu'il peut porter.
     * @param pStartRoom la pièce de départ dans laquelle le joueur commence.
     * @param pName le nom du joueur.
     * @param pMaxPrice le maximum de pièces que le joueur peut porter
     */
    public Player (Room pStartRoom, String pName, final int pMaxPrice)
    {
        this.aCurrentRoom = pStartRoom;
        this.aPreviousRooms = new Stack<>();
        this.aName = pName;
        this.aInventory = new ItemList();
        this.aMaxPrice = pMaxPrice;
    } // Player()
    
    /**
     * Récupère la pièce actuelle du joueur.
     * @return la pièce actuelle.
     */
    public Room getCurrentRoom()
    {
        return this.aCurrentRoom;
    } // getCurrentRoom()
    
    /**
     * Récupère le nom du joueur.
     * @return le nom du joueur.
     */
    public String getName()
    {
        return this.aName;
    } // getName()
    
    /**
     * Récupère un objet Item à partir de son nom.
     * @param pItemName le nom de l'objet à récupérer.
     * @return l'objet Item correspondant au nom fourni, ou null si l'objet n'existe pas.
     */
    public Item getItem (final String pItemName)
    {
        return this.aInventory.getItem(pItemName);
    } // getItem()
    
    /**
     * Retourne la description complète des objets portés par le joueur.
     * @return La description des objets dans l'inventaire.
     */
    public String getInventoryDescription()
    {
        return this.aInventory.getDescription();
    } // getInventoryDescription()
    
    /**
     * Retourn le prix total des objets actuellemnt portés par le joueur.
     * @return le prix total des objets dans l'inventaire.
     */
    public int getTotalCarriedPrice()
    {
        return this.aInventory.getTotalPrice();
    } // getTotalCarriedPrice()

    /**
     * Définit la pièce actuelle du joueur.
     * @param pRoom la nouvelle pièce dans laquelle le joueur se déplace.
     */
    public void setCurrentRoom (Room pRoom)
    {
        if (this.aCurrentRoom != null) {
            this.aPreviousRooms.push(this.aCurrentRoom);
        }
        this.aCurrentRoom = pRoom;
    } // setCurrentRoom()
    
    /**
     * Renvoie la pièce précédente sans la retirer de l'historique.
     * @return la pièce précédente si elle existe, sinon null.
     */
    public Room peekPreviousRoom()
    {
        return this.aPreviousRooms.peek();
    } // peekPreviousRoom()
    
    /**
     * Ajoute un objet à l'inventaire du joueur.
     * @param pItem l'objet à ajouter.
     * @return true si l'objet a été ajouté, false sinon.
     */
    public boolean addItem (final Item pItem)
    {
        int vTotal = this.getTotalCarriedPrice() + pItem.getPrice();
        if (vTotal >= this.aMaxPrice) {
            return false; // limite atteinte
        }
        this.aInventory.addItem(pItem);
        return true;
    } // addItem()
    
    /**
     * Retire un objet de l'inventaire du joueur.
     * @param pItemName objet à retirer.
     * @return l'objet retiré de l'inventaire.
     */
    public Item removeItem (final String pItemName)
    {
        return this.aInventory.removeItem(pItemName);
    } // removeItem()
    
    /**
     * Vérifie si le joueur possède un objet spécifique.
     * @param pItemName le nom de l'objet à vérifier.
     * @return true si le joueur porte l'objet, false sinon.
     */
    public boolean hasItem (final String pItemName)
    {
        return this.aInventory.hasItem(pItemName);
    } // hasItem()
    
    /**
     * Vérifie si le joueur porte un objet.
     * @return true si le joueur porte un objet, sinon false.
     */
    public boolean isCarryingItem()
    {
        return !this.aInventory.isEmpty();
    } // isCarryingItem()
    
    /**
     * Vérifie si le joueur peut revenir en arrière à une pièce précédente.
     * @return true si le joueur peut revenir en arrière, false sinon.
     */
    public boolean canGoBack()
    {
        return !this.aPreviousRooms.isEmpty();
    } // canGoBack()
    
    /**
     * Fait revenir le joueur à la pièce précédente, si possible.
     */
    public void goBack()
    {
        if (this.canGoBack()) {
            this.aCurrentRoom = this.aPreviousRooms.pop();
        }
    } // goBack()
    
    /**
     * Double la valeur du prix maximum. 
     */
    public void doubleMaxPrice()
    {
        this.aMaxPrice = this.aMaxPrice * 2;
    } // doubleMaxPrice()
    
} // Player()

