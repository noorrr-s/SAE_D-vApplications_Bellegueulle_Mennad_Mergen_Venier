package Test;

import Modele.AttributModele;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestAttribut {

    @Test
    public void testCreationAttribut(){
        AttributModele attribut = new AttributModele("nom", "String","Private");
        assertEquals("nom", attribut.getNom());
        assertEquals("String", attribut.getType());
        assertEquals("Private", attribut.getVisibilite());
    }



}
