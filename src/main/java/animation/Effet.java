package animation;

import bandeau.Bandeau;

/**
 * Interface définissant le contrat pour toute animation.
 * Elle utilise le patron de conception Strategy.
 */
public interface Effet {
    /**
     * Applique l'effet d'animation au bandeau spécifié.
     * @param bandeau Le bandeau publicitaire à animer.
     */
    void jouerAvec(Bandeau bandeau);
}