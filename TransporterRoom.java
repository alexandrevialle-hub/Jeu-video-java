import java.util.Random;

/**
 * Cette classe repésente une salle spéciale dans le jeu qui téléporte le
 * joueur aléatoirement vers une autre pièce.
 *
 * @author Alexandre Vialle
 * @version 2025.05.20
 */

public class TransporterRoom extends Room
{
    /**
     * Instance de RoomRandomizer utilisée pour choisir une pièce aléatoire.
     */
    private RoomRandomizer aRandomizer;
    /**
     * Variable statique qui stocke la prochaine pièce à visiter.
     */
    private static Room aNextRoom = null;
    
    /**
     * Constructeur
     * Initialise une pièce avec un nom, une description, une image et un
     * randomizer pour générer une pièce aléatoire.
     * @param pName le nom de la pièce.
     * @param pDescription la chaine décrivant la pièce.
     * @param pImage le nom de l'image associée à la pièce.
     * @param pRandomizer l'instance de RoomRandomizer pour générer des pièces aléatoires.
     */
    public TransporterRoom (final String pName, final String pDescription, final String pImage, final RoomRandomizer pRandomizer)
    {
        super(pName, pDescription, pImage);
        this.aRandomizer = pRandomizer;
    } // TransporterRoom()
    
    /**
     * Récupère la pièce suivante à visiter si une pièce a été définie comme prochaine.
     * Sinon récupère une pièce aléatoire, indépendante du paramètre de direction.
     * @param pDirection chaine indiquant la direction ignorée.
     * @return la pièce suivante ou une pièce aléatoire si aucune n'est définie.
     */
    @Override
    public Room getExit (final String pDirection)
    {
        if (this.aNextRoom != null) {
            Room vRoom = this.aNextRoom;
            this.aNextRoom = null;
            return vRoom;
        }
        return this.findRandomRoom();
    } // getExit()
    
    /**
     * Définit la prochaine pièce à visiter.
     * @param pRoom la pièce à définir comme prochaine destination.
     */
    public static void setNextRoom(final Room pRoom)
    {
        aNextRoom = pRoom;
    } // setNextRoom()
    
    /**
     * Choix d'une pièce aléatoire.
     * @return une pièce aléatoire.
     */
    private Room findRandomRoom()
    {
        return this.aRandomizer.getRandomRoom();
    } // findRandomRoom()
    
    /**
     * Renvoie une chaine de caractère indiquant les sorties disponibles
     * de la pièce.
     * @return une chaine listant toute les directions accessibles.
     */
    @Override
    public String getExitString() {
        return "Sorties : ???";
    } // getExitString()
    
} // TransporterRoom()
