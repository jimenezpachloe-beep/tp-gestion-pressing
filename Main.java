public class Main {
    public static void main(String[] args) {
        Vetement costume = new Vetement("Costume noir");
        Vetement chemise = new Vetement("Chemise blanche");

        costume.recuperer();
        chemise.marquerPret();
        System.out.println(costume);
        System.out.println(chemise);
        chemise.recuperer();
        System.out.println(chemise);
    }
}
