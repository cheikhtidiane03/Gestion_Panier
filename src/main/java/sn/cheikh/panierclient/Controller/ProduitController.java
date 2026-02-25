package sn.cheikh.panierclient.Controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import sn.cheikh.panierclient.Model.Produit;
import sn.cheikh.panierclient.Service.ProduitService;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class ProduitController implements Initializable {

    @FXML private TextField tfLibelle;
    @FXML private TextField tfQuantite;
    @FXML private TextField tfPrix;
    @FXML private DatePicker dpDatePeremption;
    @FXML private TableView<Produit> tableView;
    @FXML private TableColumn<Produit, Long> colId;
    @FXML private TableColumn<Produit, String> colLibelle;
    @FXML private TableColumn<Produit, Integer> colQuantite;
    @FXML private TableColumn<Produit, Double> colPrix;
    @FXML private TableColumn<Produit, LocalDate> colDate;
    @FXML private TextField tfRecherche;
    @FXML private Label lblMessage;

    private final ProduitService produitService = new ProduitService();
    private Produit produitSelectionne = null;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colLibelle.setCellValueFactory(new PropertyValueFactory<>("libelle"));
        colQuantite.setCellValueFactory(new PropertyValueFactory<>("quantite"));
        colPrix.setCellValueFactory(new PropertyValueFactory<>("prix"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("datePeremption"));

        // Colorier en rouge les produits proches de péremption
        tableView.setRowFactory(tv -> new TableRow<Produit>() {
            @Override
            protected void updateItem(Produit item, boolean empty) {
                super.updateItem(item, empty);
                if (item == null || empty) {
                    setStyle("");
                } else if (produitService.estProchePeRemption(item)) {
                    setStyle("-fx-background-color: #FFCCCC;");
                } else {
                    setStyle("");
                }
            }
        });

        tableView.getSelectionModel().selectedItemProperty().addListener((obs, old, sel) -> {
            if (sel != null) remplirFormulaire(sel);
        });

        chargerProduits();
    }

    @FXML
    private void sauvegarder() {
        try {
            String libelle = tfLibelle.getText().trim();
            int quantite = Integer.parseInt(tfQuantite.getText().trim());
            double prix = Double.parseDouble(tfPrix.getText().trim());
            LocalDate date = dpDatePeremption.getValue();

            if (produitSelectionne == null) {
                produitService.ajouterProduit(libelle, quantite, prix, date);
                afficherSucces("Produit ajouté avec succès.");
            } else {
                produitSelectionne.setLibelle(libelle);
                produitSelectionne.setQuantite(quantite);
                produitSelectionne.setPrix(prix);
                produitSelectionne.setDatePeremption(date);
                produitService.modifierProduit(produitSelectionne);
                afficherSucces("Produit modifié avec succès.");
            }
            reinitialiserFormulaire();
            chargerProduits();
        } catch (NumberFormatException e) {
            afficherErreur("Quantité et prix doivent être des nombres valides.");
        } catch (Exception e) {
            afficherErreur(e.getMessage());
        }
    }

    @FXML
    private void supprimer() {
        Produit sel = tableView.getSelectionModel().getSelectedItem();
        if (sel == null) {
            afficherErreur("Sélectionnez un produit à supprimer.");
            return;
        }
        try {
            produitService.supprimerProduit(sel.getId());
            afficherSucces("Produit \"" + sel.getLibelle() + "\" supprimé.");
            reinitialiserFormulaire();
            chargerProduits();
        } catch (Exception e) {
            afficherErreur(e.getMessage());
        }
    }

    @FXML
    private void rechercher() {
        String txt = tfRecherche.getText().trim();
        if (txt.isEmpty()) {
            chargerProduits();
        } else {
            tableView.setItems(FXCollections.observableArrayList(
                    produitService.rechercherParLibelle(txt)));
        }
    }

    @FXML
    private void nouveau() {
        reinitialiserFormulaire();
        afficherInfo("Formulaire réinitialisé.");
    }

    private void remplirFormulaire(Produit p) {
        produitSelectionne = p;
        tfLibelle.setText(p.getLibelle());
        tfQuantite.setText(String.valueOf(p.getQuantite()));
        tfPrix.setText(String.valueOf(p.getPrix()));
        dpDatePeremption.setValue(p.getDatePeremption());
        clearMessage();
    }

    private void reinitialiserFormulaire() {
        produitSelectionne = null;
        tfLibelle.clear();
        tfQuantite.clear();
        tfPrix.clear();
        dpDatePeremption.setValue(null);
        tableView.getSelectionModel().clearSelection();
    }

    private void chargerProduits() {
        tableView.setItems(FXCollections.observableArrayList(produitService.getTousProduits()));
    }

    private void afficherSucces(String msg) {
        lblMessage.setText("✔ " + msg);
        lblMessage.getStyleClass().setAll("msg-succes");
    }

    private void afficherErreur(String msg) {
        lblMessage.setText("✘ " + msg);
        lblMessage.getStyleClass().setAll("msg-erreur");
    }

    private void afficherInfo(String msg) {
        lblMessage.setText("ℹ " + msg);
        lblMessage.getStyleClass().setAll("msg-info");
    }

    private void clearMessage() {
        lblMessage.setText("");
        lblMessage.getStyleClass().setAll();
    }
}