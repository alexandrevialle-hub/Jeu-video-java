import java.util.ArrayList;
import java.util.Random;

/**
 * Cette classe représente un personnage non joueur (pnj) mobile dans le jeu avec
 * les mêmes attributs qu'un attribut immobile ainsi qu'une référence à sa pièce actuelle. 
 *
 * @author Akexandre Vialle
 * @version 2025.05.21
 */
public class MovingCharacter extends Character
{
    /**
     * Pièce actuelle dans laquelle se trouve le pnj.
     */
    private Room aCurrentRoom;
    
    /**
     * Constructeur
     * Initialise un personnage avec ses caractéristiques ainsi que sa pièce actuelle.
     * @param pName le nom du pnj.
     * @param pDialog le texte de dialogue du pnj.
     * @param pRequiredItem l'objet que le pnj souhaite recevoir.
     * @param pGiftItem l'objet que le pnj peut offrir.
     * @param pResponse le texte de réponse du pnj.
     * @param pCurrentRoom pièce dans laquelle se trouve le pnj.
     */
    public MovingCharacter (final String pName, final String pDialog, final Item pRequiredItem, final Item pGiftItem, final String pResponse, final Room pCurrentRoom)
    {
        super(pName, pDialog, pRequiredItem, pGiftItem, pResponse);
        this.aCurrentRoom = pCurrentRoom;
        this.aCurrentRoom.setCharacter(this); // Associe le pnj à la pièce actuelle
    } // MovingCharacter()
    
    /**
     * Fait déplacer le personnage vers une pièce adjacente choisie aléatoirement.
     */
    public void move()
    {
        if (this.aCurrentRoom == null) {
            return;
        }
        ArrayList<Room> vExits = this.aCurrentRoom.getExitRooms();
        if (vExits.isEmpty()) {
            return;
        }
        
        ArrayList<Room> vAllowedExits = new ArrayList<>();
        for (Room vRoom : vExits) {
            String vRoomName = vRoom.getName();
            if (vRoomName.equals("Tuileries") || vRoomName.equals("Champs-Elysées") 
                || vRoomName.equals("Louvre") || vRoomName.equals("Gare")) {
                vAllowedExits.add(vRoom);
            }
        }
        if (vAllowedExits.isEmpty()) {
            return;
        }
        
        // Retirer le personnage de la salle actuelle
        this.aCurrentRoom.setCharacter(null);
        // Choisir une sortie aléatoire parmi les pièces autorisées
        Random vRandom = new Random();
        Room vNewRoom = vAllowedExits.get(vRandom.nextInt(vAllowedExits.size()));
        // Mettre à jour la salle actuelle et y placer le personnage
        this.aCurrentRoom = vNewRoom;
        vNewRoom.setCharacter(this);
    } // move()
    
    /**
     * Récupère la pièce actuelle du pnj.
     * @return la pièce actuelle du pnj.
     */
    public Room getCurrentRoom()
    {
        return this.aCurrentRoom;
    } //getCurrentRoom()
    
} // MovingCharacter()
