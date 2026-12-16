package Modele;

import Modele.Relations.RelationModele;
import Modele.Relations.TypeRelation;

import java.io.File;
import java.net.URL;
import java.lang.reflect.*;
import java.net.URLClassLoader;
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

    private void listeFichiersClass(File dossier, List<File> resultat) {
        File[] enfants = dossier.listFiles();
        if (enfants == null) return;

        for (File f : enfants) {
            if (f.isDirectory()) {
                listeFichiersClass(f, resultat);
            } else if (f.getName().endsWith(".class")) {
                resultat.add(f);
            }
        }
    }

    private String Nom(File racine, File fichierClass) {
        String cheminRacine = racine.getAbsolutePath();
        String cheminFichier = fichierClass.getAbsolutePath();

        String relatif = cheminFichier.substring(cheminRacine.length() + 1);
        relatif = relatif.substring(0, relatif.length() - ".class".length());

        return relatif.replace(File.separatorChar, '.');
    }   

    public DiagrammeModele analyserPackage(File dossierRacine) throws Exception {
        List<File> fichiersClass = new ArrayList<>();
        DiagrammeModele diagramme = new DiagrammeModele();

        if (dossierRacine == null || !dossierRacine.isDirectory()) {
            return diagramme;
        }

        listeFichiersClass(dossierRacine, fichiersClass);

        URL[] urls = new URL[]{dossierRacine.toURI().toURL()};
        try (URLClassLoader loader = new URLClassLoader(urls)) {
            for (File fichier : fichiersClass) {
                String nom = Nom(dossierRacine, fichier);
                try {
                    Class<?> c = loader.loadClass(nom);
                    diagramme.ajouterClasse(analyserClasse(c));
                } catch (ClassNotFoundException | NoClassDefFoundError ignored) {}
            }
        }
        return diagramme;
    }
}