package sn.cheikh.panierclient;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import sn.cheikh.panierclient.Controller.LignePanierController;
import sn.cheikh.panierclient.Model.Panier;         // <-- Import de Panier
import sn.cheikh.panierclient.Utilitaire.Navigation; // <-- Import de Navigation

import java.io.IOException;

public class HelloController {

    @FXML
    private StackPane stackPane;

    private Panier panierSelectionne; // Panier courant à passer au controller

    @FXML
    public void initialize() {
        // Page affichée au démarrage
        openProduits();
    }

    @FXML
    private void openProduits() {
        Navigation.loadView("produit-view.fxml", stackPane);
    }

    @FXML
    private void openPaniers() {
        Navigation.loadView("panier-view.fxml", stackPane);
    }

    @FXML
    private void openLignes() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/sn/cheikh/panierclient/views/ligne-panier.fxml")
            );
            Pane view = loader.load();

            // Récupérer le contrôleur et passer le panier courant
            LignePanierController controller = loader.getController();
            if (panierSelectionne != null) {
                controller.setPanierSelectionne(panierSelectionne);
            }

            // Afficher dans le StackPane
            stackPane.getChildren().setAll(view);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void setPanierSelectionne(Panier panier) {
        this.panierSelectionne = panier;
    }
}