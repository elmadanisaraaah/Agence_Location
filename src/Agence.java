public class Agence {
    private Vehicule[] vehicules;
    private int nbrvehicules = 0;
    //Constucteur
    public Agence(){
        this.vehicules = new Vehicule[100];
        this.nbrvehicules = 0;
    }
    //Ajout
    public boolean ajoutVehicule(Vehicule vehicule){
        if(nbrvehicules >= 100){
            return false;
        }
        vehicules[nbrvehicules++] = vehicule;
        return true;
    }
    //recherche par modele
    public Vehicule recherche(String modele){
        for(int i = 0 ; i  < nbrvehicules ; i++){
            if(vehicules[i].getModele().equalsIgnoreCase(modele)){
                return vehicules[i];
            }
        }
        return null;
    }
    //AfficherDisponible
    public void afficherDisponible(){
        for(int i = 0 ; i < nbrvehicules ; i++){
            if(vehicules[i].isDisponible()){
                vehicules[i].afficher();
            }else{
                System.out.println("cette vehicule est pas disponible.");
            }
        }
    }
}
