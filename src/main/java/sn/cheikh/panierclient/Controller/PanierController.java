package sn.cheikh.panierclient.Controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import sn.cheikh.panierclient.Model.Panier;
import sn.cheikh.panierclient.Service.PanierService;
import sn.cheikh.panierclient.Utilitaire.Navigation;

import java.net.URL;
import java.util.ResourceBundle;

public class PanierController implements Initializable {

    @FXML private TextField tfNomComplet;
    @FXML private TableView<Panier> tableView;
    @FXML private TableColumn<Panier, Long> colId;
    @FXML private TableColumn<Panier, String> colNom;
    @FXML private TableColumn<Panier, String> colDate;
    @FXML private Label lblMessage;

    private final PanierService panierService = new PanierService();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nomComplet"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("dateCreation"));
        chargerPaniers();

        tableView.getSelectionModel().selectedItemProperty().addListener((obs, old, sel) -> {
            if (sel != null) {
                tfNomComplet.setText(sel.getNomComplet());
                clearMessage();
            }
        });
    }

    @FXML
    private void ajouterPanier() {
        String nom = tfNomComplet.getText().trim();
        if (nom.isEmpty()) {
            afficherErreur("Veuillez saisir le nom complet du client.");
            return;
        }
        try {
            panierService.ajouterPanier(nom);
            afficherSucces("Panier créé avec succès.");
            tfNomComplet.clear();
            chargerPaniers();
        } catch (Exception e) {
            afficherErreur(e.getMessage());
        }
    }

    @FXML
    private void ouvrirPanier() {
        Panier sel = tableView.getSelectionModel().getSelectedItem();
        if (sel == null) {
            afficherErreur("Veuillez sélectionner un panier.");
            return;
        }
    }

    @FXML
    private void supprimerPanier() {
        Panier sel = tableView.getSelectionModel().getSelectedItem();
        if (sel == null) {
            afficherErreur("Veuillez sélectionner un panier.");
            return;
        }
        try {
            panierService.supprimerPanier(sel.getId());
            afficherSucces("Panier supprimé.");
            chargerPaniers();
        } catch (Exception e) {
            afficherErreur(e.getMessage());
        }
    }

    private void chargerPaniers() {
        tableView.setItems(FXCollections.observableArrayList(panierService.getTousPaniers()));
    }

    private void afficherSucces(String msg) {
        lblMessage.setText("✔ " + msg);
        lblMessage.getStyleClass().setAll("msg-succes");
    }

    private void afficherErreur(String msg) {
        lblMessage.setText("✘ " + msg);
        lblMessage.getStyleClass().setAll("msg-erreur");
    }

    private void clearMessage() {
        lblMessage.setText("");
        lblMessage.getStyleClass().setAll();
    }
}