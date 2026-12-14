package tec;
/** Contrat commun des jauges. */
interface IJauge {
    boolean estBleu();
    boolean estVert();
    boolean estRouge();
    void incrementer();
    void decrementer();
    long valeur();
}
