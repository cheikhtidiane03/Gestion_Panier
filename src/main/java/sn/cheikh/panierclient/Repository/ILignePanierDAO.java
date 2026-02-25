package sn.cheikh.panierclient.Repository;

import sn.cheikh.panierclient.Model.LignePanier;
import java.util.List;

public interface ILignePanierDAO extends GenericDAO<LignePanier, Long> {
    List<LignePanier> findByPanierId(Long panierId);
}