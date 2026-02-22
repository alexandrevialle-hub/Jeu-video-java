import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JLabel;
import java.awt.Image;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.IOException;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.net.URL;
import javax.swing.JButton;

/**
 * Cette classe implémente une interface utilisateur graphique simple avec un 
 * champ de saisie de texte, un champ de sortie de texte et
 * une image optionnelle.
 * 
 * @author Michael Kolling + Alexandre Vialle
 * @version 1.0 (Jan 2003) DB edited (2023) + 2025.05.18
 */
public class UserInterface implements ActionListener
{
    /**
     * Moteur du jeu associé à l'interface utilisateur.
     */
    private GameEngine aEngine;
    /**
     * Fenêtre principale de l'interface utilisateur.
     */
    private JFrame aMyFrame;
    /**
     * Champ de saisie pour l'entrée utilisateur.
     */
    private JTextField aEntryField;
    /**
     * Zone de texte pour le registre des actions.
     */
    private JTextArea aLog;
     /**
     * Étiquette pour afficher l'image de la pièce.
     */
    private JLabel aImage;
    /**
     * Image affichée dans l'interface.
     */
    private BufferedImage aBufferedImage;
    /**
     * Bouton permettant d'afficher l'inventaire.
     */
    private JButton aInventoryButton;
    /**
     * Bouton pour afficher l'aide au joueur.
     */
    private JButton aHelpButton;
    
    /**
     * Constructeur
     * Un moteur de jeu (un objet traitant et exécutant les commandes du jeu)
     * est nécessaire en paramètre.
     * @param pGameEngine objet implémentant la logique du jeu. 
     */
    public UserInterface (final GameEngine pGameEngine)
    {
        this.aEngine = pGameEngine;
        this.createGUI();
    } // UserInterface()
    
    /**
     * Afficher du texte dans la zone de texte.
     * @param pText La chaine à afficher.
     */
    public void print (final String pText)
    {
        this.aLog.append(pText);
        this.aLog.setCaretPosition(this.aLog.getDocument().getLength());
    } // print()
    
    /**
     * Afficher du texte dans la zone de texte, suivi d'un saut de ligne.
     * @param pText La chaine à afficher
     */
    public void println (final String pText)
    {
        this.print(pText + "\n");
    } // println()
    
    /**
     * Affiche une image dans l'interface graphique à partir d'un fichier.
     * Cette méthode charge l'image depuis les ressources du projet, la convertit
     * en objet BufferedImage et déclenche un redessin du composant image.
     * @param pImageName l'image à afficher.
     */
    public void showImage (final String pImageName)
    {
        // Génère le chemin vers le fichier image dans les ressources
        String vImagePath = "" + pImageName;
        // Tente de localiser l'image dans le classpath
        URL vImageURL = this.getClass().getClassLoader().getResource(vImagePath);
        // Si l'image n'est pas trouvée, affiche un message d'erreur
        if (vImageURL == null) {
            System.out.println("Image non trouvée : " + vImagePath);
            this.aBufferedImage = null;
        }
        else {
            try {
                // Lecture de l'image à partir de l'URL
                this.aBufferedImage = ImageIO.read(vImageURL);
                // Redessine l'image pour afficher la nouvelle image redimensionné
                this.aImage.repaint();
            }
            catch (IOException e) {
                // Affiche une erreur si la lecture échoue
                System.out.println("Erreur de lecture de l'image : " + e.getMessage());
                this.aBufferedImage = null;
            }
        }
    } // showImage()
    
    /**
     * Activer ou désactiver la saisie dans le champ de saisie.
     * @param pOnOff booléen indiquant si la saisie doit être activée ou désactivée.
     */
    public void enable (final boolean pOnOff)
    {
        this.aEntryField.setEditable(pOnOff); // active/désactive
        if (pOnOff) { // Si la saisie est activée
            // Définit la fréquence de clignotement du curseur à 500 ms
            this.aEntryField.getCaret().setBlinkRate(500);
            // Ajoute un écouteur d'action pour réagir à l'entrée de l'utilisateur
            this.aEntryField.addActionListener(this);
        }
        else { // Si la saisie est déactivée
            // Désactive le clignotement du curseur
            this.aEntryField.getCaret().setBlinkRate(0);
            // Supprime l'écouteur d'action pour ne plus réagir à l'entrée
            this.aEntryField.removeActionListener(this);
        }
    } // enable()

