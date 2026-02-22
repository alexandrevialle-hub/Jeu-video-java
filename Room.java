import java.util.HashMap;
import java.util.Set;
import java.util.ArrayList;

/**
 * Classe Room - un lieu du jeu d'aventure Zuul.
 * Un objet de type Room représente une pièce dans le jeu. Les pièces peuvent
 * avoir des sorties qui conduisent à d'autres pièces.
 * 
 * @author Alexandre Vialle
 * @version 2025.05.20
 */
public class Room
{
    /**
     * Nom de la pièce.
     */
    private String aName;
    /**
     * Description de la pièce.
     */
    private String aDescription;
    /**
     * Hashmap des sorties disponibles dans le jeu.
     */
    private HashMap<String, Door> aExits;
    /**
     * ItemList des objets disponibles dans la pièce.
     */
    private ItemList aItems;
    /**
     * Nom de l'image représentant la pièce.
     */
    private String aImageName;
    /**
     * Pnj associé à la pièce.
     */
    private Character aCharacter;
    
    /**
     * Constructeur
     * Initialise une pièce avec un nom, une description et une image.
     * @param pName le nom de la pièce.
     * @param pDescription la chaine décrivant la pièce.
     * @param pImage le nom de l'image associée à la pièce.
     */
    public Room (final String pName, final String pDescription, final String pImage)
    {
        this.aName = pName;
        this.aDescription = pDescription;
        this.aExits = new HashMap<>();
        this.aItems = new ItemList();
        this.aImageName = pImage;
        this.aCharacter = null;
    } // Room()
    
    /**
     * Récupère le nom de la pièce.
     * @return le nom de la pièce.
     */
    public String getName()
    {
        return this.aName;
    } // getName()
    
    /**
     * Récupère la sortie correspondant à la direction donnée.
     * @param pDirection chaine indiquant la direction souhaitée
     * @return la pièce correspondante à la direction ou null si il n'y a
     * pas de sortie ou que la porte soit verrouillée.
     */
    public Room getExit (final String pDirection)
    {
        Door vDoor = this.aExits.get(pDirection);
        if (vDoor == null || vDoor.isLocked()) {
            return null;
        }
        return vDoor.getDestination();
    } // getExit()
    
    /**
     * Récupère une liste des pièces accessibles à partir de cette pièces.
     * @return une liste contenant les pièces adjacentes.
     */
    public ArrayList<Room> getExitRooms()
    {
        ArrayList<Room> vExitRooms = new ArrayList<>();
        for (Door vDoor : this.aExits.values()) {
            vExitRooms.add(vDoor.getDestination());
        }
        return vExitRooms;
    } // getExitRooms()
    
    /**
     * Renvoie une chaine de caractère indiquant les sorties disponibles
     * de la pièce.
     * @return une chaine listant toute les directions accessibles.
     */
    public String getExitString()
    {
        StringBuilder vReturnString = new StringBuilder("Sorties :");
        for (String vS : this.aExits.keySet()) {
            vReturnString.append(" " + vS);
        }
        return vReturnString.toString();
    } // getExitString()
    
    /**
     * Récupère la porte dans la direction spécifiée.
     * @param pDirection la direction de la porte à récupérer.
     * @return la porte correspondante, ou null si aucune porte n'existe
     * dans cette direction.
     */
    public Door getDoor (final String pDirection)
    {
        return this.aExits.get(pDirection);
    } // getDoor()
    
    /**
     * Récupère l'objet présent dans la pièce.
     * @param pName le nom de l'pbjet.
     * @return L'objet de type Item présent dans la pièce
     * ou null s'il n'y a pas d'objet.
     */
    public Item getItem (final String pName)
    {
        return this.aItems.getItem(pName);
    } // getItem()

    /**
     * Récupère une description des objets présents dans la pièce.
     * Si aucun objet n'est présent, un message est retourné.
     * @return Une chaîne décrivant l'objet ou un message indiquant
     * qu'il n'y a pas d'objet dans la pièce.
     */
    public String getItemsString()
    {
        if (this.aItems.isEmpty()) {
            return "Pas d'objet ici.";
        }
        return "Objets présents : " + this.aItems.getItemsString();
    } // getItemsString()
    
