import java.util.HashMap;
import java.util.Set;
import java.util.Collection;

/**
 * Classe représentant une liste d'objets disponibles dans le jeu.
 *
 * @author Alexandre Vialle
 * @version 2025.05.11
 */
public class ItemList
{
    /**
     * Hashmap des objets disponibles dans le jeu.
     */
    private final HashMap<String, Item> aItems;
    
    /**
     * Constructeur qui initialise la liste vide.
     */
    public ItemList()
    {
        this.aItems = new HashMap<>();
    } // ItemList()
    
    /**
     * Retourne un objet à partir de son nom.
     * @param pItemName Le nom de l’objet.
     * @return L’objet de type Item ou null s’il n’existe pas.
     */
    public Item getItem (final String pItemName)
    {
        return this.aItems.get(pItemName.toLowerCase());
    } // getItem()
    
    /**
     * Retourne les noms de tous les objets.
     * @return Un ensemble contenant les noms des objets.
     */
    public Set<String> getItemNames()
    {
        return this.aItems.keySet();
    }
    
    /**
     * Retourne tous les objets.
     * @return Une collection d’objets Item.
     */
    public Collection<Item> getItems()
    {
        return this.aItems.values();
    }
    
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
        
        StringBuilder vItems = new StringBuilder("Objets présents :");
        for (String vName : this.aItems.keySet()) {
            vItems.append(" ").append(vName);
        }
        return vItems.toString();
    } // getItemsString()
    
    /**
     * Récupère la description complète de tous les objets de la liste avec leur prix.
     * @return une chaine contenant les noms et les prix de tous les objets.
     */
    public String getDescription()
    {
        if (this.aItems.isEmpty()) {
            return "aucun objet.";
        }
        
        StringBuilder vDescription = new StringBuilder();
        for (Item vItem : this.aItems.values()) {
            vDescription.append(vItem.getName()).append("(").append(vItem.getPrice()).append(")\n");
        }
        return vDescription.toString();
    } // getDescription()
    
    /**
     * Calcule et retourne le prix total des objets dans la liste.
     * @return le prix total des objets.
     */
    public int getTotalPrice()
    {
        int vTotal = 0;
        for (Item vItem : this.aItems.values()) {
            vTotal += vItem.getPrice();
        }
        return vTotal;
    }
    
    /**
     * Ajoute un objet à la liste.
     * @param pItem L'objet à ajouter.
     */
    public void addItem (final Item pItem)
    {
        this.aItems.put(pItem.getName().toLowerCase(), pItem);
    } // addItem()
    
    /**
     * Retire un objet de la liste par son nom.
     * @param pItemName Le nom de l’objet.
     * @return L’objet retiré ou null s’il n’était pas présent.
     */
    public Item removeItem (final String pItemName)
    {
        return this.aItems.remove(pItemName.toLowerCase());
    } // removeItem()
    
    /**
     * Vérifie si un objet est présent dans la liste.
     * @param pItemName Le nom de l’objet à vérifier.
     * @return true si l’objet est présent, false sinon.
     */
    public boolean hasItem (final String pItemName)
    {
        return this.aItems.containsKey(pItemName.toLowerCase());
    } // hasItem()
    
    /**
     * Vérifie si la liste est vide.
     * @return true si vide, sinon false.
     */
    public boolean isEmpty()
    {
        return this.aItems.isEmpty();
    }
    
} // ItemList()
