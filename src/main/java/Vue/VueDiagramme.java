package Vue;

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

    public VueDiagramme(DiagrammeModele modele) {
        this.modele = modele;
        this.modele.enregistrerObservateur(this);
        actualiser(this.modele);// Afficher la vue initiale
        initMenu();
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

            int nbLignes = 1 + classe.getAttributs().size()
                             + classe.getConstructeurs().size()
                             + classe.getMethodes().size();
            double hauteurEstimee = 40 + nbLignes * 20;

            if (x > 20 && x + 250 > 770) {
                x = 20;
                y += hauteurLigneMax + 30;
                hauteurLigneMax = 0;
            }

            vueClasse.setLayoutX(x);
            vueClasse.setLayoutY(y);
            getChildren().add(vueClasse);

            hauteurLigneMax = Math.max(hauteurLigneMax, hauteurEstimee);
            x += 250;
        }
    }

    private void initMenu() {
        ContextMenu menu = new ContextMenu();

        MenuItem ajouterClasse = new MenuItem("Ajouter une classe");

        ajouterClasse.setOnAction(event -> ajouterNouvelleClasse());

        menu.getItems().add(ajouterClasse);

        setOnMouseClicked(event -> {
            if (event.getButton() == MouseButton.SECONDARY) {
                menu.show(this, event.getScreenX(), event.getScreenY());
            }
        });
    }

    private void ajouterNouvelleClasse() {
        TextInputDialog dialog = new TextInputDialog();

        dialog.setTitle("Ajouter une classe");
        dialog.setHeaderText("Nouvelle classe");
        dialog.setContentText("Nom de la classe :");

        Optional<String> resultat = dialog.showAndWait();

        if (resultat.isPresent()) {
            String nom = resultat.get();
            ClasseModele classe = new ClasseModele(nom);
            this.modele.ajouterClasse(classe);
        }
    }
}
