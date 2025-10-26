public class Camion extends Vehicule  {
    //Attribut
    public double capacite ;
    //Constructeur
    public Camion(String marque , String modele ,int annee , double capacite){
        super(marque, modele, annee);
        this.capacite = capacite;
    }
    //getters
    public double getCapacite(){return capacite;}
    //setter
    public void setCapacite(double capacite){this.capacite = capacite;}
    //afficher
    @Override
    public void afficher(){
        super.afficher();
        System.out.println("Capacite:" + this.capacite);
    }
}
