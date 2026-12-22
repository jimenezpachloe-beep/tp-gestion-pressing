// represente un vetement donne au pressing et son etat de traitement
public class Vetement {
    private String libelle; // nom ou description de l'habit
    private boolean pretARecuperer; // false = en traitement, true = pret

    //constructeur: un vetement depose commence tjrs en traitement
    public Vetement(String libelle) {
        this.libelle = libelle;
        this.pretARecuperer = false;
    }

    // etat du vetement change a peut etre recupere
    public void marquerPret() {
        pretARecuperer = true;
    }

    // tente de recuperer l'habit uniquement si il est pret
    public void recuperer() {
        if (!pretARecuperer) {
            System.out.println("Pas encore pret : " + libelle);
            return;
        }
        pretARecuperer = false; // l'habit est remis au client
        System.out.println("Recupere : " + libelle);
    }

    // retourne vrai si l'habit est pret a etre recupere
    public boolean isPretARecuperer() {
        return pretARecuperer;
    }

    // affiche le libelle suivi de l'etat courant du vetement
    @Override
    public String toString() {
        String etat = pretARecuperer ? "Pret a recuperer" : "En traitement";
        return libelle + " [" + etat + "]";
    }
}
