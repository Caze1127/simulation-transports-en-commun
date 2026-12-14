package tec;
/** Ne monte qu'assis ; demande à se lever dès trois arrêts avant destination. */
public final class PassagerStresse extends PassagerAbstrait {
    public PassagerStresse(String nom, int destination) { super(nom, destination); }
    public PassagerStresse(int destination) { this("PassagerStresse" + destination, destination); }
    @Override protected void choixPlaceMontee(Bus b) {
        if (b.aPlaceAssise()) b.demanderPlaceAssise(this);
    }
    @Override protected void choixChangerPlace(Bus b, int arret) {
        if (estAssis() && arret >= destination() - 3 && b.aPlaceDebout())
            b.demanderChangerEnDebout(this);
    }
}
