import java.util.Random;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Cette classe fournit une Room aléatoire.
 *
 * @author Alexandre Vialle
 * @version 2025.05.19
 */
public class RoomRandomizer
{
    /**
     * Liste des pièces disponibles pour la randomisation.
     */
    private ArrayList<Room> aRoomList;
    /**
     * // Instance de Random pour générer des nombres aléatoires.
     */
    private Random aRandom;

    /**
     * Constructeur de la classe RoomRandomizer.
     * Initialise une liste de pièces à partir d'une HashMap de pièces.
     * @param pRoomsMap la map contenant les pièces à randomiser.
     */
    public RoomRandomizer (final HashMap<String, Room> pRoomsMap)
    {
        this.aRoomList = new ArrayList<>(pRoomsMap.values());
        this.aRandom = new Random();
    } // RoomRandomizer()

    /**
     * Récupère une pièce aléatoire à partir de la liste.
     * @return une pièce choisie au hasard dans la liste.
     */
    public Room getRandomRoom()
    {
        int vIndex = this.aRandom.nextInt(this.aRoomList.size());
        return this.aRoomList.get(vIndex);
    } // getRandomRoom()
    
} // RoomRandomizer()
