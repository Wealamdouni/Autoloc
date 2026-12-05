package tn.esprit.autoloc.Service;

import org.jspecify.annotations.Nullable;
import tn.esprit.autoloc.Entities.CategorieVehicule;
import tn.esprit.autoloc.Entities.Vehicule;
import java.util.List;
import java.util.Set;

public interface IVehiculeService {
    Vehicule ajouterVehicule(Vehicule ve);
    void supprimerVehicule(long idVehicule);
    List<Vehicule> recupererVehicules();
    Set<Vehicule> findVehicules();
    Vehicule recupererVehiculeByid(long idVehicule);

    @Nullable Vehicule modifierVehicule(Vehicule vehicule);

    Vehicule affecterVehicule(Long idVehicule, Long idAgence);

    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);

    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
    List<Vehicule> getByMarque(String marque);
    List<Vehicule> getByCategorie(CategorieVehicule categorie);
    List<Vehicule> getDisponibles();
    List<Vehicule> getByMarqueContaining(String texte);
    List<Vehicule> getByModeleStartingWith(String debut);
    List<Vehicule> getTarifSup100();
    List<Vehicule> getTarifInf50();
    List<Vehicule> getTarifSupEgal80();
    List<Vehicule> getByMarqueDisponible(String marque);
    List<Vehicule> getSuvOuBerline();
    List<Vehicule> getByMarqueTarifInf100(String marque);
    List<Vehicule> getDisponiblesTriesCroissant();
    List<Vehicule> getTousTriesDecroissant();


}