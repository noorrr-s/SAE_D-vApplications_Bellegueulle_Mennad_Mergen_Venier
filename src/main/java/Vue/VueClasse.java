package Vue;

import Modele.ClasseModele;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.util.List;

public class VueClasse extends VBox {


    public VueClasse(ClasseModele classe) {

        setSpacing(4);
        setPadding(new Insets(8));
        setMinWidth(220);

        //nom de la classe
        Label lblNom = new Label(classe.getNom());
        lblNom.setFont(Font.font("System", FontWeight.BOLD, 14));
        lblNom.setMaxWidth(Double.MAX_VALUE);
        lblNom.setAlignment(Pos.CENTER);

        getChildren().addAll(lblNom, new Separator());
        afficherElement(classe.getAttributs());

        getChildren().add(new Separator());
        afficherElement(classe.getConstructeurs());
        afficherElement(classe.getMethodes());
    }


    private void afficherElement(List<?> elements) {
        for (Object elem : elements) {
            Label label = new Label(elem.toString());
            getChildren().add(label);
        }
    }

}