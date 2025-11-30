package animation;

import bandeau.Bandeau;
import java.awt.Font;

/**
 * Implémentation concrète de l'effet : fait grossir le texte.
 */
public class EffetZoom implements Effet {

    @Override
    public void jouerAvec(Bandeau bandeau) {
        bandeau.setMessage("Zoom sur le texte...");
        bandeau.sleep(500);
        
        // Fait varier la taille de la police de 5 à 60
        for (int i = 5; i < 60; i += 5) {
            bandeau.setFont(new Font("Dialog", Font.BOLD, i));
            bandeau.sleep(80);
        }
        bandeau.sleep(500);
        
        // Réinitialisation de la taille pour l'effet suivant
        bandeau.setFont(new Font("Dialog", Font.PLAIN, 15));
    }
}