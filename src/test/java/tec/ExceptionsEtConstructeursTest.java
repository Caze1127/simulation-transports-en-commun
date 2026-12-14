package tec;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/** Erreurs contrôlées aux frontières et erreurs non contrôlées dans tec. */
class ExceptionsEtConstructeursTest {
    @Test void testConstructeursDelegues() {
        Autobus b = new Autobus(2);
        assertTrue(b.aPlaceAssise()); assertTrue(b.aPlaceDebout());
        PassagerStandard p = new PassagerStandard(3);
        assertEquals("PassagerStandard3", p.nom()); assertTrue(p.estDehors());
    }
    @Test void testConstructeurPassagerInvalide() {
        assertThrows(IllegalArgumentException.class, () -> new PassagerStandard("", 3));
        assertThrows(IllegalArgumentException.class, () -> new PassagerStandard("Bob", -1));
        assertThrows(IllegalArgumentException.class, () -> new PassagerStandard(0));
    }
    @Test void testCapaciteInvalide() {
        assertThrows(IllegalArgumentException.class, () -> new Autobus(-1));
        assertThrows(IllegalArgumentException.class, () -> new Autobus(1, -1));
    }
    @Test void testMontageDoubleControle() throws Exception {
        Autobus bus = new Autobus(1, 1);
        PassagerStandard p = new PassagerStandard("P", 3);
        p.monterDans(bus);
        UsagerInvalideException erreur = assertThrows(UsagerInvalideException.class, () -> p.monterDans(bus));
        assertSame(p, erreur.quelUsager); assertSame(bus, erreur.quelTransport);
    }
    @Test void testTransportIncompatible() {
        PassagerStandard p = new PassagerStandard("P", 3);
        Transport faux = () -> { };
        UsagerInvalideException erreur = assertThrows(UsagerInvalideException.class, () -> p.monterDans(faux));
        assertSame(faux, erreur.quelTransport);
    }
    @Test void testErreurInterneBus() {
        Autobus bus = new Autobus(1, 0);
        PassagerStandard p = new PassagerStandard("P", 3);
        assertThrows(IllegalStateException.class, () -> bus.demanderSortie(p));
        assertThrows(IllegalArgumentException.class, () -> bus.demanderPlaceAssise(null));
    }
    @Test void testDestinationDepassee() throws Exception {
        Autobus bus = new Autobus(1, 0);
        PassagerStandard p = new PassagerStandard("P", 2);
        p.monterDans(bus);
        assertThrows(IllegalStateException.class, () -> p.nouvelArret(bus, 3));
    }
    @Test void testErreurArretConvertie() throws Exception {
        Autobus bus = new Autobus(1, 0);
        PassagerStandard p = new PassagerStandard("P", 3);
        p.monterDans(bus);
        // Corruption volontaire simulée via une méthode accessible dans le paquetage.
        p.accepterSortie();
        UsagerInvalideException erreur = assertThrows(UsagerInvalideException.class, bus::allerArretSuivant);
        assertSame(p, erreur.quelUsager); assertSame(bus, erreur.quelTransport);
    }
    @Test void testModificateurIncoherent() {
        PassagerStandard p = new PassagerStandard("P", 3);
        assertThrows(IllegalStateException.class, p::accepterSortie);
    }
}
