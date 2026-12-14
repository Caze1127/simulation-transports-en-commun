package tec;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/** Tests de gestion de la capacité, des arrêts et des changements de place. */
class AutobusTest {
    /** Vérifie la capacité disponible. */
    @Test void testPlaces() throws Exception {
        Autobus bus = new Autobus(1, 0);
        assertTrue(bus.aPlaceAssise()); assertFalse(bus.aPlaceDebout());
        new PassagerStandard("A", 2).monterDans(bus);
        assertFalse(bus.aPlaceAssise());
    }
    /** Vérifie le numéro de l'arrêt et les compteurs. */
    @Test void testArretSuivant() throws Exception {
        Autobus bus = new Autobus(1, 2);
        bus.allerArretSuivant();
        assertEquals("[arret:1, assis:0, debout:0]", bus.toString());
    }
    /** Vérifie l'échange assis vers debout. */
    @Test void testChangerEnDebout() throws Exception {
        Autobus bus = new Autobus(1, 1);
        PassagerStandard p = new PassagerStandard("A", 3);
        p.monterDans(bus); bus.demanderChangerEnDebout(p);
        assertTrue(p.estDebout());
        assertEquals("[arret:0, assis:0, debout:1]", bus.toString());
    }
    /** Vérifie l'échange debout vers assis. */
    @Test void testChangerEnAssis() throws Exception {
        Autobus bus = new Autobus(1, 1);
        PassagerStandard a = new PassagerStandard("A", 3);
        PassagerStandard b = new PassagerStandard("B", 3);
        a.monterDans(bus); b.monterDans(bus); bus.demanderSortie(a);
        bus.demanderChangerEnAssis(b);
        assertTrue(b.estAssis());
    }
    /** Vérifie qu'une sortie libère une place. */
    @Test void testSortie() throws Exception {
        Autobus bus = new Autobus(1, 0);
        PassagerStandard p = new PassagerStandard("A", 3);
        p.monterDans(bus); bus.demanderSortie(p);
        assertTrue(p.estDehors()); assertTrue(bus.aPlaceAssise());
    }
}
