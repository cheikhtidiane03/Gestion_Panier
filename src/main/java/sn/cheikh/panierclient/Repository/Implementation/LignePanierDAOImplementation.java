package sn.cheikh.panierclient.Repository.Implementation;

import sn.cheikh.panierclient.Model.LignePanier;
import sn.cheikh.panierclient.Repository.ILignePanierDAO;
import sn.cheikh.panierclient.config.FactoryJPA;

import javax.persistence.EntityManager;
import java.util.List;

public class LignePanierDAOImplementation extends GenericDAOImplementation<LignePanier, Long> implements ILignePanierDAO {

    @Override
    public List<LignePanier> findByPanierId(Long panierId) {
        EntityManager em = FactoryJPA.getManager();
        try {
            return em.createQuery(
                            "SELECT l FROM LignePanier l JOIN FETCH l.produit WHERE l.panier.id = :panierId",
                            LignePanier.class)
                    .setParameter("panierId", panierId)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}