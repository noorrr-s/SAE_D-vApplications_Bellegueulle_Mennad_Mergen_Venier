package Controleur;

import Vue.VueClasse;
import Vue.VueDiagramme;
import javafx.scene.Node;

public class ControleurDeplacement {

    private final VueDiagramme vueDiagramme;

    public ControleurDeplacement(VueDiagramme vueDiagramme) {
        this.vueDiagramme = vueDiagramme;
    }

    public void attacher(VueClasse vueClasse){
        final double[] decalage = new double[2]; // Tableau pour stocker le décalage initial entre la souris et la position de la classe

        vueClasse.setOnMousePressed(event -> {
            toutDeselectionner();
            vueClasse.setSelectionnee(true);
            vueClasse.toFront();

            decalage[0] = event.getSceneX() - vueClasse.getLayoutX();
            decalage[1] = event.getSceneY() - vueClasse.getLayoutY();
            event.consume();
        });

        vueClasse.setOnMouseDragged(event -> {
            double newX = Math.max(0, event.getSceneX() - decalage[0]); // Calculer la nouvelle position X en tenant compte du décalage
            double newY = Math.max(0, event.getSceneY() - decalage[1]);
            vueClasse.setLayoutX(newX);
            vueClasse.setLayoutY(newY);
            event.consume();
        });

        vueClasse.setOnMouseReleased(event -> {
            vueClasse.getClasse().setPosition(vueClasse.getLayoutX(), vueClasse.getLayoutY()); // Mettre à jour la position dans le modèle
            event.consume();
        });
    }

    public void toutDeselectionner() {
        for (Node node : vueDiagramme.getChildren()) {
            if (node instanceof VueClasse) {
                ((VueClasse) node).setSelectionnee(false);
            }
        }
    }
}
