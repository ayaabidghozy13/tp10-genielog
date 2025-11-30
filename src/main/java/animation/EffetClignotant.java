package animation;

import bandeau.Bandeau;
import java.awt.Color;

/**
 * Implémentation concrète de l'effet : fait clignoter le fond du bandeau.
 */
public class EffetClignotant implements Effet {

    @Override
    public void jouerAvec(Bandeau bandeau) {
        bandeau.setMessage("Clignotement du fond");
        Color couleurInitiale = bandeau.getBackground();

        bandeau.setBackground(Color.YELLOW);
        bandeau.sleep(200);
        bandeau.setBackground(Color.RED);
        bandeau.sleep(200);
        
        // On remet la couleur initiale à la fin de l'effet
        bandeau.setBackground(couleurInitiale);
    }
}