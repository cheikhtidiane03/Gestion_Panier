package sn.cheikh.panierclient.Controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import sn.cheikh.panierclient.Model.LignePanier;
import sn.cheikh.panierclient.Model.Panier;
import sn.cheikh.panierclient.Model.Produit;
import sn.cheikh.panierclient.Service.LignePanierService;
import sn.cheikh.panierclient.Service.ProduitService;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class LignePanierController implements Initializable {

    @FXML private ComboBox<Produit> cbProduit;
    @FXML private TextField tfQuantite;
    @FXML private TableView<LignePanier> tableView;
    @FXML private TableColumn<LignePanier, Long> colId;
    @FXML private TableColumn<LignePanier, String> colProduit;
    @FXML private TableColumn<LignePanier, Integer> colQuantite;
    @FXML private TableColumn<LignePanier, Double> colSousTotal;
    @FXML private Label lblTotal;
    @FXML private Label lblMessage;

    private final LignePanierService ligneService = new LignePanierService();
    private final ProduitService produitService = new ProduitService();

    private LignePanier ligneSelectionnee = null;
    private Panier panierSelectionne;

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));


        colProduit.setCellValueFactory(cellData -> {
            Produit produit = cellData.getValue().getProduit();
            return new javafx.beans.property.SimpleStringProperty(
                    produit != null ? produit.getLibelle() : "?"
            );
        });

        colQuantite.setCellValueFactory(new PropertyValueFactory<>("quantite"));
        colSousTotal.setCellValueFactory(new PropertyValueFactory<>("sousTotal"));

        // Charger les produits dans le ComboBox
        cbProduit.setItems(FXCollections.observableArrayList(produitService.getTousProduits()));


        tableView.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, sel) -> {
            if (sel != null) remplirFormulaire(sel);
        });


        if (panierSelectionne != null) {
            chargerLignes(panierSelectionne.getId());
        }
    }

    @FXML
    private void ajouterLigne() {
        try {
            Produit produit = cbProduit.getValue();
            int quantite = Integer.parseInt(tfQuantite.getText().trim());

            if (produit == null) {
                afficherErreur("Veuillez choisir un produit.");
                return;
            }

            if (panierSelectionne == null) {
                afficherErreur("Panier non sélectionné.");
                return;
            }

            ligneService.ajouterLigne(panierSelectionne, produit, quantite);
            afficherSucces("Ligne ajoutée avec succès.");
            reinitialiserFormulaire();
            chargerLignes(panierSelectionne.getId());

        } catch (NumberFormatException e) {
            afficherErreur("Quantité invalide.");
        } catch (Exception e) {
            afficherErreur(e.getMessage());
        }
    }

    @FXML
    private void modifierLigne() {
        try {
            if (ligneSelectionnee == null) {
                afficherErreur("Sélectionnez une ligne à modifier.");
                return;
            }

            int quantite = Integer.parseInt(tfQuantite.getText().trim());
            ligneSelectionnee.setQuantite(quantite);
            ligneService.modifierLigne(ligneSelectionnee);

            afficherSucces("Ligne modifiée avec succès.");
            reinitialiserFormulaire();
            chargerLignes(panierSelectionne.getId());

        } catch (NumberFormatException e) {
            afficherErreur("Quantité invalide.");
        } catch (Exception e) {
            afficherErreur(e.getMessage());
        }
    }

    @FXML
    private void supprimerLigne() {
        if (ligneSelectionnee == null) {
            afficherErreur("Sélectionnez une ligne à supprimer.");
            return;
        }
        try {
            ligneService.supprimerLigne(ligneSelectionnee.getId());
            afficherSucces("Ligne supprimée.");
            reinitialiserFormulaire();
            chargerLignes(panierSelectionne.getId());
        } catch (Exception e) {
            afficherErreur(e.getMessage());
        }
    }

    private void remplirFormulaire(LignePanier ligne) {
        ligneSelectionnee = ligne;
        cbProduit.setValue(ligne.getProduit());
        tfQuantite.setText(String.valueOf(ligne.getQuantite()));
        clearMessage();
    }

    private void reinitialiserFormulaire() {
        ligneSelectionnee = null;
        cbProduit.getSelectionModel().clearSelection();
        tfQuantite.clear();
        tableView.getSelectionModel().clearSelection();
    }

    private void chargerLignes(Long panierId) {
        List<LignePanier> lignes = ligneService.getLignesDuPanier(panierId);
        tableView.setItems(FXCollections.observableArrayList(lignes));
        calculerTotal(lignes);
    }

    private void calculerTotal(List<LignePanier> lignes) {
        double total = lignes.stream().mapToDouble(LignePanier::getSousTotal).sum();
        lblTotal.setText("Total : " + total + " FCFA");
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
        lblMessage.getStyleClass().clear();
    }

    public void setPanierSelectionne(Panier panier) {
        this.panierSelectionne = panier;
        chargerLignes(panier.getId());
    }
    @FXML
    private void genererTicket() {
        if (panierSelectionne == null) {
            afficherErreur("Aucun panier sélectionné.");
            return;
        }

        StringBuilder ticket = new StringBuilder();
        ticket.append("=== Ticket du Panier ===\n");

        for (LignePanier ligne : tableView.getItems()) {
            ticket.append(ligne.getProduit().getLibelle())
                    .append(" x")
                    .append(ligne.getQuantite())
                    .append(" = ")
                    .append(ligne.getSousTotal())
                    .append(" FCFA\n");
        }

        ticket.append("-------------------------\n")
                .append("Total : ")
                .append(" FCFA\n");

        // Afficher dans le TextArea si tu en as un
        // sinon tu peux juste afficher un message
        System.out.println(ticket.toString());
        afficherSucces("Ticket généré (voir console).");
    }
}