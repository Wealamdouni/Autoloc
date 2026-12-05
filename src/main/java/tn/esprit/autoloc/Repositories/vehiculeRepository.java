package tn.esprit.autoloc.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.Entities.CategorieVehicule;
import tn.esprit.autoloc.Entities.StatueVehicule;
import tn.esprit.autoloc.Entities.Vehicule;

import java.math.BigDecimal;
import java.util.List;


@Repository
public interface vehiculeRepository  extends JpaRepository <Vehicule, Long> {
    List<Vehicule> findByMarque(String marque);
    List<Vehicule> findByCategorie(CategorieVehicule categorie);
    List<Vehicule> findByStatut(StatueVehicule statut);
    List<Vehicule> findByMarqueContaining(String texte);   // scénario 5
    List<Vehicule> findByModeleStartingWith(String debut); // scénario 6// scénario 3
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);       // scénario 8
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);          // scénario 9
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);  // scénario 10
    List<Vehicule> findByMarqueAndStatut(String marque, StatueVehicule statut);                       // 11
    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule c1, CategorieVehicule c2);            // 12
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);           // 13
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatueVehicule statut);  // 17
    List<Vehicule> findAllByOrderByTarifJournalierDesc();                         // 18

}
