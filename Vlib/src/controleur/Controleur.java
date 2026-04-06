package controleur;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import modele.Carte;
import modele.Station;
import services.ConnectAPI;

import java.util.ArrayList;
import java.util.List;

public class Controleur {

    @FXML private TableView<Station> table;
    @FXML private TableColumn<Station, String> colNum, colNom, colStatut, colArr;

    @FXML private Label lblNum, lblNom, lblStatut, lblArr, lblCap, lblVelos, lblDocks;

    // Toutes les cases à cocher (exactement comme dans le FXML)
    @FXML private CheckBox cb01, cb02, cb03, cb04, cb05, cb06, cb07, cb08, cb09, cb10;
    @FXML private CheckBox cb11, cb12, cb13, cb14, cb15, cb16, cb17, cb18, cb19, cb20;
    @FXML private CheckBox cb92, cb93, cb94, cbMobile;

    private Carte carte;

    @FXML
    public void initialize() {
        carte = ConnectAPI.charger();

        colNum.setCellValueFactory(new PropertyValueFactory<>("numero"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colStatut.setCellValueFactory(new PropertyValueFactory<>("statut"));
        colArr.setCellValueFactory(new PropertyValueFactory<>("arrondissement"));

        table.setItems(FXCollections.observableArrayList(carte.getToutes()));

        table.setRowFactory(tv -> {
            TableRow<Station> row = new TableRow<>();
            row.setOnMouseClicked(e -> {
                if (e.getClickCount() == 2 && !row.isEmpty()) {
                    montrerDetails(row.getItem());
                }
            });
            return row;
        });
    }

    @FXML
    private void filtrer() {
        List<String> cochees = new ArrayList<>();

        if (cb01.isSelected()) cochees.add("01");
        if (cb02.isSelected()) cochees.add("02");
        if (cb03.isSelected()) cochees.add("03");
        if (cb04.isSelected()) cochees.add("04");
        if (cb05.isSelected()) cochees.add("05");
        if (cb06.isSelected()) cochees.add("06");
        if (cb07.isSelected()) cochees.add("07");
        if (cb08.isSelected()) cochees.add("08");
        if (cb09.isSelected()) cochees.add("09");
        if (cb10.isSelected()) cochees.add("10");
        if (cb11.isSelected()) cochees.add("11");
        if (cb12.isSelected()) cochees.add("12");
        if (cb13.isSelected()) cochees.add("13");
        if (cb14.isSelected()) cochees.add("14");
        if (cb15.isSelected()) cochees.add("15");
        if (cb16.isSelected()) cochees.add("16");
        if (cb17.isSelected()) cochees.add("17");
        if (cb18.isSelected()) cochees.add("18");
        if (cb19.isSelected()) cochees.add("19");
        if (cb20.isSelected()) cochees.add("20");

        if (cb92.isSelected()) cochees.add("92");
        if (cb93.isSelected()) cochees.add("93");
        if (cb94.isSelected()) cochees.add("94");
        if (cbMobile.isSelected()) cochees.add("Mobile");

        List<Station> listeFiltree = carte.filtrer(cochees);
        table.setItems(FXCollections.observableArrayList(listeFiltree));
    }

    @FXML
    private void rafraichir() {
        carte = ConnectAPI.charger();
        table.setItems(FXCollections.observableArrayList(carte.getToutes()));
    }

    @FXML
    private void toutCocher() {
        setAll(true);
    }

    @FXML
    private void toutDecocher() {
        setAll(false);
    }

    private void setAll(boolean valeur) {
        cb01.setSelected(valeur); cb02.setSelected(valeur); cb03.setSelected(valeur);
        cb04.setSelected(valeur); cb05.setSelected(valeur); cb06.setSelected(valeur);
        cb07.setSelected(valeur); cb08.setSelected(valeur); cb09.setSelected(valeur);
        cb10.setSelected(valeur); cb11.setSelected(valeur); cb12.setSelected(valeur);
        cb13.setSelected(valeur); cb14.setSelected(valeur); cb15.setSelected(valeur);
        cb16.setSelected(valeur); cb17.setSelected(valeur); cb18.setSelected(valeur);
        cb19.setSelected(valeur); cb20.setSelected(valeur);
        cb92.setSelected(valeur); cb93.setSelected(valeur); cb94.setSelected(valeur);
        cbMobile.setSelected(valeur);
    }

    private void montrerDetails(Station s) {
        lblNum.setText(s.getNumero());
        lblNom.setText(s.getNom());
        lblStatut.setText(s.getStatut());
        lblArr.setText(s.getArrondissement());
        lblCap.setText(String.valueOf(s.getCapacite()));
        lblVelos.setText(String.valueOf(s.getVelosDispo()));
        lblDocks.setText(String.valueOf(s.getDocksDispo()));
    }
}