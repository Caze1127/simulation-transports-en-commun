package tec;
/** Autobus dont les passagers sont conservés dans un tableau. */
public class Autobus implements Transport, Bus {
    private final IJauge assis;
    private final IJauge debout;
    private final Passager[] passagers;
    private int nombrePassagers = 0;
    private int arret = 0;
    /** Capacité assise et debout. */
    public Autobus(int placesAssises, int placesDebout) {
        if (placesAssises < 0 || placesDebout < 0 || (long) placesAssises + placesDebout > Integer.MAX_VALUE)
            throw new IllegalArgumentException("Capacité invalide");
        passagers = new Passager[placesAssises + placesDebout];
        assis = new JaugeNaturel(-1, placesAssises, 0);
        debout = new JaugeNaturel(-1, placesDebout, 0);
    }
    /** Même capacité pour chacune des deux catégories. */
    public Autobus(int nbPlace) { this(nbPlace, nbPlace); }
    @Override public boolean aPlaceAssise() { return !assis.estRouge(); }
    @Override public boolean aPlaceDebout() { return !debout.estRouge(); }
    private boolean contient(Passager p) {
        for (int i = 0; i < nombrePassagers; i++) if (passagers[i] == p) return true;
        return false;
    }
    private void ajouter(Passager p) {
        if (nombrePassagers >= passagers.length) throw new IllegalStateException("Tableau plein");
        passagers[nombrePassagers++] = p;
    }
    private void retirer(Passager p) {
        for (int i = 0; i < nombrePassagers; i++) if (passagers[i] == p) {
            System.arraycopy(passagers, i+1, passagers, i, nombrePassagers-i-1);
            passagers[--nombrePassagers] = null; return;
        }
        throw new IllegalStateException("Passager non enregistré");
    }
    private void verifierNonPresent(Passager p) {
        if (p == null) throw new IllegalArgumentException("Passager null");
        if (!p.estDehors() || contient(p)) throw new IllegalStateException("Passager déjà enregistré ou intérieur");
    }
    private void verifierPresent(Passager p) {
        if (p == null) throw new IllegalArgumentException("Passager null");
        if (!contient(p)) throw new IllegalStateException("Passager absent du bus");
    }
    @Override public void demanderPlaceAssise(Passager p) {
        verifierNonPresent(p);
        if (!aPlaceAssise()) return;
        p.accepterPlaceAssise(); assis.incrementer(); ajouter(p);
    }
    @Override public void demanderPlaceDebout(Passager p) {
        verifierNonPresent(p);
        if (!aPlaceDebout()) return;
        p.accepterPlaceDebout(); debout.incrementer(); ajouter(p);
    }
    @Override public void demanderChangerEnDebout(Passager p) {
        verifierPresent(p);
        if (!p.estAssis()) throw new IllegalStateException("Passager non assis");
        if (!aPlaceDebout()) return;
        p.accepterPlaceDebout(); assis.decrementer(); debout.incrementer();
    }
    @Override public void demanderChangerEnAssis(Passager p) {
        verifierPresent(p);
        if (!p.estDebout()) throw new IllegalStateException("Passager non debout");
        if (!aPlaceAssise()) return;
        p.accepterPlaceAssise(); debout.decrementer(); assis.incrementer();
    }
    @Override public void demanderSortie(Passager p) {
        verifierPresent(p);
        if (!p.estAssis() && !p.estDebout()) throw new IllegalStateException("Passager enregistré mais dehors");
        boolean etaitAssis = p.estAssis();
        p.accepterSortie();
        if (etaitAssis) assis.decrementer(); else debout.decrementer();
        retirer(p);
    }
    /** Convertit une erreur provenant du passager en erreur contrôlée du client. */
    @Override public void allerArretSuivant() throws UsagerInvalideException {
        if (arret == Integer.MAX_VALUE)
            throw new UsagerInvalideException("Dépassement du numéro d'arrêt", null, this);
        arret++;
        Passager[] copie = java.util.Arrays.copyOf(passagers, nombrePassagers);
        for (Passager p : copie) {
            try {
                if (p == null || p.estDehors()) throw new IllegalStateException("Passager stocké dans un état incohérent");
                p.nouvelArret(this, arret);
            } catch (RuntimeException e) {
                throw new UsagerInvalideException("Erreur à l'arrêt " + arret + " : " + e.getMessage(),
                        p instanceof Usager ? (Usager) p : null, this);
            }
        }
    }
    @Override public String toString() {
        return "[arret:" + arret + ", assis:" + assis.valeur()
            + ", debout:" + debout.valeur() + "]";
    }
}
