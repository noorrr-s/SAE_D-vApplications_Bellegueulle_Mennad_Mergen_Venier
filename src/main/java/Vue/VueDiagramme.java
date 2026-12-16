package Vue;
import Modele.ClasseModele;
import Modele.DiagrammeModele;
import javafx.scene.layout.Pane;

public class VueDiagramme extends Pane {

    private DiagrammeModele modele;

    public VueDiagramme(DiagrammeModele modele) {
        this.modele = modele;
        actualiser();
    }
    public void actualiser() {
        getChildren().clear(); //recréer une nouvelle vue à chaque fois que le modèle change

        double x = 20; // Position initiale pour la première classe
        double y = 20;

        for (ClasseModele classe : modele.getClasses()) {
            VueClasse vueClasse = new VueClasse(classe);
            vueClasse.setLayoutX(x);
            vueClasse.setLayoutY(y);
            getChildren().add(vueClasse);
            x += 250; // Déplacement horizontal pour la prochaine classe
            if (x > 750) { // Si on dépasse la largeur de la fenêtre on passe va la ligne suivante
                x = 20; // Réinitialiser la position horizontale
                y += 220; // Déplacement vertical pour la prochaine classe
            }
        }
    }
}



