package sn.cheikh.panierclient.Utilitaire;

import javafx.fxml.FXMLLoader;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;

public class Navigation {

    public static void loadView(String fxml, StackPane stackPane) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    Navigation.class.getResource("/sn/cheikh/panierclient/views/" + fxml)
            );
            Pane view = loader.load();
            stackPane.getChildren().setAll(view);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}