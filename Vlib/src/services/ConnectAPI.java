package services;

import modele.Carte;
import modele.Station;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class ConnectAPI {

    private static final String URL_API = 
        "https://opendata.paris.fr/api/records/1.0/search/?dataset=velib-disponibilite-en-temps-reel&q=&rows=100";

    public static Carte charger() {
        Carte carte = new Carte();

        try {
            URL url = new URL(URL_API);
            InputStream is = url.openStream();

            // Lecture ultra-robuste de tout le JSON en une seule fois
            String jsonText = new String(is.readAllBytes(), StandardCharsets.UTF_8).trim();

            // Pour voir ce que reçoit vraiment le programme (utile pour debug)
            // System.out.println("Début de la réponse : " + jsonText.substring(0, 300));

            JSONObject root = new JSONObject(jsonText);
            JSONArray records = root.getJSONArray("records");

            for (int i = 0; i < records.length(); i++) {
                JSONObject f = records.getJSONObject(i).getJSONObject("fields");

                String num = f.optString("stationcode", "???");
                String nom = f.optString("name", "Station inconnue");
                String statut = f.optString("is_installed", "NON").equals("OUI") ? "Ouvert" : "Fermé";

                String arr = "Inconnu";
                String codeInsee = f.optString("code_insee_commune", "");
                if (num.length() >= 2) {
                    String prefix = num.substring(0, 2);
                    if (codeInsee.startsWith("75")) arr = prefix;
                    else if (codeInsee.startsWith("92")) arr = "92";
                    else if (codeInsee.startsWith("93")) arr = "93";
                    else if (codeInsee.startsWith("94")) arr = "94";
                    else if (nom.toLowerCase().contains("mobile")) arr = "Mobile";
                }

                int cap = f.optInt("capacity", 0);
                int velos = f.optInt("numbikesavailable", 0);
                int docks = f.optInt("numdocksavailable", 0);

                carte.ajouter(new Station(num, nom, statut, arr, cap, velos, docks));
            }

            System.out.println("✅ " + records.length() + " stations chargées avec succès !");

        } catch (Exception e) {
            System.err.println("Erreur API : " + e.getMessage());
            e.printStackTrace();
        }
        return carte;
    }
}