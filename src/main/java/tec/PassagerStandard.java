package tec;
/** Privilégie une place assise et se lève un arrêt avant sa destination. */
public final class PassagerStandard extends PassagerAbstrait {
    public PassagerStandard(String nom, int destination) { super(nom, destination); }
    public PassagerStandard(int destination) { this("PassagerStandard" + destination, destination); }
    @Override protected void choixPlaceMontee(Bus b) {
        if (b.aPlaceAssise()) b.demanderPlaceAssise(this);
        else if (b.aPlaceDebout()) b.demanderPlaceDebout(this);
    }
    @Override protected void choixChangerPlace(Bus b, int arret) {
        if (estAssis() && arret == destination() - 1 && b.aPlaceDebout())
            b.demanderChangerEnDebout(this);
    }
}
