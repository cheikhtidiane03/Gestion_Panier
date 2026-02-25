package sn.cheikh.panierclient;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import sn.cheikh.panierclient.config.FactoryJPA;

import java.io.IOException;

public class HelloApplication extends Application {

    @Override
    public void start(Stage primaryStage) throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/sn/cheikh/panierclient/views/main-view.fxml")
        );

        BorderPane root = loader.load();

        Scene scene = new Scene(root, 1000, 650);

        primaryStage.setTitle("Gestion Panier");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    @Override
    public void stop() {
        FactoryJPA.close();
    }

    public static void main(String[] args) {
        launch(args);
    }
}