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
        getChildren().clear();

        double x = 20;
        double y = 20;

        for (ClasseModele classe : modele.getClasses()) {
            VueClasse vueClasse = new VueClasse(classe);
            vueClasse.setLayoutX(x);
            vueClasse.setLayoutY(y);
            getChildren().add(vueClasse);
            x += 250;
            if (x > 750) {
                x = 20;
                y += 220;
            }
        }
    }
}



