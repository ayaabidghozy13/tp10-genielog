package animation;

import bandeau.Bandeau;

/**
 * Implémentation concrète de l'effet : fait effectuer une rotation complète au texte.
 */
public class EffetRotation implements Effet {

    @Override
    public void jouerAvec(Bandeau bandeau) {
        bandeau.setMessage("Rotation complète !");
        
        // Fait tourner de 0 à 2*PI radians (un tour complet)
        for (double angle = 0.0; angle <= 2 * Math.PI; angle += Math.PI / 16.0) {
            bandeau.setRotation(angle);
            bandeau.sleep(40);
        }
        
        // Réinitialise l'angle après le tour complet
        bandeau.setRotation(0.0f); 
        bandeau.sleep(500);
    }
}