package Vue.Relations.TypeRelation;

import Modele.Relations.RelationModele;
import Vue.Relations.VueRelation;
import javafx.scene.shape.Line;

public class VueImplementation extends VueRelation {
    public VueImplementation(RelationModele relation, double x1, double y1, double x2, double y2) {
        super(relation, x1, y1, x2, y2);
    }

    @Override
    protected void dessiner(double x1, double y1, double x2, double y2) {
        Line ligne = creerLigne(x1, y1, x2, y2);
        ligne.getStrokeDashArray().addAll(6.0, 4.0);
        double[] pointes = calculerPointes(x2, y2, Math.atan2(y2 - y1, x2 - x1));
        getChildren().addAll(ligne, creerTriangle(x2, y2, pointes));
    }
}
