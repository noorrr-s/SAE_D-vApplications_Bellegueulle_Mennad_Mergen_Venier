import Modele.ClasseModele;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IntrospectionTest {

    @Test
    void TestAnalyserClasse() {
        Introspection introspection = new Introspection();
        ClasseModele resultat = introspection.analyserClasse(Exemple.class);

        assertNotNull(resultat);
        assertEquals("Exemple", resultat.getNom());

        assertEquals(3, resultat.getAttributs().size());
        assertEquals(3, resultat.getMethodes().size());
    }

    @Test
    public void testAnalyserClasseVide() {

        Introspection introspection = new Introspection();
        ClasseModele resultat = introspection.analyserClasse(ClasseVide.class);

        assertNotNull(resultat);
        assertEquals("ClasseVide", resultat.getNom());

        assertEquals(0, resultat.getAttributs().size());
        assertEquals(0, resultat.getMethodes().size());
    }
}