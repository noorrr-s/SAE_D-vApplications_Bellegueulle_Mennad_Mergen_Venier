package Modele;

public class MethodeModele {

    private String nom;
    private String typeRetour;
    private String visibilite;

    public MethodeModele(String nom, String typeRetour, String visibilite) {
        this.nom = nom;
        this.typeRetour = typeRetour;
        this.visibilite = visibilite;
    }

    public String getNom() {
        return nom;
    }

    public String getTypeRetour() {
        return typeRetour;
    }

    public String getVisibilite() {
        return visibilite;
    }

    @Override
    public String toString() {
        return nom + "() : " + typeRetour + " (" + visibilite + ")";
    }
}
