package Modele;

import java.util.ArrayList;
import java.util.List;

public class ClasseModele {

    private String nom;
    private List<AttributModele> attributs;
    private List<MethodeModele> methodes;

    public ClasseModele(String nom) {
        this.nom = nom;
        this.attributs = new ArrayList<>();
        this.methodes = new ArrayList<>();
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


    public String getNom() {
        return nom;
    }

    public List<AttributModele> getAttributs() {
        return attributs;
    }

    public List<MethodeModele> getMethodes() {
        return methodes;
    }


}
