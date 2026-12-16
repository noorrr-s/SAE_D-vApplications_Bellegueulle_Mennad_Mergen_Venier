
import Modele.Introspection;
import Modele.Relations.RelationModele;
import Modele.Relations.TypeRelation;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class IntrospectionRelationTest {
    private interface ContratTest {
    }

    private static class ClasseParent {
    }

    private static class ClasseAssociee {
    }

    private static class ClasseTest extends ClasseParent implements ContratTest {
        private ClasseAssociee association;
        private ClasseAssociee[] associationsTableau;
        private List<ClasseAssociee> associationsListe;
        private Set<ClasseAssociee> associationsEnsemble;
        private Map<String, ClasseAssociee> associationsParNom;
    }

    @Test
    void detecteHeritageImplementationEtAssociations() {
        Introspection introspection = new Introspection();
        Set<String> nomsClasses = new HashSet<>(Arrays.asList(
                "ClasseTest",
                "ClasseParent",
                "ContratTest",
                "ClasseAssociee"
        ));

        List<RelationModele> relations =
                introspection.analyserRelations(ClasseTest.class, nomsClasses);

        assertEquals(7, relations.size());
        assertTrue(contientRelation(relations, "ClasseTest", "ClasseParent", TypeRelation.HERITAGE, ""));
        assertTrue(contientRelation(relations, "ClasseTest", "ContratTest", TypeRelation.IMPLEMENTATION, ""));
        assertTrue(contientRelation(relations, "ClasseTest", "ClasseAssociee", TypeRelation.ASSOCIATION, "1"));
        assertEquals(4L, relations.stream()
                .filter(relation -> relation.getType() == TypeRelation.ASSOCIATION)
                .filter(relation -> relation.getMultiplicite().equals("*"))
                .count());
    }

    private boolean contientRelation(
            List<RelationModele> relations,
            String source,
            String cible,
            TypeRelation type,
            String multiplicite
    ) {
        return relations.stream().anyMatch(relation ->
                relation.getSource().equals(source)
                        && relation.getCible().equals(cible)
                        && relation.getType() == type
                        && relation.getMultiplicite().equals(multiplicite)
        );
    }
}
