public class Vehicule {
    //Attribut
    private String marque;
    private String modele;
    private int annee;
    private boolean disponible;
    //Constructeur
    public Vehicule(String marque, String modele, int annee){
        this.marque = marque;
        this.modele = modele;
        this.annee = annee;
        this.disponible = true;
    }
    // getter
    public String getMarque(){return marque;}
    public String getModele(){return modele;}
    public int getAnnee(){return annee;}
    public boolean isDisponible(){return disponible;}
    //setter
    public void setMarque(String marque){this.marque = marque;}
    public void setModele(String modele){this.modele = modele;}
    public void setAnnee(int annee){this.annee = annee;}
    public void setDisponible(boolean disponible){this.disponible = disponible;}
    //afficher()
    public void afficher(){
        System.out.println( 
            "Titre:" + this.marque +
            "modele:" + this.modele +
            "annee:" + this.annee + 
            "disponible:" + (disponible ? "True" : "False")
        );
    }
}
