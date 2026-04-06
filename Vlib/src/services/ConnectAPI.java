package services;

import modele.Carte;
import modele.Station;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.charset.StandardCharsets;

//Cherche les données sur le site de la mairie de Paris
public class ConnectAPI {

    //Charge toutes les stations
    public static Carte charger() {
        Carte carte = new Carte();   //Crée une nouvelle carte vide

        try {
            //Adresse de l’API (elle donne les infos en temps réel)
            String url = "https://opendata.paris.fr/api/explore/v2.1/catalog/datasets/velib-disponibilite-en-temps-reel/records?limit=100";
            
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(new URL(url).openStream(), StandardCharsets.UTF_8));

            StringBuilder json = new StringBuilder();
            String ligne;
            while ((ligne = reader.readLine()) != null) {
                json.append(ligne);
            }
            reader.close();

            //On lit le JSON (Données)
            JSONArray records = new JSONObject(json.toString()).getJSONArray("records");

            //Pour chaque station dans les données
            for (int i = 0; i < records.length(); i++) {
                JSONObject f = records.getJSONObject(i).getJSONObject("fields");

                String num = f.optString("stationcode", "???");
                String nom = f.optString("name", "Station inconnue");
                String statut = f.optString("is_installed", "NON").equals("OUI") ? "Ouvert" : "Fermé";

                //ICI ON DÉCIDE L’ARRONDISSEMENT
                String arr = "Inconnu";
                String codeInsee = f.optString("code_insee_commune", "");
                
                if (num.length() >= 2) {
                    String prefix = num.substring(0, 2);   //13045  13ème
                    if (codeInsee.startsWith("75")) {      //c’est à Paris
                        arr = prefix;                      // 13 pour le 13ème
                    } else if (codeInsee.startsWith("92")) arr = "92";
                    else if (codeInsee.startsWith("93")) arr = "93";
                    else if (codeInsee.startsWith("94")) arr = "94";
                    else if (nom.toLowerCase().contains("mobile")) arr = "Mobile";
                }

                int cap = f.optInt("capacity", 0);
                int velos = f.optInt("numbikesavailable", 0);
                int docks = f.optInt("numdocksavailable", 0);

                //Crée la station et on l’ajoute à la carte
                carte.ajouter(new Station(num, nom, statut, arr, cap, velos, docks));
            }
        } catch (Exception e) {
            System.out.println("Erreur API : " + e.getMessage());
        }
        return carte;
    }
}