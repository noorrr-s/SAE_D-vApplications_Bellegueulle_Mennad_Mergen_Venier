package Controleur;

import Modele.ClasseModele;
import Modele.DiagrammeModele;
import javafx.scene.control.TextInputDialog;
import java.util.Optional;

public class ControleurDiagramme {

    private DiagrammeModele modele;

    public ControleurDiagramme(DiagrammeModele modele) {
        this.modele = modele;
    }

    public void ajouterNouvelleClasse() {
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
