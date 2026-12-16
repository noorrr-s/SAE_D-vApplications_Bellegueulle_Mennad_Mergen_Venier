import Modele.ClasseModele;
import Modele.DiagrammeModele;
import Modele.Introspection;
import org.junit.jupiter.api.Test;

import java.io.File;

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
        assertEquals(2, resultat.getConstructeurs().size());
    }

    @Test
    public void testAnalyserClasseVide() {

        Introspection introspection = new Introspection();
        ClasseModele resultat = introspection.analyserClasse(ClasseVide.class);

        assertNotNull(resultat);
        assertEquals("ClasseVide", resultat.getNom());

        assertEquals(0, resultat.getAttributs().size());
        assertEquals(0, resultat.getMethodes().size());
        assertEquals(1, resultat.getConstructeurs().size());
    }

    @Test
    void testAnalyserPackageValide() throws Exception {
        Introspection introspection = new Introspection();
        File dossierClasses = new File("target/classes");        DiagrammeModele diagramme = introspection.analyserPackage(dossierClasses);

        assertNotNull(diagramme);
        assertTrue(diagramme.getClasses().size() >= 6);
    }

    @Test
    void testAnalyserPackageNull() throws Exception {
        Introspection introspection = new Introspection();
        DiagrammeModele diagramme = introspection.analyserPackage(null);

        assertNotNull(diagramme);
        assertEquals(0, diagramme.getClasses().size());
    }

    @Test
    void testAnalyserPackageInexistant() throws Exception {
        Introspection introspection = new Introspection();
        DiagrammeModele diagramme = introspection.analyserPackage(new File("dossierInexistant"));

        assertNotNull(diagramme);
        assertEquals(0, diagramme.getClasses().size());
    }
}