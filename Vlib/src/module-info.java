module Vlib {
	requires javafx.controls;
	requires javafx.fxml;
	requires org.json;
	
	exports application;           // ← indispensable pour la classe Main
    opens application to javafx.graphics;
    opens controleur to javafx.fxml;
    opens modele to javafx.base;
}
