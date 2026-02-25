package sn.cheikh.panierclient.Service;

import sn.cheikh.panierclient.Model.Panier;
import sn.cheikh.panierclient.Repository.IPanierDAO;
import sn.cheikh.panierclient.Repository.Implementation.PanierDAOImplementation;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class PanierService {

    private final IPanierDAO panierDAO;

    public PanierService() {
        this.panierDAO = new PanierDAOImplementation();
    }

    public Panier ajouterPanier(String nomComplet) {
        if (nomComplet == null || nomComplet.isBlank()) {
            throw new IllegalArgumentException("Le nom complet est obligatoire.");
        }
        Panier panier = new Panier(nomComplet.trim(), LocalDate.now());
        return panierDAO.save(panier);
    }

    public List<Panier> getTousPaniers() {
        return panierDAO.findAll();
    }


    public void supprimerPanier(Long id) {
        panierDAO.delete(id);
    }
}