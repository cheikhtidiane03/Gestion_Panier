package sn.cheikh.panierclient.Service;

import sn.cheikh.panierclient.Model.Produit;
import sn.cheikh.panierclient.Repository.IProduitDAO;
import sn.cheikh.panierclient.Repository.Implementation.ProduitDAOImplementation;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class ProduitService {

    private final IProduitDAO produitDAO;

    public ProduitService() {
        this.produitDAO = new ProduitDAOImplementation();
    }


    public Produit ajouterProduit(String libelle, int quantite, double prix, LocalDate datePeremption) {
        valider(libelle, quantite, prix);
        return produitDAO.save(new Produit(libelle, quantite, prix, datePeremption));
    }

    public Produit modifierProduit(Produit produit) {
        valider(produit.getLibelle(), produit.getQuantite(), produit.getPrix());
        return produitDAO.update(produit);
    }

    public void supprimerProduit(Long id) {
        produitDAO.delete(id);
    }

    public List<Produit> getTousProduits() {
        return produitDAO.findAll();
    }


    public List<Produit> rechercherParLibelle(String libelle) {
        return produitDAO.findByLibelle(libelle);
    }


    public boolean estProchePeRemption(Produit p) {
        if (p.getDatePeremption() == null) return false;
        return !p.getDatePeremption().isAfter(LocalDate.now().plusDays(7));
    }

    private void valider(String libelle, int quantite, double prix) {
        if (libelle == null || libelle.isBlank())
            throw new IllegalArgumentException("Le libellé est obligatoire.");
        if (quantite < 0)
            throw new IllegalArgumentException("La quantité ne peut pas être négative.");
        if (prix < 0)
            throw new IllegalArgumentException("Le prix ne peut pas être négatif.");
    }
}