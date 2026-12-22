public class Vetement {
    private String libelle;
    private boolean pretARecuperer;

    public Vetement(String libelle) {
        this.libelle = libelle;
        this.pretARecuperer = false;
    }

    public void marquerPret() {
        pretARecuperer = true;
    }

    public void recuperer() {
        if (!pretARecuperer) {
            System.out.println("Pas encore pret : " + libelle);
            return;
        }
        pretARecuperer = false;
        System.out.println("Recupere : " + libelle);
    }

    public boolean isPretARecuperer() {
        return pretARecuperer;
    }

    @Override
    public String toString() {
        String etat = pretARecuperer ? "Pret a recuperer" : "En traitement";
        return libelle + " [" + etat + "]";
    }
}
