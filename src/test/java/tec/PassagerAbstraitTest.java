package tec;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Tests communs à tous les caractères ; méthode de fabrication abstraite. */
abstract class PassagerAbstraitTest {
    protected abstract PassagerAbstrait creerPassager(String nom, int destination);

    @Test void constructionDehorsEtNom() {
        PassagerAbstrait p = creerPassager("Alice", 6);
        assertEquals("Alice", p.nom());
        assertTrue(p.estDehors()); assertFalse(p.estAssis()); assertFalse(p.estDebout());
    }
    @Test void modificateursEtEtat() {
        PassagerAbstrait p = creerPassager("Alice", 6);
        p.accepterPlaceAssise(); assertTrue(p.estAssis());
        p.accepterPlaceDebout(); assertTrue(p.estDebout());
        p.accepterSortie(); assertTrue(p.estDehors());
    }
    @Test void sortiesADestination() {
        PassagerAbstrait p = creerPassager("Alice", 6);
        p.accepterPlaceAssise();
        FauxBusVide b = new FauxBusVide();
        p.nouvelArret(b, 6);
        assertEquals(":demanderSortie:", b.message); assertTrue(p.estDehors());
    }
    @Test void refuseNomEtDestinationInvalides() {
        assertThrows(IllegalArgumentException.class, () -> creerPassager("", 3));
        assertThrows(IllegalArgumentException.class, () -> creerPassager("Bob", 0));
        assertThrows(IllegalArgumentException.class, () -> creerPassager(null, 2));
    }
    @Test void refuseNouvelArretIncoherent() {
        PassagerAbstrait p = creerPassager("A", 4);
        FauxBusVide b = new FauxBusVide();
        assertThrows(IllegalStateException.class, () -> p.nouvelArret(b, 2));
        p.accepterPlaceAssise();
        assertThrows(IllegalStateException.class, () -> p.nouvelArret(b, 5));
        assertThrows(IllegalArgumentException.class, () -> p.nouvelArret(null, 1));
    }
    @Test void erreursDesModificateurs() {
        PassagerAbstrait p = creerPassager("A", 4);
        assertThrows(IllegalStateException.class, p::accepterSortie);
        p.accepterPlaceDebout();
        assertThrows(IllegalStateException.class, p::accepterPlaceDebout);
    }
    @Test void refuseMontageDouble() throws Exception {
        PassagerAbstrait p = creerPassager("A", 7);
        // Force un état déjà embarqué, quelle que soit la stratégie de montée.
        p.accepterPlaceAssise();
        FauxBusVide b = new FauxBusVide();
        assertThrows(UsagerInvalideException.class, () -> p.monterDans(b));
    }
    @Test void refuseTransportIncompatible() {
        PassagerAbstrait p = creerPassager("A", 7);
        Transport faux = () -> {};
        assertThrows(UsagerInvalideException.class, () -> p.monterDans(faux));
    }
}
