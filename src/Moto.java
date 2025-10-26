public class Moto extends Vehicule implements Louable{
    //Attribut
    public double cylindree ;
    //constructeur
    public Moto(String marque , String modele, int annee , double cylindree){
        super(marque,modele,annee);
        this.cylindree = cylindree;
    }
    //getter
    public double getCylindree(){return cylindree;}
    //setter
    public void setCylindree(double cylindree){this.cylindree = cylindree;}
    //affciher
    @Override
    public void afficher(){
        super.afficher();
        System.out.println("Cylindree:" + this.cylindree);
    }
    //calling interfaces function
    @Override
    public void louer(){
        if(isDisponible()){
            setDisponible(false);
            System.out.println("la moto a ete louer avec success !");
        }else{
            System.out.println("la moto est deja louer!");
        }
    }
    @Override
    public void retourner(){
        if(!isDisponible()){
            setDisponible(true);
            System.out.println("la moto retourner avces success!");
        }else{
            System.out.println("la moto est deja disponible!");
        }
    }
}
