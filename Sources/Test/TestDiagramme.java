package Test;

import Modele.ClasseModele;
import Modele.DiagrammeModele;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class TestDiagramme {

    @Test
    public void testAjouterClasse() {
        DiagrammeModele diagramme = new DiagrammeModele();
        ClasseModele classe = new ClasseModele("Personne");

        diagramme.ajouterClasse(classe);

        assertEquals(1, diagramme.getClasses().size());
        assertEquals("Personne", diagramme.getClasses().get(0).getNom());
    }

}
