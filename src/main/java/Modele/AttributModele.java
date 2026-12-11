package Modele;

public class AttributModele {

    private String nom;
    private String type;
    private String visibilite;

    public AttributModele(String nom, String type, String visibilite) {
        this.nom = nom;
        this.type = type;
        this.visibilite = visibilite;
    }

    public String getNom() {
        return nom;
    }

    public String getType() {
        return type;
    }

    public String getVisibilite() {
        return visibilite;
    }

    @Override
    public String toString() {
        return nom + " : " + type + " (" + visibilite + ")";
    }
}
