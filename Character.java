/**
 * Cette classe représente un personnage non joueur (pnj) dans le jeu avec des
 * attributs tels que son nom, ses dialogues et l'objet qu'il peut offrir et/ou recevoir.
 *
 * @author Alexandre Vialle
 * @version 2025.05.21
 */
public class Character
{
    /**
     * Le nom du pnj.
     */
    private String aName;
    /**
     * Le texte de dialogue du pnj.
     */
    private String aDialog;
    /**
     * L'objet que le pnj souhaite recevoir.
     */
    private Item aRequiredItem;
    /**
     * L'objet que le joueur peut offrir au pnj.
     */
    private Item aGiftItem;
    /**
     * Le texte de réponse du pnj.
     */
    private String aResponse;
    /**
     * Indique si le pnj a été aidé.
     */
    private boolean aHelped;
    
    /**
     * Constructeur
     * Initialise un personnage avec ses caractéristiques.
     * @param pName le nom du pnj.
     * @param pDialog le texte de dialogue du pnj.
     * @param pRequiredItem l'objet que le pnj souhaite recevoir.
     * @param pGiftItem l'objet que le pnj peut offrir.
     * @param pResponse le texte de réponse du pnj.
     */
    public Character (final String pName, final String pDialog, final Item pRequiredItem, final Item pGiftItem, final String pResponse)
    {
        this.aName = pName;
        this.aDialog = pDialog;
        this.aRequiredItem = pRequiredItem;
        this.aGiftItem = pGiftItem;
        this.aResponse = pResponse;
        this.aHelped = false;
    } // Character()

    /**
     * Récupère le nom du pnj.
     * @return le nom du pnj.
     */
    public String getName()
    {
        return this.aName;
    } // getName()
    
    /**
     * Récupère le texte d'aide du pnj.
     * @return le texte d'aide du pnj.
     */
    public String getResponse()
    {
        return this.aResponse;
    } // getResponse()
    
    /**
     * Récupère le dialogue du pnj.
     * @return le dialogue du pnj.
     */public String talk()
    {
        return this.aDialog;
    } // talk()
    
    /**
     * Donne un objet au joueur.
     * @return l'objet cadeau ou null si aucun objet n'est disponible.
     */
    public Item giveGift()
    {
        Item vGift = this.aGiftItem;
        this.aGiftItem = null;
        return vGift;
    } // giveGift()
    
    /**
     * Vérifie si le pnj a un cadeau à offrir.
     * @return true si un cadeau est disponible, sinon false.
     */
    public boolean hasGift()
    {
        return this.aGiftItem != null;
    } // hasGift()
    
    /**
     * Reçoit un objet du joueur.
     * @param pItem l'objet à donner
     * @return true si l'objet est accepté, sinon false.
     */
    public boolean receiveItem (Item pItem)
    {
        if (this.aRequiredItem != null && this.aRequiredItem.getName().equals(pItem.getName())) {
            this.aHelped = true;
            return true;
        }
        else {
            return false;
        }
    } // receiveItem
    
} // Character()
