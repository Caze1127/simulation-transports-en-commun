package tec;
/** Compteur entier entre deux seuils strictement ordonnés. */
final class JaugeNaturel implements IJauge {
    private final long vigieMin, vigieMax;
    private long valeur;
    /** @throws IllegalArgumentException si min >= max */
    JaugeNaturel(long min, long max, long depart) {
        if (min >= max) throw new IllegalArgumentException("Seuils invalides : min doit être strictement inférieur à max");
        this.vigieMin = min; this.vigieMax = max; this.valeur = depart;
    }
    @Override public boolean estBleu() { return valeur <= vigieMin; }
    @Override public boolean estVert() { return valeur > vigieMin && valeur < vigieMax; }
    @Override public boolean estRouge() { return valeur >= vigieMax; }
    @Override public void incrementer() { if (valeur == Long.MAX_VALUE) throw new IllegalStateException("Dépassement jauge"); valeur++; }
    @Override public void decrementer() { if (valeur == Long.MIN_VALUE) throw new IllegalStateException("Dépassement jauge"); valeur--; }
    /** @return niveau courant */
    @Override public long valeur() { return valeur; }
    @Override public String toString() { return "<" + valeur + " [" + vigieMin + "," + vigieMax + "]>"; }
}