    /**
     * Récupère la description de la pièce.
     * @return la description de la pièce.
     */
    public String getShortDescription()
    {
        return this.aDescription;
    } // getDescription()
    
    /**
     * Récupère une longue description de la pièce.
     * @return une description de la pièce, avec les sorties et la présence ou non d'un pnj.
     */
    public String getLongDescription()
    {
        String vDescription = "Vous êtes " + this.aDescription + "\n  " + this.getExitString()
        + "\n  " + this.getItemsString();
        if (this.aCharacter != null) {
            vDescription += "\n  Personnage présent : " + this.aCharacter.getName();
        }
        return vDescription;
    } // getLongDescription()
    
    /**
     * Retourne la description des objets dans la pièce.
     * @return La description de tous les objets présents.
     */
    public String getItemListDescription()
    {
        return this.aItems.getDescription();
    } // getItemListDescription()
    
    /**
     * Retourne le nom de l'image de la pièce.
     * @return une chaine décrivant le nom de l'image de la pièce.
     */
    public String getImageName()
    {
        return this.aImageName;
    } // getImageName()
    
    /**
     * Récupère le pnj associé à la pièce.
     * @return l'objet Character représentant le pnj.
     */
    public Character getCharacter()
    {
        return this.aCharacter;
    } // getCharacter()
    
    /**
     * Définit une sortie pour cette pièce.
     * @param pDirection chaine indiquant la direction de la sortie.
     * @param pNeighbor Room indiquant la pièce dans la direction donnée.
     */
    public void setExit (final String pDirection, final Room pNeighbor)
    {
        this.aExits.put(pDirection, new Door(pNeighbor, false, false, null));
    } // setExit()
    
    /**
     * Définit une trappdoor dans une direction donnée.
     * @param pDirection chaine indiquant la direction de la trappe.
     * @param pNeighbor Room indiquant la pièce vers laquelle la trappe mène.
     */
    public void setTrapDoor (final String pDirection, final Room pNeighbor)
    {
        this.aExits.put(pDirection, new Door(pNeighbor, true, false, null));
    } // setTrapDoor()
    
    /**
     * Définit une porte verrouillée pour cette pièce.
     * @param pDirection chaîne indiquant la direction de la porte.
     * @param pNeighbor Room indiquant la pièce dans la direction donnée.
     * @param pKeyName le nom de la clé nécessaire pour déverrouiller cette porte.
     */
    public void setLockedDoor(final String pDirection, final Room pNeighbor, final String pKeyName)
    {
        this.aExits.put(pDirection, new Door(pNeighbor, false, true, pKeyName));
    } // setLockedDoor()
    
    /**
     * Définit le pnj associé à cette pièce.
     * @param pCharacter l'objet Character à associer.
     */
    public void setCharacter (final Character pCharacter)
    {
        this.aCharacter = pCharacter;
    } // setCharacter()
    
    /**
     * Vérifie si la pièce spécifiée est une sortie depuis la pièce actuelle.
     * @param pRoom La pièce à vérifier.
     * @return true si la pièce est une sortie, sinon false.
     */
    public boolean isExit (final Room pRoom)
    {
        for (Door vDoor : this.aExits.values()) {
            if (vDoor.getDestination() == pRoom) {
                return true;
            }
        }
        return false;
    } // isExit()
    
    /**
     * Ajoute un objet à la pièce.
     * @param pItem Objet à ajouter.
     */
    public void addItem (final Item pItem)
    {
        this.aItems.addItem(pItem);
    } // addItem
    
    /**
     * Retire un objet de la pièce.
     * @param pItem objet à retirer.
     * @return l'objet retiré de la pièce.
     */
    public Item removeItem (final String pItem)
    {
        return this.aItems.removeItem(pItem);
    } // removeItem()
    
    /**
     * Vérifie si un objet est présent dans la pièce.
     * @param pItemName le nom de l'objet à vérifier.
     * @return true si l'objet est présent, false sinon.
     */
    public boolean hasItem (final String pItemName)
    {
        return this.aItems.hasItem(pItemName);
    } // hasItem()
    
    /**
     * Vérifie si un pnj est présent dans la pièce.
     * @return true si un personnage est présent, false sinon.
     */
    public boolean hasCharacter() {
        return this.aCharacter != null;
    } // hasCharacter()
    
} // Room
