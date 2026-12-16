package Modele;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class Introspection {

    public ClasseModele analyserClasse(Class<?> classeJava) {

        ClasseModele classeModele = new ClasseModele(classeJava.getSimpleName());
        Field[] attributs = classeJava.getDeclaredFields();

        for (Field attribut : attributs) {
            String nom = attribut.getName();
            String type = attribut.getType().getSimpleName();
            String visibilite = Modifier.toString(
                    attribut.getModifiers()
            );

            AttributModele nouvelAttribut = new AttributModele(nom, type, visibilite);
            classeModele.ajouterAttribut(nouvelAttribut);
        }

        Method[] methodes = classeJava.getDeclaredMethods();

        for (Method methode : methodes) {
            String nom = methode.getName();
            String typeRetour = methode.getReturnType().getSimpleName();
            String visibilite = Modifier.toString(
                    methode.getModifiers());

            MethodeModele nouvelleMethode = new MethodeModele(nom, typeRetour, visibilite);
            classeModele.ajouterMethode(nouvelleMethode);
        }

        Constructor[] constructeurs = classeJava.getDeclaredConstructors();

        for (Constructor constructeur : constructeurs) {
            String nom = constructeur.getDeclaringClass().getSimpleName();
            String visibilite = Modifier.toString(
                    constructeur.getModifiers());

            ConstructeurModele nouveauConstructeur = new ConstructeurModele(nom, visibilite);
            classeModele.ajouterConstructeur(nouveauConstructeur);
        }

        return classeModele;
    }
}