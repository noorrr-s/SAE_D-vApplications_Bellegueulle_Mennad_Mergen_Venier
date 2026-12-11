package Test;

import Modele.MethodeModele;
import Modele.AttributModele;
import Modele.ClasseModele;
import Modele.ConstructeurModele;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class TestClasse {

    @Test
    public void testAjoutAttribut(){
        ClasseModele classe = new ClasseModele("Personne");
        AttributModele attribut = new AttributModele("nom", "String","Private");
        classe.ajouterAttribut(attribut);

        assertEquals(1, classe.getAttributs().size());
        assertEquals("nom", classe.getAttributs().get(0).getNom());
    }

    @Test
    public void testAjoutMethode(){
        ClasseModele classe = new ClasseModele("Personne");
        MethodeModele methode = new MethodeModele("getNom", "String","Public");
        classe.ajouterMethode(methode);

        assertEquals(1, classe.getMethodes().size());
        assertEquals("getNom", classe.getMethodes().get(0).getNom());
    }

    public void testAjoutConstructeur() {
        ClasseModele classe = new ClasseModele("Personne");
        ConstructeurModele constructeur = new ConstructeurModele("Personne", "Public");

        classe.ajouterConstructeur(constructeur);

        assertEquals(1, classe.getConstructeurs().size());
        assertEquals("Personne", classe.getConstructeurs().get(0).getNom());
        assertEquals("Public", classe.getConstructeurs().get(0).getVisibilite());
    }


}
