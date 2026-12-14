package tec;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class PassagerStresseTest extends PassagerAbstraitTest {
    @Override protected PassagerAbstrait creerPassager(String nom,int destination) {
        return new PassagerStresse(nom,destination);
    }
    @Test void exigeUnSiegePourMonter() throws Exception {
        Autobus b = new Autobus(0, 1);
        PassagerAbstrait p = creerPassager("S", 7);
        p.monterDans(b); assertTrue(p.estDehors());
    }
    @Test void choisitUnSiegeDisponible() throws Exception {
        Autobus b = new Autobus(1, 1);
        PassagerAbstrait p = creerPassager("S", 7);
        p.monterDans(b); assertTrue(p.estAssis());
    }
    @Test void demandeDeboutTroisArretsAvant() throws Exception {
        Autobus b = new Autobus(1, 1);
        PassagerAbstrait p = creerPassager("S", 7);
        p.monterDans(b);
        for(int i=0;i<3;i++) b.allerArretSuivant();
        assertTrue(p.estAssis());
        b.allerArretSuivant(); assertTrue(p.estDebout());
    }
    @Test void resteAssisSiPlacesDeboutIndisponibles() throws Exception {
        Autobus b = new Autobus(1, 0);
        PassagerAbstrait p = creerPassager("S", 5);
        p.monterDans(b);
        for(int i=0;i<4;i++) b.allerArretSuivant();
        assertTrue(p.estAssis());
        b.allerArretSuivant(); assertTrue(p.estDehors());
    }
}
