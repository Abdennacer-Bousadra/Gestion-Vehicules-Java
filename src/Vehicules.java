abstract class Vehicule  {
    private String marque;
    private String modele;
    public double prixJour;
    public int nbJours;
    private double calculerMontant;

    abstract double calculerMontant();


    public Vehicule(String marque, String modele, double prixJour, int nbJours) {
        this.marque = marque;
        this.modele = modele;
        this.prixJour = prixJour;
        this.nbJours = nbJours;
    }
    public void afficherInfos() {
        System.out.println("Marque: " + marque);
        System.out.println("Modèle: " + modele);
        System.out.println("Prix/Jour: " + prixJour + " DH");
        System.out.println("Nombre de jours: " + nbJours);
        System.out.println("Montant total: " + calculerMontant() + " DH");
        System.out.println("------------------------");
    }
}


class Voiture extends Vehicule {
    private int nbPlaces;

    public Voiture(String marque, String modele, double prixJour, int nbJours, int nbPlaces) {
        super(marque, modele, prixJour, nbJours);
        this.nbPlaces = nbPlaces;
    }
    @Override
    public double calculerMontant() {
        double montant = prixJour * nbJours;
        if (nbJours >= 7) {
            montant = montant * 0.9; // réduction de 10%
        }
        return montant;
    }

    @Override
    public void afficherInfos() {
        System.out.println("=== VOITURE ===");
        super.afficherInfos();
        System.out.println("Nombre de places: " + nbPlaces);
        System.out.println("------------------------");
    }

}
class Camion extends Vehicule {
    private double capaciteTonnes;

    public Camion(String marque, String modele, double prixJour, int nbJours, double capaciteTonnes) {
        super(marque, modele, prixJour, nbJours);
        this.capaciteTonnes = capaciteTonnes;
    }

    public double fraisChargement() {
        return capaciteTonnes * 200;
    }
    @Override
    public double calculerMontant() {
        return (prixJour * nbJours) + fraisChargement();
    }

    @Override
    public void afficherInfos() {
        System.out.println("=== CAMION ===");
        super.afficherInfos();
        System.out.println("Capacité: " + capaciteTonnes + " tonnes");
        System.out.println("Frais de chargement: " + fraisChargement() + " DH");
        System.out.println("------------------------");
    }
}







