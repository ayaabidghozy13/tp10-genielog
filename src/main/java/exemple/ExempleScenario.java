package exemple;

import animation.Effet;
import animation.EffetClignotant;
import animation.EffetRotation;
import animation.EffetZoom;
import animation.Scenario;
import bandeau.Bandeau;
import java.awt.Color;
import java.awt.Font;
import animation.EffetCouleurs;


public class ExempleScenario {

    public static void main(String[] args) {
        new ExempleScenario().demonstration();
    }

    /**
     * Construit et exécute un scénario d'animation significatif.
     */
    public void demonstration() {
          // 1. Initialisation du bandeau
        Bandeau bandeau = new Bandeau(); 
        bandeau.setMessage("Exercice POO - Scénario d'Animations");
        
        Font fontInitial = bandeau.getFont();
        Color backInitial = bandeau.getBackground();
        Color foreInitial = bandeau.getForeground();
        
        // 2. Création des effets
        Effet zoom = new EffetZoom();
        Effet clignotant = new EffetClignotant();
        Effet rotation = new EffetRotation();
        Effet couleurs = new EffetCouleurs(); // <--- NOUVEL EFFET
        
        // 3. Construction du scénario
        Scenario scenario = new Scenario();
        
        // --- Séquence du Scénario ---
        
        // 1. Message de préparation
        scenario.ajouterEffet(new Effet() {
            @Override
            public void jouerAvec(Bandeau bandeau) {
                bandeau.setMessage("Début de l'animation personnalisée...");
                bandeau.sleep(1000);
            }
        }, 1);

        // 2. Effet Zoom (1x)
        scenario.ajouterEffet(zoom, 1);
        
        // 3. NOUVEAU TEST : Effet Couleurs (3x)
        scenario.ajouterEffet(couleurs, 3);
        
        // 4. Effet Clignotant (5x)
        scenario.ajouterEffet(clignotant, 5);
        
        // 5. Effet Rotation (2x)
        scenario.ajouterEffet(rotation, 2);
        
        // 6. Message final
        scenario.ajouterEffet(new Effet() {
            @Override
            public void jouerAvec(Bandeau bandeau) {
                bandeau.setFont(new Font("Serif", Font.ITALIC, 25));
                bandeau.setForeground(Color.BLUE);
                bandeau.setBackground(Color.LIGHT_GRAY);
                bandeau.setMessage("C'est terminé !");
                bandeau.sleep(3000);
            }
        }, 1);

        // 4. Exécution
        scenario.jouer(bandeau);
        
        // 5. Fermeture
        bandeau.setFont(fontInitial);
        bandeau.setBackground(backInitial);
        bandeau.setForeground(foreInitial);
        bandeau.close();
    }
}


