import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);


                System.out.println("Saisie Voiture:");
                System.out.print("Marque: "); String marqueV = sc.nextLine();
                System.out.print("Modèle: "); String modeleV = sc.nextLine();
                System.out.print("Prix par jour: "); double prixV = sc.nextDouble();
                System.out.print("Nombre de jours: "); int joursV = sc.nextInt();
                System.out.print("Nombre de places: "); int places = sc.nextInt();
                sc.nextLine();

                Voiture voiture = new Voiture(marqueV, modeleV, prixV, joursV, places);


                voiture.afficherInfos();


                System.out.println("\nSaisie Camion:");
                System.out.print("Marque: "); String marqueC = sc.nextLine();
                System.out.print("Modèle: "); String modeleC = sc.nextLine();
                System.out.print("Prix par jour: "); double prixC = sc.nextDouble();
                System.out.print("Nombre de jours: "); int joursC = sc.nextInt();
                System.out.print("Capacité en tonnes: "); double capacite = sc.nextDouble();

                Camion camion = new Camion(marqueC, modeleC, prixC, joursC, capacite);


                camion.afficherInfos();

                sc.close();
            }
        }
