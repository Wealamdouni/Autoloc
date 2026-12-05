package tn.esprit.autoloc.Repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.Entities.agence;
import tn.esprit.autoloc.Service.AgenceService;

import java.util.List;

@Repository
public interface agenceRepository extends JpaRepository<agence,Long> {
    List<agence> findByVille(String ville);
    List<agence> findByNomEndingWith(String fin);          // scénario 7               // scénario 4

}
