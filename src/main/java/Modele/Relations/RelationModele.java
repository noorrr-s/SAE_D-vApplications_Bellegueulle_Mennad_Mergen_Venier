package Modele.Relations;

public class RelationModele {
    private String source;
    private String cible;
    private TypeRelation type;
    private String multiplicite;

    public RelationModele(String source, String cible, TypeRelation type, String multiplicite) {
        this.source = source;
        this.cible = cible;
        this.type = type;
        this.multiplicite = multiplicite;
    }

    public String getSource() {
        return source;
    }

    public String getCible() {
        return cible;
    }

    public TypeRelation getType() {
        return type;
    }

    public String getMultiplicite() {
        return multiplicite;
    }

    @Override
    public String toString() {
        String fleche;
        switch (type) {
            case HERITAGE:
                fleche = " --|> ";
                break;
            case IMPLEMENTATION:
                fleche = " ..|> ";
                break;
            case ASSOCIATION:
                fleche = " --(" + multiplicite + ")--> ";
                break;
            default:
                fleche = " --> ";
                break;
        }
        return source + fleche + cible;
    }
}
