public class Velo extends Vehicule{
    //attribut
    public String type;
    //constructeur
    public Velo(String marque, String modele, int annee, String type){
        super(marque, modele, annee);
        this.type = type;
    }
    //getters
    public String getType(){return type;}
    //setter
    public void setType(String type){this.type = type;}
    //affciher
    @Override
    public void afficher(){
        super.afficher();
        System.out.println("Type:" + this.type);
    }
}
