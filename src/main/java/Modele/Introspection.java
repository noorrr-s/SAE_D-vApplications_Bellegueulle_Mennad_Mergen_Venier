package Modele;

import Modele.Relations.RelationModele;
import Modele.Relations.TypeRelation;

import java.lang.reflect.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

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
    public List<RelationModele> analyserRelations(Class<?> classeJava, Set<String> nomsClasses) {
        List<RelationModele> relations = new ArrayList<>();
        String source = classeJava.getSimpleName();

        // 1. Héritage (extends)
        Class<?> parent = classeJava.getSuperclass();
        if (parent != null && nomsClasses.contains(parent.getSimpleName())) {
            relations.add(new RelationModele(source, parent.getSimpleName(), TypeRelation.HERITAGE, ""));
        }

        // 2. Implémentation (implements)
        for (Class<?> iface : classeJava.getInterfaces()) {
            if (nomsClasses.contains(iface.getSimpleName())) {
                relations.add(new RelationModele(source, iface.getSimpleName(), TypeRelation.IMPLEMENTATION, ""));
            }
        }

        //3. Associations (attributs)
        for (Field f : classeJava.getDeclaredFields()) {
            Class<?> type = f.getType();
            String nomType = type.getSimpleName();

            if (nomsClasses.contains(nomType)) {
                relations.add(new RelationModele(source, nomType, TypeRelation.ASSOCIATION, "1"));

            } else if (type.isArray()) {
                String nomTab = type.getComponentType().getSimpleName();

                if (nomsClasses.contains(nomTab)) {
                    relations.add(new RelationModele(source, nomTab, TypeRelation.ASSOCIATION, "*"));
                }

            } else if (f.getGenericType() instanceof ParameterizedType) {
                ParameterizedType pt = (ParameterizedType) f.getGenericType();

                for (Type t : pt.getActualTypeArguments()) {

                    if (t instanceof Class<?>) {
                        String nomCible = ((Class<?>) t).getSimpleName();

                        if (nomsClasses.contains(nomCible)) {
                            relations.add(new RelationModele(source, nomCible, TypeRelation.ASSOCIATION, "*"));
                        }
                    }
                }
            }
        }
        return relations;
    }
}