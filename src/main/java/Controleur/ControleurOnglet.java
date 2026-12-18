package Controleur;

import Modele.DiagrammeModele;
import Vue.VueDiagramme;
import javafx.event.ActionEvent;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;

public class ControleurOnglet {

    private TabPane tabPane;

    public ControleurOnglet(TabPane tabPane) {
        this.tabPane = tabPane;
    }

    public void ajouterOnglet() {
        int num = tabPane.getTabs().size() + 1;
        DiagrammeModele modele = new DiagrammeModele();
        VueDiagramme vueDiagramme = new VueDiagramme(modele);

        ScrollPane scrollPane = new ScrollPane(vueDiagramme);
        scrollPane.setFitToWidth(true);

        Tab onglet = new Tab("Diagramme " + num, scrollPane);
        onglet.setUserData(modele);

        tabPane.getTabs().add(onglet);
    }

    public void handle(ActionEvent event) {
        ajouterOnglet();
    }
}