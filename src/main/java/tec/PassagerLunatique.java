package tec;
/** Ne monte que debout ; demande un changement de place à chaque arrêt. */
public final class PassagerLunatique extends PassagerAbstrait {
    public PassagerLunatique(String nom, int destination) { super(nom, destination); }
    public PassagerLunatique(int destination) { this("PassagerLunatique" + destination, destination); }
    @Override protected void choixPlaceMontee(Bus b) {
        if (b.aPlaceDebout()) b.demanderPlaceDebout(this);
    }
    @Override protected void choixChangerPlace(Bus b, int arret) {
        if (estAssis() && b.aPlaceDebout()) b.demanderChangerEnDebout(this);
        else if (estDebout() && b.aPlaceAssise()) b.demanderChangerEnAssis(this);
    }
}
