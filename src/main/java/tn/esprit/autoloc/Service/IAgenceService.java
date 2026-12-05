package tn.esprit.autoloc.Service;

import org.jspecify.annotations.Nullable;
import tn.esprit.autoloc.Entities.agence;
import tn.esprit.autoloc.Service.AgenceService;
import java.util.List;
import java.util.Set;

public interface IAgenceService {
    agence ajouterAgence(agence ag);
    void supprimerAgence(long idAgence);
    List<agence> recupererAgences();
    Set<agence> findAgences();
    agence recupererAgenceByid(long idAgence);

    @Nullable agence modifierAgence(agence agence);

    List<agence> getByVille(String ville);
    List<agence> getByNomEndingWith(String fin);
}