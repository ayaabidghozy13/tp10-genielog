package animation;

import bandeau.Bandeau;
import java.awt.Color;

/**
 * Fait défiler une séquence de couleurs de texte.
 */
public class EffetCouleurs implements Effet {

    @Override
    public void jouerAvec(Bandeau bandeau) {
        bandeau.setMessage("Changement de couleurs...");
        Color couleurInitiale = bandeau.getForeground();
        
        bandeau.setForeground(Color.CYAN);
        bandeau.sleep(250);
        bandeau.setForeground(Color.MAGENTA);
        bandeau.sleep(250);
        bandeau.setForeground(Color.GREEN);
        bandeau.sleep(250);
        
        bandeau.setForeground(couleurInitiale); // Réinitialisation
    }
}