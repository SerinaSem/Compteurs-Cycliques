public class TestCompteur {
    static void check(String expected, String result){
        System.out.println("Expected: " + expected + ", Result: " + result + " -> " + (expected.compareTo(result) == 0));
    }
    public static void main(String[] args) {
        Compteur trimestre = new CompteurSimple(1, 4, "Trimestre");
        check("Trimestre : 1", trimestre.toString());
        trimestre.inc();
        trimestre.inc();
        trimestre.inc();
        check("Trimestre : 4", trimestre.toString());
        trimestre.inc();
        check("Trimestre : 1", trimestre.toString());

        CompteurCompose compteur;
        compteur = new CompteurCompose(new CompteurSimple(0, 59, "Minute"),
            new CompteurCompose(new CompteurSimple(0, 23, "Heure"),
            new CompteurCompose(new CompteurSimple(0, 365, "Jour"))));
        check("Jour : 1, Heure : 0, Minute : 0", compteur.toString());
        for(int i = 1; i < 61; i++)
            compteur.inc();
        
        System.out.println(compteur.toString());






        //check("Jour : 7, Heure : 22, Minute : 39", compteur.toString());
        /**for(int i = 1; i < 10000; i++)
            compteur.inc();
        check("Jour : 7, Heure : 22, Minute : 39", compteur.toString());**/
    }
}