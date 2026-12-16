package Vue;

import Modele.Relations.RelationModele;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.text.Text;

public class VueRelation extends Group {
    private RelationModele relation;

    public VueRelation(RelationModele relation, double x1, double y1, double x2, double y2) {
        this.relation = relation;
        dessiner(x1, y1, x2, y2);
    }

    private void dessiner(double x1, double y1, double x2, double y2) {
        getChildren().clear();

        Line ligne = new Line(x1, y1, x2, y2);
        ligne.setStroke(Color.BLACK);
        ligne.setStrokeWidth(1.5);

        double angle = Math.atan2(y2 - y1, x2 - x1);
        double taille = 12;

        // Points des deux ailes de la flèche
        double ax = x2 - taille * Math.cos(angle - Math.PI / 6);
        double ay = y2 - taille * Math.sin(angle - Math.PI / 6);
        double bx = x2 - taille * Math.cos(angle + Math.PI / 6);
        double by = y2 - taille * Math.sin(angle + Math.PI / 6);

        switch (relation.getType()) {
            case HERITAGE:
                getChildren().add(ligne);
                getChildren().add(creerTriangle(x2, y2, ax, ay, bx, by));
                break;

            case IMPLEMENTATION:
                ligne.getStrokeDashArray().addAll(6.0, 4.0);
                getChildren().add(ligne);
                getChildren().add(creerTriangle(x2, y2, ax, ay, bx, by));
                break;

            case ASSOCIATION:
                getChildren().add(ligne);
                Line l1 = new Line(x2, y2, ax, ay);
                Line l2 = new Line(x2, y2, bx, by);
                getChildren().addAll(l1, l2);

                if (relation.getMultiplicite() != null && !relation.getMultiplicite().isEmpty()) {
                    Text mult = new Text(x2 - 20, y2 - 10, relation.getMultiplicite());
                    getChildren().add(mult);
                }
                break;
        }
    }

    private Polygon creerTriangle(double x2, double y2, double ax, double ay, double bx, double by) {
        Polygon triangle = new Polygon(x2, y2, ax, ay, bx, by);
        triangle.setFill(Color.WHITE);
        triangle.setStroke(Color.BLACK);
        triangle.setStrokeWidth(1.5);
        return triangle;
    }

    public void mettreAJour(double x1, double y1, double x2, double y2) {
        dessiner(x1, y1, x2, y2);
    }
}
