package Modele;

import java.util.ArrayList;
import java.util.List;

public class ClasseModele {

    private String nom;
    private List<AttributModele> attributs;
    private List<MethodeModele> methodes;
    private List<ConstructeurModele> constructeurs;

    //position de la classe dans le diagramme
    private double x = -1;
    private double y = -1;

    public ClasseModele(String nom) {
        this.nom = nom;
        this.attributs = new ArrayList<>();
        this.methodes = new ArrayList<>();
        this.constructeurs = new ArrayList<>();
    }

    public void ajouterAttribut(AttributModele a){
        if(attributs == null){
            attributs = new ArrayList<>();
        }
        attributs.add(a);
    }

    public void ajouterMethode(MethodeModele m){
        if(methodes == null){
            methodes = new ArrayList<>();
        }
        methodes.add(m);
    }

    public void ajouterConstructeur(ConstructeurModele c){
        if(constructeurs == null){
            constructeurs = new ArrayList<>();
        }
        constructeurs.add(c);
    }

    public String getNom() {
        return nom;
    }

    public List<AttributModele> getAttributs() {
        return attributs;
    }

    public List<MethodeModele> getMethodes() {
        return methodes;
    }

    public List<ConstructeurModele> getConstructeurs() {
        return constructeurs;
    }

    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }
    public void setX(double x) {
        this.x = x;
    }
    public void setY(double y) {
        this.y = y;
    }

    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public boolean aUnePosition() {
        return x >= 0 && y >= 0;
    }


}
