package tec;

/**
 * Partie commune à tous les caractères de passager.
 * Le patron de méthode gère les contrôles, le bus et la destination ;
 * les sous-classes définissent seulement leurs choix.
 */
public abstract class PassagerAbstrait implements Usager, Passager {
    private final String nom;
    private final int destination;
    private EtatPassager etat;

    /** Construit un passager initialement à l'extérieur. */
    protected PassagerAbstrait(String nom, int destination) {
        if (nom == null || nom.isBlank() || destination <= 0)
            throw new IllegalArgumentException("Nom ou destination invalide");
        this.nom = nom;
        this.destination = destination;
        this.etat = new EtatPassager(EtatPassager.Etat.DEHORS);
    }

    /** Retour contrôlé de la destination, sans exposer le champ mutable. */
    protected final int destination() { return destination; }
    @Override public final String nom() { return nom; }
    @Override public final boolean estDehors() { return etat.estExterieur(); }
    @Override public final boolean estAssis() { return etat.estAssis(); }
    @Override public final boolean estDebout() { return etat.estDebout(); }

    @Override public final void accepterSortie() {
        if (estDehors()) throw new IllegalStateException("Passager déjà dehors");
        etat = new EtatPassager(EtatPassager.Etat.DEHORS);
    }
    @Override public final void accepterPlaceAssise() {
        if (estAssis()) throw new IllegalStateException("Passager déjà assis");
        etat = new EtatPassager(EtatPassager.Etat.ASSIS);
    }
    @Override public final void accepterPlaceDebout() {
        if (estDebout()) throw new IllegalStateException("Passager déjà debout");
        etat = new EtatPassager(EtatPassager.Etat.DEBOUT);
    }

    /** Patron commun de montée ; l'exception publique demeure contrôlée. */
    @Override public final void monterDans(Transport transport) throws UsagerInvalideException {
        try {
            if (!(transport instanceof Bus)) throw new IllegalArgumentException("Transport incompatible");
            if (!estDehors()) throw new IllegalStateException("Passager déjà monté");
            choixPlaceMontee((Bus) transport);
        } catch (RuntimeException e) {
            throw new UsagerInvalideException("Montée refusée : " + e.getMessage(), this, transport);
        }
    }

    /** Patron commun à chaque arrêt : sortie prioritaire à destination. */
    @Override public final void nouvelArret(Bus bus, int numeroArret) {
        if (bus == null || numeroArret <= 0) throw new IllegalArgumentException("Arrêt ou bus invalide");
        if (estDehors()) throw new IllegalStateException("Un passager dehors reçoit un arrêt");
        if (numeroArret > destination) throw new IllegalStateException("Destination dépassée");
        if (numeroArret == destination) bus.demanderSortie(this);
        else choixChangerPlace(bus, numeroArret);
    }

    /** Choix variable à la montée, exécuté par le patron commun. */
    protected abstract void choixPlaceMontee(Bus bus);
    /** Choix variable aux arrêts avant destination. */
    protected abstract void choixChangerPlace(Bus bus, int arret);

    @Override public final String toString() {
        return nom + " " + (estAssis() ? "assis" : estDebout() ? "debout" : "dehors");
    }
}
