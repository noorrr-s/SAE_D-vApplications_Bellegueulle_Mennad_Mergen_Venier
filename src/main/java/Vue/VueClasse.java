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

    private final ClasseModele classe;
    private boolean selectionnee = false;

    private static final String STYLE_NORMAL =
            "-fx-background-color: white; -fx-border-color: #333333; -fx-border-width: 1.5; -fx-border-radius: 4; -fx-background-radius: 4;";
    private static final String STYLE_SELECTION =
            "-fx-background-color: #eef6ff; -fx-border-color: #1976d2; -fx-border-width: 2.5; -fx-border-radius: 4; -fx-background-radius: 4;";


    public VueClasse(ClasseModele classe) {
        this.classe = classe;
        setStyle(STYLE_NORMAL);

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

    public ClasseModele getClasse() {
        return classe;
    }
    public boolean isSelectionnee() {
        return selectionnee;
    }
    public void setSelectionnee(boolean selectionnee) {
        this.selectionnee = selectionnee;
        setStyle(selectionnee ? STYLE_SELECTION : STYLE_NORMAL);
    }

}