package Controleur;

import Modele.*;
import javafx.event.*;
import javafx.scene.control.Alert;
import javafx.scene.control.*;
import javafx.stage.DirectoryChooser;
import javafx.stage.Stage;
import java.io.File;

public class ControleurImport {

    private TabPane tab;
    private Introspection introspection;
    private Stage stage;

    public ControleurImport(TabPane tabPane, Introspection introspection, Stage stage) {
        this.tab = tabPane;
        this.introspection = introspection;
        this.stage = stage;
    }

    public void handle(ActionEvent event) {
        // onglet actuellement affiche
        Tab ongletActif = tab.getSelectionModel().getSelectedItem();
        if (ongletActif == null) return;

        // on chope le DiagrammeModele qu on avait stocke
        DiagrammeModele modele = (DiagrammeModele) ongletActif.getUserData();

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
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR,"Erreur lors de l'import : " + e.getMessage());
            alert.showAndWait();
        }
    }
}