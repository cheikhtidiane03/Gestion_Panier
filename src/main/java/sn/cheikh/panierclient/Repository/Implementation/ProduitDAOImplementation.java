package sn.cheikh.panierclient.Repository.Implementation;

import sn.cheikh.panierclient.Model.Produit;
import sn.cheikh.panierclient.Repository.IProduitDAO;
import sn.cheikh.panierclient.config.FactoryJPA;

import javax.persistence.EntityManager;
import java.util.List;

public class ProduitDAOImplementation extends GenericDAOImplementation<Produit, Long> implements IProduitDAO {

    @Override
    public List<Produit> findByLibelle(String libelle) {
        EntityManager em = FactoryJPA.getManager();
        try {
            return em.createQuery(
                            "SELECT p FROM Produit p WHERE LOWER(p.libelle) LIKE :lib", Produit.class)
                    .setParameter("lib", "%" + libelle.toLowerCase() + "%")
                    .getResultList();
        } finally {
            em.close();
        }
    }
}