package Modele;

import java.util.ArrayList;
import java.util.List;

public class DiagrammeModele {

    private List<ClasseModele> classes;

    public DiagrammeModele(){
        this.classes = new ArrayList<>();
    }

    public void ajouterClasse(ClasseModele classe){
        classes.add(classe);
    }

    public List<ClasseModele> getClasses() {
        return classes;
    }

}
