package Modele;

import Modele.Relations.FabriqueRelations;
import Modele.Relations.RelationModele;
import Modele.Relations.TypeRelation;

import java.io.File;
import java.net.URL;
import java.lang.reflect.*;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.HashSet;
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
        List<RelationModele> relations = new ArrayList<>(); // Liste des relations détectées
        String source = classeJava.getSimpleName(); // Nom court de la classe analysée, origine des flèches

        Class<?> parent = classeJava.getSuperclass(); // Classe dont celle-ci hérite directement
        if (parent != null && nomsClasses.contains(parent.getSimpleName())) {
            // Conserve l'héritage seulement si la classe mère apparaît dans le diagramme.
            relations.add(FabriqueRelations.creerHeritage(source, parent.getSimpleName()));
        }

        // Recherche les interfaces que la classe implémente directement.
        for (Class<?> iface : classeJava.getInterfaces()) {
            if (nomsClasses.contains(iface.getSimpleName())) {
                // Ne représente que les interfaces présentes dans le diagramme.
                relations.add(FabriqueRelations.creerImplementation(source, iface.getSimpleName()));
            }
        }

        for (Field f : classeJava.getDeclaredFields()) { // Analyse les attributs déclarés dans cette classe
            Class<?> type = f.getType(); // Type de l'attribut
            String nomType = type.getSimpleName(); // Nom court du type, sans son package

            if (nomsClasses.contains(nomType)) {
                // Un attribut unique vers une classe du diagramme donne une multiplicité 1.
                relations.add(FabriqueRelations.creerAssociation(source, nomType, "1"));

            } else if (type.isArray()) {
                String nomTab = type.getComponentType().getSimpleName(); // Type des éléments du tableau

                if (nomsClasses.contains(nomTab)) {
                    // Un tableau peut contenir plusieurs instances : multiplicité *.
                    relations.add(FabriqueRelations.creerAssociation(source, nomTab, "*"));
                }

            } else if (f.getGenericType() instanceof ParameterizedType) {
                // Extrait les types génériques, par exemple Client dans List<Client>.
                ParameterizedType pt = (ParameterizedType) f.getGenericType();
                for (Type t : pt.getActualTypeArguments()) {
                    if (t instanceof Class<?>) {
                        String nomCible = ((Class<?>) t).getSimpleName(); // Type contenu dans le générique
                        if (nomsClasses.contains(nomCible)) {
                            // Une collection d'instances donne une multiplicité *.
                            relations.add(FabriqueRelations.creerAssociation(source, nomCible, "*"));
                        }
                    }
                }
            }
        }
        return relations; // Renvoie toutes les relations trouvées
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
            List<Class<?>> classesJava = new ArrayList<>();
            for (File fichier : fichiersClass) {
                String nom = Nom(dossierRacine, fichier);
                try {
                    Class<?> c = loader.loadClass(nom);
                    diagramme.ajouterClasse(analyserClasse(c));
                    classesJava.add(c);
                } catch (ClassNotFoundException | NoClassDefFoundError ignored) {}
            }

            Set<String> nomsClasses = new HashSet<>();
            for (Class<?> classeJava : classesJava) {
                nomsClasses.add(classeJava.getSimpleName());
            }

            for (Class<?> classeJava : classesJava) {
                for (RelationModele relation : analyserRelations(classeJava, nomsClasses)) {
                    diagramme.ajouterRelation(relation);
                }
            }
        }
        return diagramme;
    }
}