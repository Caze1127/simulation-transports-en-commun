package tec;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class PassagerLunatiqueTest extends PassagerAbstraitTest {
    @Override protected PassagerAbstrait creerPassager(String nom,int destination) {
        return new PassagerLunatique(nom,destination);
    }
    @Test void exigeUnePlaceDeboutPourMonter() throws Exception {
        Autobus b = new Autobus(1, 0);
        PassagerAbstrait p = creerPassager("L", 6);
        p.monterDans(b); assertTrue(p.estDehors());
    }
    @Test void alterneAPeuPresChaqueArret() throws Exception {
        Autobus b = new Autobus(1, 1);
        PassagerAbstrait p = creerPassager("L", 6);
        p.monterDans(b); assertTrue(p.estDebout());
        b.allerArretSuivant(); assertTrue(p.estAssis());
        b.allerArretSuivant(); assertTrue(p.estDebout());
        b.allerArretSuivant(); assertTrue(p.estAssis());
        b.allerArretSuivant(); assertTrue(p.estDebout());
    }
    @Test void resteDeboutSansSiegeLibre() throws Exception {
        Autobus b = new Autobus(0, 1);
        PassagerAbstrait p = creerPassager("L", 4);
        p.monterDans(b); b.allerArretSuivant();
        assertTrue(p.estDebout());
    }
}
