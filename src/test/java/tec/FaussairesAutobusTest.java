package tec;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/** Contrôle les interactions d'Autobus avec un faux passager. */
class FaussairesAutobusTest {
    @Test void attributionAssise() {
        Autobus bus = new Autobus(1, 1);
        FauxPassager p = new FauxPassager();
        bus.demanderPlaceAssise(p);
        assertEquals(":accepterPlaceAssise:", p.message);
        assertFalse(bus.aPlaceAssise());
    }
    @Test void attributionDebout() {
        Autobus bus = new Autobus(0, 1);
        FauxPassager p = new FauxPassager();
        bus.demanderPlaceDebout(p);
        assertEquals(":accepterPlaceDebout:", p.message);
        assertFalse(bus.aPlaceDebout());
    }
    @Test void changerAssisVersDebout() {
        Autobus bus = new Autobus(1, 1);
        FauxPassager p = new FauxPassager();
        bus.demanderPlaceAssise(p);
        p.status = FauxPassager.ASSIS;
        bus.demanderChangerEnDebout(p);
        assertEquals(":accepterPlaceDebout:", p.message);
        assertTrue(bus.aPlaceAssise());
        assertFalse(bus.aPlaceDebout());
    }
    @Test void changerDeboutVersAssis() {
        Autobus bus = new Autobus(1, 1);
        FauxPassager p = new FauxPassager();
        bus.demanderPlaceDebout(p);
        p.status = FauxPassager.DEBOUT;
        bus.demanderChangerEnAssis(p);
        assertEquals(":accepterPlaceAssise:", p.message);
        assertTrue(bus.aPlaceDebout());
        assertFalse(bus.aPlaceAssise());
    }
    @Test void sortiePassager() {
        Autobus bus = new Autobus(1, 0);
        FauxPassager p = new FauxPassager();
        bus.demanderPlaceAssise(p);
        p.status = FauxPassager.ASSIS;
        bus.demanderSortie(p);
        assertEquals(":accepterSortie:", p.message);
        assertTrue(bus.aPlaceAssise());
    }
    @Test void appelNouvelArret() throws Exception {
        Autobus bus = new Autobus(1, 0);
        FauxPassager p = new FauxPassager();
        bus.demanderPlaceAssise(p);
        p.status = FauxPassager.ASSIS;
        bus.allerArretSuivant();
        assertEquals(":nouvelArret 1:", p.message);
    }
}
