import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Agence agence = new Agence();
        Scanner sc = new Scanner(System.in);
        int choix;

        do {
            System.out.println("\n=== MENU AGENCE ===");
            System.out.println("1. Ajouter un véhicule");
            System.out.println("2. Afficher tous les véhicules");
            System.out.println("3. Rechercher un véhicule par modèle");
            System.out.println("4. Louer un véhicule");
            System.out.println("5. Retourner un véhicule");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine(); // consommer le saut de ligne

            switch (choix) {
                case 1 -> {
                    System.out.println("Type de véhicule : 1. Voiture 2. Moto 3. Camion 4. Vélo");
                    int type = sc.nextInt(); sc.nextLine();
                    System.out.print("Marque : "); String marque = sc.nextLine();
                    System.out.print("Modèle : "); String modele = sc.nextLine();
                    System.out.print("Année : "); int annee = sc.nextInt(); sc.nextLine();

                    switch (type) {
                        case 1 -> { System.out.print("Nombre de places : "); int p = sc.nextInt(); sc.nextLine();
                            agence.ajoutVehicule(new Voiture(marque, modele, annee, p)); }
                        case 2 -> { System.out.print("Cylindrée : "); double c = sc.nextDouble(); sc.nextLine();
                            agence.ajoutVehicule(new Moto(marque, modele, annee, c)); }
                        case 3 -> { System.out.print("Capacité : "); double cap = sc.nextDouble(); sc.nextLine();
                            agence.ajoutVehicule(new Camion(marque, modele, annee, cap)); }
                        case 4 -> { System.out.print("Type de vélo : "); String t = sc.nextLine();
                            agence.ajoutVehicule(new Velo(marque, modele, annee, t)); }
                        default -> System.out.println("Type invalide !");
                    }
                }
                case 2 -> {
                    System.out.println("=== Tous les véhicules ===");
                    for(int i = 0; i < agence.nbrvehicules; i++){
                        agence.vehicules[i].afficher();
                        System.out.println("---------------------");
                    }
                }
                case 3 -> {
                    System.out.print("Entrez le modèle à rechercher : "); String modele = sc.nextLine();
                    Vehicule v = agence.recherche(modele);
                    if(v != null) v.afficher();
                    else System.out.println("Aucun véhicule trouvé !");
                }
                case 4 -> {
                    System.out.print("Modèle du véhicule à louer : "); String modele = sc.nextLine();
                    Vehicule v = agence.recherche(modele);
                    if(v != null && v instanceof Louable) ((Louable)v).louer();
                    else System.out.println("Véhicule non louable ou introuvable !");
                }
                case 5 -> {
                    System.out.print("Modèle du véhicule à retourner : "); String modele = sc.nextLine();
                    Vehicule v = agence.recherche(modele);
                    if(v != null && v instanceof Louable) ((Louable)v).retourner();
                    else System.out.println("Véhicule non louable ou introuvable !");
                }
                case 0 -> System.out.println("Au revoir !");
                default -> System.out.println("Choix invalide !");
            }

        } while (choix != 0);

        sc.close();
    }
}
