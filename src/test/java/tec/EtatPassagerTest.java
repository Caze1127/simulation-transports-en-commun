package tec;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/** Vérifie les états immuables du passager. */
class EtatPassagerTest {
    /** Vérifie l'état DEHORS. */
    @Test void testEstExterieur() {
        EtatPassager p = new EtatPassager(EtatPassager.Etat.DEHORS);
        assertTrue(p.estExterieur()); assertFalse(p.estAssis()); assertFalse(p.estDebout());
        assertFalse(p.estInterieur());
    }
    /** Vérifie l'état ASSIS. */
    @Test void testEstAssis() {
        EtatPassager p = new EtatPassager(EtatPassager.Etat.ASSIS);
        assertTrue(p.estAssis()); assertTrue(p.estInterieur());
        assertFalse(p.estExterieur()); assertFalse(p.estDebout());
    }
    /** Vérifie l'état DEBOUT. */
    @Test void testEstDebout() {
        EtatPassager p = new EtatPassager(EtatPassager.Etat.DEBOUT);
        assertTrue(p.estDebout()); assertTrue(p.estInterieur());
        assertFalse(p.estExterieur()); assertFalse(p.estAssis());
    }
}
