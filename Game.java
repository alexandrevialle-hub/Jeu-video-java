/**
 * Classe Game - le moteur du jeu d'aventure Zuul.
 * Cette classe initialise le jeu et exécute ensuite une boucle de lecture et
 * d'exécution des commandes. Elle contient également le code qui implémante
 * les commandes de l'utilisateur
 *
 * @author Alexandre Vialle
 * @version 2025.04.08
 */
public class Game
{
    /**
     * Interface utilisateur pour interagir avec le joueur.
     */
    private UserInterface aGui;
    /**
     * Moteur du jeu qui gère la logique et l'état du jeu.
     */
    private GameEngine aEngine;

    /**
     * Constructeur
     * Crée le jeu et initialise sa carte interne.
     * Créez l'interface et établissez le lien avec celle-ci.
     */
    public Game() 
    {
        this.aEngine = new GameEngine();
        this.aGui = new UserInterface(this.aEngine);
        this.aEngine.setGUI(this.aGui);
    } // Game()
} // Game
