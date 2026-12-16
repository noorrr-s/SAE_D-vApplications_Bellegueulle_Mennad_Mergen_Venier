package Vue;

import Controleur.ControleurImport;
import Modele.DiagrammeModele;
import Modele.Introspection;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.ToolBar;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
        DiagrammeModele modele = new DiagrammeModele();
        Introspection introspection = new Introspection();

        VueDiagramme vueDiagramme = new VueDiagramme(modele);
        ControleurImport controleurImport = new ControleurImport(modele, introspection, primaryStage);

        Button btnImporter = new Button("Importer un package");
        btnImporter.setOnAction(controleurImport::handle);

        BorderPane racine = new BorderPane();
        racine.setTop(new ToolBar(btnImporter));
        racine.setCenter(new ScrollPane(vueDiagramme));

        primaryStage.setTitle("SAE 3.01 - Diagramme de Classes");
        primaryStage.setScene(new Scene(racine, 1000, 700));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}