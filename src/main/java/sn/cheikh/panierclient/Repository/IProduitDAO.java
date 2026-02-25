package sn.cheikh.panierclient.Repository;

import sn.cheikh.panierclient.Model.Produit;
import java.util.List;

public interface IProduitDAO extends GenericDAO<Produit, Long> {
    List<Produit> findByLibelle(String libelle);
}