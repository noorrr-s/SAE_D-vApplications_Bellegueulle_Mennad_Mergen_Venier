package Vue.Relations;

import Modele.Relations.RelationModele;
import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;

public abstract class VueRelation extends Group {
    protected final RelationModele relation;

    protected VueRelation(RelationModele relation, double x1, double y1, double x2, double y2) {
        this.relation = relation;
        mettreAJour(x1, y1, x2, y2);
    }

    public final void mettreAJour(double x1, double y1, double x2, double y2) {
        getChildren().clear();
        dessiner(x1, y1, x2, y2);
    }

    protected abstract void dessiner(double x1, double y1, double x2, double y2);

    protected Line creerLigne(double x1, double y1, double x2, double y2) {
        Line ligne = new Line(x1, y1, x2, y2);
        ligne.setStroke(Color.BLACK);
        ligne.setStrokeWidth(1.5);
        return ligne;
    }

    protected double[] calculerPointes(double x2, double y2, double angle) {
        double taille = 12;
        double ax = x2 - taille * Math.cos(angle - Math.PI / 6);
        double ay = y2 - taille * Math.sin(angle - Math.PI / 6);
        double bx = x2 - taille * Math.cos(angle + Math.PI / 6);
        double by = y2 - taille * Math.sin(angle + Math.PI / 6);
        return new double[]{ax, ay, bx, by};
    }

    protected Polygon creerTriangle(double x2, double y2, double[] pointes) {
        Polygon triangle = new Polygon(x2, y2, pointes[0], pointes[1], pointes[2], pointes[3]);
        triangle.setFill(Color.WHITE);
        triangle.setStroke(Color.BLACK);
        triangle.setStrokeWidth(1.5);
        return triangle;
    }
}
