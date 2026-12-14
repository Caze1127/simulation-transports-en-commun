package tec;
/** Représente les trois états d'un passager. Un état est immuable. */
final class EtatPassager {
    enum Etat { ASSIS, DEBOUT, DEHORS }
    private final Etat monEtat;
    /** @param e état du passager */
    EtatPassager(Etat e) { this.monEtat = java.util.Objects.requireNonNull(e); }
    /** @return vrai si le passager est à l'extérieur */
    boolean estExterieur() { return monEtat == Etat.DEHORS; }
    /** @return vrai si le passager est assis */
    boolean estAssis() { return monEtat == Etat.ASSIS; }
    /** @return vrai si le passager est debout */
    boolean estDebout() { return monEtat == Etat.DEBOUT; }
    /** @return vrai si le passager est à l'intérieur */
    boolean estInterieur() { return !estExterieur(); }
    @Override public String toString() { return "<" + monEtat + ">"; }
}
