package Modele;

public class ConstructeurModele {

    private String nom;
    private String visibilite;

    public ConstructeurModele(String nom, String visibilite) {
        this.nom = nom;
        this.visibilite = visibilite;
    }

    public String getNom() {
        return nom;
    }

    public String getVisibilite() {
        return visibilite;
    }

    @Override
    public String toString() {
        return nom + "()" + " (" + visibilite + ")";
    }
}