    /**
     * Configurer l'interface utilisateur graphique.
     */
    private void createGUI()
    {
        this.aMyFrame = new JFrame("Malédiction sur Paris");
        this.aEntryField = new JTextField(34);
        
        this.aLog = new JTextArea();
        this.aLog.setEditable(false);
        JScrollPane vListScroller = new JScrollPane(this.aLog);
        vListScroller.setPreferredSize(new Dimension(200, 200));
        vListScroller.setMinimumSize(new Dimension(100,100));
        
        // Création du composant image avec redimensionnement dynamique
        this.aImage = new JLabel() {
            /**
             * Redessine l'image à chaque mise à jour du composant.
             * L'image est automatiquement redimensionnée pour s'adapter à
             * la taille actuelle du composant.
             * @param graphics Le contexte graphique utilisé pour dessiner l'image.
             */
            @Override
            protected void paintComponent (final Graphics g)
            {
                super.paintComponent(g); // Appelle la méthode de base pour le rendu standard
        
                if (aBufferedImage != null) {
                    // Récupère la taille actuelle de l'écran
                    int vWidth = this.getWidth();
                    int vHeight = this.getHeight();
        
                    // Redimensionne et dessine l'image en l’adaptant à l'écran
                    g.drawImage(aBufferedImage.getScaledInstance
                    (vWidth, vHeight, Image.SCALE_SMOOTH), 0, 0, vWidth, vHeight, null);
                }
            }
        };
        
        // Définit une taille initiale pour l'image
        this.aImage.setPreferredSize(new Dimension(736, 575));
        
        
        // Création du bouton "Inventaire"
        this.aInventoryButton = new JButton("Inventaire");
        this.aInventoryButton.addActionListener(this); // Ajoutez l'écouteur d'action
        
        // Créez le bouton "Aide"
        this.aHelpButton = new JButton("Aide");
        this.aHelpButton.addActionListener(this);
        this.aHelpButton.setPreferredSize(new Dimension(65,30));
        
        JPanel vInventoryPanel = new JPanel();
        vInventoryPanel.setLayout(new BorderLayout());
        vInventoryPanel.add(this.aEntryField, BorderLayout.NORTH);
        vInventoryPanel.add(this.aInventoryButton, BorderLayout.SOUTH);
        
        JPanel vHelpPanel = new JPanel();
        vHelpPanel.setLayout(new BorderLayout());
        vHelpPanel.add(this.aHelpButton, BorderLayout.EAST);
        
        JPanel vPanel = new JPanel();
        vPanel.setLayout(new BorderLayout());
        vPanel.add(this.aImage, BorderLayout.NORTH);
        vPanel.add(vHelpPanel, BorderLayout.EAST);
        vPanel.add(vListScroller, BorderLayout.CENTER);
        vPanel.add(vInventoryPanel, BorderLayout.SOUTH);
        
        this.aMyFrame.getContentPane().add(vPanel, BorderLayout.CENTER);
        
        this.aEntryField.addActionListener(this);
        
        this.aMyFrame.addWindowListener(
            new WindowAdapter() {
                @Override public void windowClosing (final WindowEvent pE)
                {
                    System.exit(0);
                }
        } );
        
        this.aMyFrame.pack(); // Redimentionne la fenêtre
        this.aMyFrame.setVisible(true);
        this.aEntryField.requestFocus(); // Met directement le curseur dans la zone de texte
    } // createGUI()
    
    /**
     * Interface ActionListener pour le champ de saisie de texte.
     * @param pE l'événement d'action déclenché par un bouton.
     */
    @Override public void actionPerformed (final ActionEvent pE) 
    {
        Object vSource = pE.getSource(); // Récupère la source de l'événement
        String vCommand = pE.getActionCommand(); // Récupère la commande associée
        if (vSource instanceof JButton) { // Vérifie si la source est un bouton
            if (vCommand.equals("Aide"))
                this.aEngine.showHelp();
            else if (vCommand.equals("Inventaire")){
                this.aEngine.showInventory();
            }
        }
        else {
            // Si ce n'est pas un bouton, c'est forcément le champ de saisie
            this.processCommand();
        }
    } // actionPerformed()
    
    /**
     * Une commande a été saisie dans le champ de saisie.  
     * Lire la commande et faire tout ce qui est nécessaire pour la traiter.
     */
    private void processCommand()
    {
        String vInput = this.aEntryField.getText();
        this.aEntryField.setText("");

        this.aEngine.interpretCommand(vInput);
    } // processCommand()
    
} // UserInterface
