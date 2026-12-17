package Vue.Relations.TypeRelation;

import Modele.Relations.RelationModele;
import Vue.Relations.VueRelation;
import javafx.scene.shape.Line;
import javafx.scene.text.Text;

public class VueAssociation extends VueRelation {
    public VueAssociation(RelationModele relation, double x1, double y1, double x2, double y2) {
        super(relation, x1, y1, x2, y2);
    }

    @Override
    protected void dessiner(double x1, double y1, double x2, double y2) {
        getChildren().add(creerLigne(x1, y1, x2, y2));

        double[] pointes = calculerPointes(x2, y2, Math.atan2(y2 - y1, x2 - x1));
        Line aile1 = creerLigne(x2, y2, pointes[0], pointes[1]);
        Line aile2 = creerLigne(x2, y2, pointes[2], pointes[3]);
        getChildren().addAll(aile1, aile2);

        String multiplicite = relation.getMultiplicite();
        if (multiplicite != null && !multiplicite.isEmpty()) {
            getChildren().add(new Text(x2 - 20, y2 - 10, multiplicite));
        }
    }
}
