package tec;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/** Tests des comportements d'un passager standard. */
class PassagerStandardTest extends PassagerAbstraitTest {
    @Override protected PassagerAbstrait creerPassager(String nom, int destination) {
        return new PassagerStandard(nom, destination);
    }
    /** Un passager est créé dehors. */
    @Test void testEtatInitial() {
        PassagerAbstrait p = creerPassager("Kaylee", 5);
        assertEquals("Kaylee", p.nom()); assertTrue(p.estDehors());
    }
    /** Le passager choisit une place assise si elle existe. */
    @Test void testMonterAssis() throws Exception {
        Autobus bus = new Autobus(1, 1);
        PassagerStandard p = new PassagerStandard("Kaylee", 3);
        p.monterDans(bus); assertTrue(p.estAssis());
    }
    /** Le passager choisit une place debout si les sièges sont occupés. */
    @Test void testMonterDebout() throws Exception {
        Autobus bus = new Autobus(1, 1);
        new PassagerStandard("A", 3).monterDans(bus);
        PassagerStandard p = new PassagerStandard("B", 3);
        p.monterDans(bus); assertTrue(p.estDebout());
    }
    /** Un bus rempli laisse le passager dehors. */
    @Test void testRefusMonteeBusPlein() throws Exception {
        Autobus bus = new Autobus(0, 0);
        PassagerStandard p = new PassagerStandard("A", 3);
        p.monterDans(bus); assertTrue(p.estDehors());
    }
    /** Un passager sort à son arrêt de destination. */
    @Test void testDestination() throws Exception {
        Autobus bus = new Autobus(1, 0);
        PassagerStandard p = new PassagerStandard("A", 2);
        p.monterDans(bus); bus.allerArretSuivant(); assertTrue(p.estAssis());
        bus.allerArretSuivant(); assertTrue(p.estDehors());
    }
}
