package Vue.Relations;

import Modele.Relations.RelationModele;
import Modele.Relations.TypeRelation;
import Vue.Relations.TypeRelation.VueAssociation;
import Vue.Relations.TypeRelation.VueHeritage;
import Vue.Relations.TypeRelation.VueImplementation;

public final class FabriqueVueRelation {
    private FabriqueVueRelation() {
    }

    public static VueRelation creer(
            RelationModele relation,
            double x1,
            double y1,
            double x2,
            double y2
    ) {
        TypeRelation type = relation.getType();
        switch (type) {
            case HERITAGE:
                return new VueHeritage(relation, x1, y1, x2, y2);
            case IMPLEMENTATION:
                return new VueImplementation(relation, x1, y1, x2, y2);
            case ASSOCIATION:
                return new VueAssociation(relation, x1, y1, x2, y2);
            default:
                throw new IllegalArgumentException("Type de relation non pris en charge : " + type);
        }
    }
}
