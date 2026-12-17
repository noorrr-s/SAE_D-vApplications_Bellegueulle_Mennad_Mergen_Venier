package Modele.Relations;

public class FabriqueRelations {
    private FabriqueRelations() {
    }

    public static RelationModele creerHeritage(String source, String cible) {
        return new RelationModele(source, cible, TypeRelation.HERITAGE, "");
    }

    public static RelationModele creerImplementation(String source, String cible) {
        return new RelationModele(source, cible, TypeRelation.IMPLEMENTATION, "");
    }

    public static RelationModele creerAssociation(String source, String cible, String multiplicite) {
        return new RelationModele(source, cible, TypeRelation.ASSOCIATION, multiplicite);
    }
}
