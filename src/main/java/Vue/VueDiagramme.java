package Vue;

import Modele.ClasseModele;
import Modele.DiagrammeModele;
import Modele.Observateur;
import Modele.Relations.RelationModele;
import Modele.Sujet;
import Vue.Relations.FabriqueVueRelation;
import Vue.Relations.VueRelation;
import javafx.geometry.Bounds;
import javafx.scene.layout.Pane;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class VueDiagramme extends Pane implements Observateur {

    private DiagrammeModele modele;

    public VueDiagramme(DiagrammeModele modele) {
        this.modele = modele;
        this.modele.enregistrerObservateur(this);
        actualiser(this.modele); // Afficher la vue initiale
    }

    @Override
    public void actualiser(Sujet o) {
        getChildren().clear(); // Effacer les anciennes vues de classes

        HashMap<String, VueClasse> vuesParNom = new HashMap<>();
        List<VueClasse> vuesClasses = new ArrayList<>();
        double x = 20;
        double y = 20;

        for (ClasseModele classe : modele.getClasses()) {
            VueClasse vueClasse = new VueClasse(classe);
            vueClasse.autosize(); // Calculer les dimensions avant de tracer les relations.
            vueClasse.setLayoutX(x);
            vueClasse.setLayoutY(y);
            vuesParNom.put(classe.getNom(), vueClasse);
            vuesClasses.add(vueClasse);

            x += 250; // Déplacer la prochaine classe vers la droite.
            if (x > 750) { // Si on dépasse la largeur de la fenêtre, passer à la ligne suivante.
                x = 20; // Réinitialiser la position.
                y += 220;
            }
        }

        for (RelationModele relation : modele.getRelations()) {
            VueClasse source = vuesParNom.get(relation.getSource());
            VueClasse cible = vuesParNom.get(relation.getCible());
            if (source == null || cible == null || source == cible) {
                // Ignorer les relations sans extrémité visible ou reliant une classe à elle-même.
                continue;
            }

            VueRelation vueRelation = creerVueRelation(
                    relation, source.getBoundsInParent(), cible.getBoundsInParent());
            getChildren().add(vueRelation);
        }

        getChildren().addAll(vuesClasses);
    }

    private VueRelation creerVueRelation(RelationModele relation, Bounds source, Bounds cible) {
        double centreXSource = centreX(source);
        double centreYSource = centreY(source);
        double centreXCible = centreX(cible);
        double centreYCible = centreY(cible);

        if (Math.abs(centreXCible - centreXSource)
                >= Math.abs(centreYCible - centreYSource)) {
            double x1 = centreXCible > centreXSource ? source.getMaxX() : source.getMinX();
            double x2 = centreXCible > centreXSource ? cible.getMinX() : cible.getMaxX();
            return FabriqueVueRelation.creer(
                    relation, x1, centreYSource, x2, centreYCible);
        }

        double y1 = centreYCible > centreYSource ? source.getMaxY() : source.getMinY();
        double y2 = centreYCible > centreYSource ? cible.getMinY() : cible.getMaxY();
        return FabriqueVueRelation.creer(
                relation, centreXSource, y1, centreXCible, y2);
    }

    private double centreX(Bounds bounds) {
        return (bounds.getMinX() + bounds.getMaxX()) / 2;
    }

    private double centreY(Bounds bounds) {
        return (bounds.getMinY() + bounds.getMaxY()) / 2;
    }
}