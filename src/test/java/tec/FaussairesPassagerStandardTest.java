package tec;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/** Contrôle les appels de PassagerStandard vers le Bus avec des objets faussaires. */
class FaussairesPassagerStandardTest {
    @Test void monterDansBusVide() throws Exception {
        PassagerStandard p = new PassagerStandard("A", 3);
        FauxBusVide b = new FauxBusVide();
        p.monterDans(b);
        assertEquals(":demanderPlaceAssise:", b.message);
        assertTrue(p.estAssis());
    }
    @Test void monterDansBusAssis() throws Exception {
        PassagerStandard p = new PassagerStandard("B", 3);
        FauxBusAssis b = new FauxBusAssis();
        p.monterDans(b);
        assertEquals(":demanderPlaceAssise:", b.message);
        assertTrue(p.estAssis());
    }
    @Test void monterDansBusDebout() throws Exception {
        PassagerStandard p = new PassagerStandard("C", 3);
        FauxBusDebout b = new FauxBusDebout();
        p.monterDans(b);
        assertEquals(":demanderPlaceDebout:", b.message);
        assertTrue(p.estDebout());
    }
    @Test void monterDansBusPlein() throws Exception {
        PassagerStandard p = new PassagerStandard("D", 3);
        FauxBusPlein b = new FauxBusPlein();
        p.monterDans(b);
        assertEquals("???", b.message);
        assertTrue(p.estDehors());
    }
    @Test void resteAssisAvantDestination() {
        PassagerStandard p = new PassagerStandard("E", 4);
        p.accepterPlaceAssise();
        FauxBusVide b = new FauxBusVide();
        p.nouvelArret(b, 2);
        assertEquals("???", b.message);
        assertTrue(p.estAssis());
    }
    @Test void sortADestination() {
        PassagerStandard p = new PassagerStandard("F", 4);
        p.accepterPlaceDebout();
        FauxBusVide b = new FauxBusVide();
        p.nouvelArret(b, 4);
        assertEquals(":demanderSortie:", b.message);
        assertTrue(p.estDehors());
    }
}
