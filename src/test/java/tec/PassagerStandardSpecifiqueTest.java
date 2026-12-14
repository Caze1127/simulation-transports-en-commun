package tec;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/** Règle propre au standard ajoutée dans la partie 5. */
class PassagerStandardSpecifiqueTest {
    @Test void seLeveAuDernierArretAvantDestination() throws Exception {
        Autobus b = new Autobus(1, 1);
        PassagerStandard p = new PassagerStandard("A", 4);
        p.monterDans(b);
        b.allerArretSuivant(); b.allerArretSuivant(); assertTrue(p.estAssis());
        b.allerArretSuivant(); assertTrue(p.estDebout());
        b.allerArretSuivant(); assertTrue(p.estDehors());
    }
    @Test void resteAssisQuandDeboutComplet() throws Exception {
        Autobus b = new Autobus(1, 0);
        PassagerStandard p = new PassagerStandard("A", 3);
        p.monterDans(b);
        b.allerArretSuivant(); b.allerArretSuivant(); assertTrue(p.estAssis());
    }
}
