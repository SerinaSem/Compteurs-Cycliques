public class CompteurSimple implements Compteur {
    private final int min;
    private final int max;
    private final String unite;
    private int valeur;

    public CompteurSimple(int min, int max, String unite) {
        this.min = min;
        this.max = max;
        this.unite = unite;
        this.valeur = min;
    }

    @Override
    public boolean inc() {
        if (valeur < max) {
            valeur++;
            return true;
        } else {
            valeur = min;
            return false;
        }
    }

    @Override
    public String toString() {
        return unite + " : " + valeur;
    }
}
