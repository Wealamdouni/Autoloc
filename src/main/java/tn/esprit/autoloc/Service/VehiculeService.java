
package tn.esprit.autoloc.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Entities.Vehicule;
import tn.esprit.autoloc.Entities.agence;
import tn.esprit.autoloc.Repositories.vehiculeRepository;
import tn.esprit.autoloc.Repositories.agenceRepository;
import tn.esprit.autoloc.Repositories.equipementRepository;
import tn.esprit.autoloc.Entities.equipement;
import tn.esprit.autoloc.Entities.CategorieVehicule;
import tn.esprit.autoloc.Entities.StatueVehicule;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class VehiculeService implements IVehiculeService {

    private final vehiculeRepository vehiculeRepo;
    private final agenceRepository agenceRepo;
    private final equipementRepository equipementRepo;

    @Override
    public Vehicule ajouterVehicule(Vehicule ve) {
        return vehiculeRepo.save(ve);
    }

    @Override
    public void supprimerVehicule(long idVehicule) {
        vehiculeRepo.deleteById(idVehicule);
    }

    @Override
    public List<Vehicule> recupererVehicules() {
        return vehiculeRepo.findAll();
    }

    @Override
    public Set<Vehicule> findVehicules() {
        return new HashSet<>(vehiculeRepo.findAll());
    }

    @Override
    public Vehicule recupererVehiculeByid(long idVehicule) {
        return vehiculeRepo.findById(idVehicule).orElse(null);
    }

    @Override
    public Vehicule modifierVehicule(Vehicule vehicule) {
        return null;
    }

    // SCENARIO 2 : AFFECTER UN VEHICULE A UNE AGENCE
    @Override
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {

        Vehicule vehicule = vehiculeRepo.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Vehicule introuvable"));

        agence agence = agenceRepo.findById(idAgence)
                .orElseThrow(() -> new RuntimeException("Agence introuvable"));

        vehicule.setAgence(agence);

        return vehiculeRepo.save(vehicule);
    }

    // SCENARIO 3 : AFFECTER UN EQUIPEMENT A UN VEHICULE

    @Override
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {

        Vehicule vehicule = vehiculeRepo.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Vehicule introuvable"));

        equipement equipement = equipementRepo.findById(idEquipement)
                .orElseThrow(() -> new RuntimeException("Equipement introuvable"));

        vehicule.getEquipments().add(equipement);

        return vehiculeRepo.save(vehicule);
    }

    @Override
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {

        Vehicule vehicule = vehiculeRepo.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Vehicule introuvable"));

        equipement equipement = equipementRepo.findById(idEquipement)
                .orElseThrow(() -> new RuntimeException("Equipement introuvable"));

        vehicule.getEquipments().remove(equipement);

        return vehiculeRepo.save(vehicule);
    }

    @Override
    public List<Vehicule> getByMarque(String marque) {
        return vehiculeRepo.findByMarque(marque);
    }

    @Override
    public List<Vehicule> getByCategorie(CategorieVehicule categorie) {
        return vehiculeRepo.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> getDisponibles() {
        return vehiculeRepo.findByStatut(StatueVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> getByMarqueContaining(String texte) {
        return vehiculeRepo.findByMarqueContaining(texte);
    }

    @Override
    public List<Vehicule> getByModeleStartingWith(String debut) {
        return vehiculeRepo.findByModeleStartingWith(debut);
    }

    @Override
    public List<Vehicule> getTarifSup100() {
        return vehiculeRepo.findByTarifJournalierGreaterThan(new BigDecimal("100"));
    }

    @Override
    public List<Vehicule> getTarifInf50() {
        return vehiculeRepo.findByTarifJournalierLessThan(new BigDecimal("50"));
    }

    @Override
    public List<Vehicule> getTarifSupEgal80() {
        return vehiculeRepo.findByTarifJournalierGreaterThanEqual(new BigDecimal("80"));
    }

    @Override
    public List<Vehicule> getByMarqueDisponible(String marque) {
        return vehiculeRepo.findByMarqueAndStatut(marque, StatueVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> getSuvOuBerline() {
        return vehiculeRepo.findByCategorieOrCategorie(CategorieVehicule.SUV, CategorieVehicule.BERLINE);
    }

    @Override
    public List<Vehicule> getByMarqueTarifInf100(String marque) {
        return vehiculeRepo.findByMarqueAndTarifJournalierLessThan(marque, new BigDecimal("100"));
    }
    @Override
    public List<Vehicule> getDisponiblesTriesCroissant() {
        return vehiculeRepo.findByStatutOrderByTarifJournalierAsc(StatueVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> getTousTriesDecroissant() {
        return vehiculeRepo.findAllByOrderByTarifJournalierDesc();
    }


}
