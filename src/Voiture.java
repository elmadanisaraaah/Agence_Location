public class Voiture extends Vehicule implements Louable {
    //Attribut
    public int nbrplaces;
    //constructeur
    public Voiture(String marque, String modele, int annee, int nbrplaces){
        super(marque, modele, annee);
        this.nbrplaces = nbrplaces;
    }
    //getter
    public int getNbrplaces(){return nbrplaces;}
    //setter
    public void setNbrplaces(int nbrplaces){this.nbrplaces = nbrplaces;}
    //afficher
    @Override
    public void afficher(){
        super.afficher();
        System.out.println("nbrplaces:" + this.nbrplaces);
    }
    //calling interfaces function
    @Override
    public void louer(){
        if(isDisponible()){
            setDisponible(false);
            System.out.println("la voiture a ete louer avec success !");
        }else{
            System.out.println("la voiture est deja louer!");
        }
    }
    @Override
    public void retourner(){
        if(!isDisponible()){
            setDisponible(true);
            System.out.println("la voiture retourner avces success!");
        }else{
            System.out.println("la voiture est deja disponible!");
        }
    }
}
