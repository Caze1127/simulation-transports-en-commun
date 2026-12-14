package tec;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/** Tests des seuils de jauge et des déplacements du compteur. */
class JaugeNaturelTest {
    /** Valeur strictement dans l'intervalle. */
    @Test void testDansIntervalle() {
        JaugeNaturel j = new JaugeNaturel(0, 10, 5);
        assertTrue(j.estVert()); assertFalse(j.estBleu()); assertFalse(j.estRouge());
    }
    /** Valeur sous le seuil inférieur. */
    @Test void testInferieurIntervalle() {
        JaugeNaturel j = new JaugeNaturel(0, 10, -1); assertTrue(j.estBleu());
    }
    /** Valeur au-dessus du seuil supérieur. */
    @Test void testSuperieurIntervalle() {
        JaugeNaturel j = new JaugeNaturel(0, 10, 11); assertTrue(j.estRouge());
    }
    /** Deux constructions invalides provoquent deux exceptions distinctes. */
    @Test void testCreationNonValide() {
        assertThrows(IllegalArgumentException.class, () -> new JaugeNaturel(78, 13, 0));
        assertThrows(IllegalArgumentException.class, () -> new JaugeNaturel(-45, -45, -45));
    }
    /** Déclaration à l'extérieur du try, absence d'affectation si le constructeur échoue. */
    @Test void testVariablesEtCapture() {
        IJauge inverse = null;
        try {
            inverse = new JaugeNaturel(78, 13, 0);
            fail("Exception attendue");
        } catch (IllegalArgumentException ex) { assertNull(inverse); }
        IJauge egale = null;
        try {
            egale = new JaugeNaturel(-45, -45, -45);
            fail("Exception attendue");
        } catch (IllegalArgumentException ex) { assertNull(egale); }
    }
    /** Incrémentation et décrémentation. */
    @Test void testDeplacer() {
        JaugeNaturel j = new JaugeNaturel(0, 2, 1);
        j.incrementer(); assertTrue(j.estRouge());
        j.decrementer(); assertTrue(j.estVert());
        j.decrementer(); assertTrue(j.estBleu());
    }
}
