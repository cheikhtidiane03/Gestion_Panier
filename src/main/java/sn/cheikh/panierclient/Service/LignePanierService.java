package sn.cheikh.panierclient.Service;

import sn.cheikh.panierclient.Model.LignePanier;
import sn.cheikh.panierclient.Model.Panier;
import sn.cheikh.panierclient.Model.Produit;
import sn.cheikh.panierclient.Repository.ILignePanierDAO;
import sn.cheikh.panierclient.Repository.Implementation.LignePanierDAOImplementation;

import java.util.List;

public class LignePanierService {

    private final ILignePanierDAO ligneDAO;

    public LignePanierService() {
        this.ligneDAO = new LignePanierDAOImplementation();
    }


    public LignePanier ajouterLigne(Panier panierSelectionne, Produit produit, int quantite) {
        if (produit == null) throw new IllegalArgumentException("Produit obligatoire.");
        Panier panier = null;
        if (panier == null) throw new IllegalArgumentException("Panier obligatoire.");
        if (quantite <= 0) throw new IllegalArgumentException("La quantité doit être > 0.");
        if (quantite > produit.getQuantite())
            throw new IllegalArgumentException("Stock insuffisant. Disponible: " + produit.getQuantite());

        return ligneDAO.save(new LignePanier(produit, quantite, panier));
    }

    public LignePanier modifierLigne(LignePanier ligne) {
        if (ligne.getQuantite() <= 0)
            throw new IllegalArgumentException("La quantité doit être > 0.");
        return ligneDAO.update(ligne);
    }

    public void supprimerLigne(Long id) {
        ligneDAO.delete(id);
    }

    public List<LignePanier> getLignesDuPanier(Long panierId) {
        return ligneDAO.findByPanierId(panierId);
    }



}