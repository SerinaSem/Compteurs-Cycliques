public class CompteurCompose implements Compteur {
    private final CompteurSimple courant;
    private final CompteurCompose suivant;

    public CompteurCompose(CompteurSimple courant) {
        this(courant, null);
    }

    public CompteurCompose(CompteurSimple courant, CompteurCompose suivant) {
        this.courant = courant;
        this.suivant = suivant;
    }

    @Override
    public boolean inc() {
        boolean ok = courant.inc();
        if (!ok && suivant != null) {
            ok = suivant.inc();
        }
        return ok; 
    }

    
    @Override
    public String toString() {
        if (suivant == null) {
            return courant.toString();
        } else {
            return suivant.toString() + ", " + courant.toString();
        }
    }
}
