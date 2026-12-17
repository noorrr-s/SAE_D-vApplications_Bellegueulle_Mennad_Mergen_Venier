package Controleur;

import Modele.*;
import Modele.Relations.RelationModele;
import javafx.event.*;
import javafx.scene.control.Alert;
import javafx.stage.DirectoryChooser;
import javafx.stage.Stage;
import java.io.File;

public class ControleurImport {

    private DiagrammeModele modele;
    private Introspection introspection;
    private Stage stage;

    public ControleurImport(DiagrammeModele modele, Introspection introspection, Stage stage) {
        this.modele = modele;
        this.introspection = introspection;
        this.stage = stage;
    }

    public void handle(ActionEvent event) {
        DirectoryChooser chooser = new DirectoryChooser();
        chooser.setTitle("Choisir le dossier racine des .class");
        File dossier = chooser.showDialog(stage);

        if (dossier == null) {
            return;
        }

        try {
            DiagrammeModele resultat = introspection.analyserPackage(dossier);
            for (ClasseModele c : resultat.getClasses()) {
                modele.ajouterClasse(c);
            }
            for (RelationModele relation : resultat.getRelations()) {
                modele.ajouterRelation(relation);
            }
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR,"Erreur lors de l'import : " + e.getMessage());
            alert.showAndWait();
        }
    }
}