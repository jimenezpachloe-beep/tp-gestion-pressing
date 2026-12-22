public class Main {
    public static void main(String[] args) {
        // creation de 2 vetements ( etat initial en traitement) 
        Vetement costume = new Vetement("Costume noir");
        Vetement chemise = new Vetement("Chemise blanche");

        // test 1 : tentative de recuperation d'un habit encore en traitement
        costume.recuperer();

        // test 2 : la chemise devient prete puis on affiche les 2 etats
        chemise.marquerPret();
        System.out.println(costume);
        System.out.println(chemise);

        // test 3 : recuperation de la chemise et verification de son nouvel etat 
        chemise.recuperer();
        System.out.println(chemise);
    }
}
