package Modele;

import Modele.Relations.RelationModele;

import java.util.ArrayList;
import java.util.List;

public class DiagrammeModele implements Sujet{

    private ArrayList<Observateur> observateurs;
    private List<ClasseModele> classes;
    private List<RelationModele> relations;

    public DiagrammeModele(){
        this.classes = new ArrayList<>();
        this.relations = new ArrayList<>();
        this.observateurs = new ArrayList<>();
    }

    public void ajouterClasse(ClasseModele classe){
        classes.add(classe);
        notifierObservateurs();
    }

    public List<ClasseModele> getClasses() {
        return classes;
    }

    public void ajouterRelation(RelationModele relation) {
        relations.add(relation);
        notifierObservateurs();
    }

    public List<RelationModele> getRelations() {
        return relations;
    }

    @Override
    public void enregistrerObservateur(Observateur o) {
        this.observateurs.add(o);
    }

    @Override
    public void supprimerObservateur(Observateur o) {
        int i = this.observateurs.indexOf(o);
        if (i >= 0) {
            this.observateurs.remove(i);
        }
    }

    @Override
    public void notifierObservateurs() {
        for (int i = 0; i < this.observateurs.size(); i++) {
            Observateur observer = this.observateurs.get(i);
            observer.actualiser(this);
        }

    }
}
