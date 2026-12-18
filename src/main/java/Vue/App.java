package Vue;

import Controleur.*;
import Modele.DiagrammeModele;
import Modele.Introspection;
import javafx.application.Application;
import javafx.geometry.Side;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class App extends Application {

    private void ajouterOnglet(TabPane tabPane, String titre) {
        DiagrammeModele modele = new DiagrammeModele();
        VueDiagramme vueDiagramme = new VueDiagramme(modele);

        ScrollPane scrollPane = new ScrollPane(vueDiagramme);
        scrollPane.setFitToWidth(true);

        Tab onglet = new Tab(titre, scrollPane);
        onglet.setUserData(modele);
        tabPane.getTabs().add(onglet);
    }

    @Override
    public void start(Stage primaryStage) {
        Introspection introspection = new Introspection();

        TabPane tabPane = new TabPane();
        tabPane.setSide(Side.BOTTOM);

        ControleurOnglet controleurOnglet = new ControleurOnglet(tabPane);
        controleurOnglet.ajouterOnglet();
        ControleurImport controleurImport = new ControleurImport(tabPane , introspection, primaryStage);

        Button btnImporter = new Button("Importer un package");
        btnImporter.setOnAction(controleurImport::handle);

        Button btnNouveau = new Button("+ Nouvel onglet");
        btnNouveau.setOnAction(controleurOnglet::handle);

        BorderPane racine = new BorderPane();
        racine.setTop(new ToolBar(btnImporter, btnNouveau));
        racine.setCenter(tabPane);

        primaryStage.setTitle("SAE 3.01 - Diagramme de Classes");
        primaryStage.setScene(new Scene(racine, 1000, 700));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}