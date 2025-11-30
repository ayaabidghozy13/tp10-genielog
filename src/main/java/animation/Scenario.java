package animation;

import bandeau.Bandeau;
import java.util.ArrayList;
import java.util.List;

/**
 * Gère une séquence d'effets d'animation et leur répétition sur un bandeau.
 * C'est le Contexte dans le patron Strategy.
 */
public class Scenario {

    /**
     * Classe interne statique pour lier un Effet à son nombre de répétitions.
     */
    private static class AssociationEffetRepetition {
        private final Effet effet;
        private final int repetitions;

        public AssociationEffetRepetition(Effet effet, int repetitions) {
            this.effet = effet;
            this.repetitions = repetitions;
        }

        public Effet getEffet() {
            return effet;
        }

        public int getRepetitions() {
            return repetitions;
        }
    }

    private final List<AssociationEffetRepetition> listeEffets = new ArrayList<>();

    /**
     * Ajoute un effet au scénario, en précisant combien de fois il doit être répété.
     * @param effet L'effet à ajouter (une implémentation de l'interface Effet).
     * @param repetitions Le nombre de fois où l'effet doit être joué (doit être > 0).
     */
    public void ajouterEffet(Effet effet, int repetitions) {
        if (repetitions > 0) {
            listeEffets.add(new AssociationEffetRepetition(effet, repetitions));
        }
    }

    /**
     * Démarre l'exécution séquentielle de tous les effets du scénario sur le bandeau spécifié.
     * @param bandeau Le bandeau publicitaire sur lequel jouer le scénario.
     */
    public void jouer(Bandeau bandeau) {
        bandeau.setMessage("--- DEBUT DU SCENARIO ---");
        bandeau.sleep(1000);

        // Parcourt la liste des associations Effet/Répétition
        for (AssociationEffetRepetition association : listeEffets) {
            Effet effetCourant = association.getEffet();
            int nbRepetitions = association.getRepetitions();

            // Exécute l'effet le nombre de fois requis
            for (int i = 0; i < nbRepetitions; i++) {
                effetCourant.jouerAvec(bandeau);
            }
        }
        
        bandeau.setMessage("--- SCENARIO TERMINE ---");
        bandeau.sleep(2000);
    }
}