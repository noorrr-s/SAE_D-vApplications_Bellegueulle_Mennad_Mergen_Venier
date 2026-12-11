package Test;

import Modele.ConstructeurModele;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class TestConstructeur {

    @Test
    public void testCreationConstructeur(){
        ConstructeurModele constructeur = new ConstructeurModele("Personne", "Public");
        assertEquals("Personne", constructeur.getNom());
        assertEquals("Public", constructeur.getVisibilite());
    }

}

