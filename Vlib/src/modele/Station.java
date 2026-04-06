package modele;

//UNE station Vélib
public class Station {

    // Gardent les infos de la station
    private String numero;          
    private String nom;             
    private String statut;          //Ouvert ou Fermé
    private String arrondissement;  //13
    private int capacite;           //Places au total
    private int velosDispo;         
    private int docksDispo;         //combien de bornes libres pour rendre le vélo

    // Constructeur : quand on crée une nouvelle station, on donne toutes les infos
    public Station(String num, String n, String s, String arr, int cap, int v, int d) {
        this.numero = num;
        this.nom = n;
        this.statut = s;
        this.arrondissement = arr;     //Stock "13" pour le 13e arr par ex
        this.capacite = cap;
        this.velosDispo = v;
        this.docksDispo = d;
    }

    //Lis les infos
    public String getNumero() { return numero; }
    public String getNom() { return nom; }
    public String getStatut() { return statut; }
    public String getArrondissement() { return arrondissement; }  //Pour le filtre
    public int getCapacite() { return capacite; }
    public int getVelosDispo() { return velosDispo; }
    public int getDocksDispo() { return docksDispo; }

    //Affiche la station dans la liste, ça montre ça
    public String toString() {
        return numero + " - " + nom;
    }
}