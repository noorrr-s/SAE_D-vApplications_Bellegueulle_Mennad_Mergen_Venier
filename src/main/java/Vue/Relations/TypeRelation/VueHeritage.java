package Vue.Relations.TypeRelation;

import Modele.Relations.RelationModele;
import Vue.Relations.VueRelation;
import javafx.scene.shape.Line;

public class VueHeritage extends VueRelation {
    public VueHeritage(RelationModele relation, double x1, double y1, double x2, double y2) {
        super(relation, x1, y1, x2, y2);
    }

    @Override
    protected void dessiner(double x1, double y1, double x2, double y2) {
        Line ligne = creerLigne(x1, y1, x2, y2);
        double[] pointes = calculerPointes(x2, y2, Math.atan2(y2 - y1, x2 - x1));
        getChildren().addAll(ligne, creerTriangle(x2, y2, pointes));
    }
}
