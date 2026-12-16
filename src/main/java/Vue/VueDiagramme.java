package Vue;

import Modele.ClasseModele;
import Modele.DiagrammeModele;
import Modele.Observateur;
import Modele.Sujet;
import javafx.scene.layout.Pane;

public class VueDiagramme extends Pane implements Observateur {

    private DiagrammeModele modele;

    public VueDiagramme(DiagrammeModele modele) {
        this.modele = modele;
        this.modele.enregistrerObservateur(this);
        actualiser(this.modele); // Afficher la vue initiale
    }

    @Override
    public void actualiser(Sujet o) {
        getChildren().clear(); // Effacer les anciennes vues de classes

        double x = 20;
        double y = 20;

        for (ClasseModele classe : modele.getClasses()) {
            VueClasse vueClasse = new VueClasse(classe);
            vueClasse.setLayoutX(x);
            vueClasse.setLayoutY(y);
            getChildren().add(vueClasse);

            x += 250; // Déplacer la prochaine classe vers la droite
            if (x > 750) { // Si on dépasse la largeur de la fenêtre, on passe à la ligne suivante
                x = 20; // Réinitialiser la position
                y += 220;
            }
        }
    }
}