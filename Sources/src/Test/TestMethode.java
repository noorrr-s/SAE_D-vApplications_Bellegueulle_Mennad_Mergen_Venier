package Test;

import Modele.MethodeModele;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestMethode {

    @Test
    public void testCreationMethode(){

        MethodeModele methode = new MethodeModele("nom", "String","Private");
        assertEquals("nom", methode.getNom());
        assertEquals("String", methode.getTypeRetour());
        assertEquals("Private", methode.getVisibilite());
    }

}
