package modele;

import java.util.ArrayList;
import java.util.List;

//Contient TOUTES les stations
public class Carte {

    //Liste qui garde toutes les stations en mémoire
    private List<Station> stations = new ArrayList<>();

    //Ajoute une station dans la liste
    public void ajouter(Station s) {
        stations.add(s);
    }

    //Renvoie toutes les stations (pour afficher au début)
    public List<Station> getToutes() {
        return stations;
    }

    //Filtre selon les cases cochées
    public List<Station> filtrer(List<String> casesCochees) {
        // Si rien n’est coché on montre tout (logique mdrr..)
        if (casesCochees.isEmpty()) {
            return stations;
        }

        // Sinon on crée une nouvelle liste ellee est vide
        List<Station> resultat = new ArrayList<>();

        //On regarde chaque station une par une
        for (Station s : stations) {
            //Si l’arrondissement de la station est dans les cases cochées...
            if (casesCochees.contains(s.getArrondissement())) {
                resultat.add(s);   //on la garde
            }
        }
        return resultat;  // on renvoie seulement les stations voulues
    }
}