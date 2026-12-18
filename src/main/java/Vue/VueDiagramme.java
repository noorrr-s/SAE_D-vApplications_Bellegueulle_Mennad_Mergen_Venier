package Vue;

import Controleur.ControleurDeplacement;
import Modele.ClasseModele;
import Modele.DiagrammeModele;
import Modele.Observateur;
import Modele.Sujet;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.TextInputDialog;
import javafx.scene.input.MouseButton;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.Pane;

import java.util.Optional;

public class VueDiagramme extends Pane implements Observateur {

    private DiagrammeModele modele;
    private ControleurDeplacement controleurDeplacement;

    public VueDiagramme(DiagrammeModele modele) {
        this.modele = modele;
        this.controleurDeplacement = new ControleurDeplacement(this);
        this.modele.enregistrerObservateur(this);

        // Désélectionner quand on clique dans le vide
        this.setOnMousePressed(event -> controleurDeplacement.toutDeselectionner());

        actualiser(this.modele); // Afficher la vue initiale
    }

    @Override
    public void actualiser(Sujet o) {
        getChildren().clear(); // Effacer les anciennes vues de classes

        double x = 20;
        double y = 20;
        double hauteurLigneMax = 0;

        for (ClasseModele classe : modele.getClasses()) {
            VueClasse vueClasse = new VueClasse(classe);
            vueClasse.setPrefWidth(240);

            if (classe.aUnePosition()) {
                vueClasse.setLayoutX(classe.getX());
                vueClasse.setLayoutY(classe.getY());
            } else {
                int nbLignes = 1 + classe.getAttributs().size()
                        + classe.getConstructeurs().size()
                        + classe.getMethodes().size();
                double hauteurEstimee = 40 + nbLignes * 20;

                if (x > 20 && x + 250 > 770) {
                    x = 20;
                    y += hauteurLigneMax + 30;
                    hauteurLigneMax = 0;
                }

                classe.setPosition(x, y);
                vueClasse.setLayoutX(x);
                vueClasse.setLayoutY(y);

                hauteurLigneMax = Math.max(hauteurLigneMax, hauteurEstimee);
                x += 250;
            }

            controleurDeplacement.attacher(vueClasse);
            getChildren().add(vueClasse);
        }
    }
}
