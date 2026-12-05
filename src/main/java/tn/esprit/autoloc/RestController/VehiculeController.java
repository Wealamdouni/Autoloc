
package tn.esprit.autoloc.RestController;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.CategorieVehicule;
import tn.esprit.autoloc.Entities.Vehicule;
import tn.esprit.autoloc.Service.IVehiculeService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/vehicules")
public class VehiculeController {

    private final IVehiculeService VehiculeService;

    @PostMapping("/addvehicule")
    public ResponseEntity<Vehicule> ajouterVehicule(@RequestBody Vehicule vehicule) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(VehiculeService.ajouterVehicule(vehicule));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vehicule> modifierVehicule(
            @PathVariable long id,
            @RequestBody Vehicule vehicule) {

        if (VehiculeService.recupererVehiculeByid(id) == null)
            return ResponseEntity.notFound().build();

        vehicule.setIdVehicule(id);

        return ResponseEntity.ok(VehiculeService.modifierVehicule(vehicule));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerVehicule(@PathVariable long id) {

        if (VehiculeService.recupererVehiculeByid(id) == null)
            return ResponseEntity.notFound().build();

        VehiculeService.supprimerVehicule(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<Vehicule>> recupererVehicules() {
        return ResponseEntity.ok(VehiculeService.recupererVehicules());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vehicule> recupererVehiculeById(@PathVariable long id) {

        Vehicule vehicule = VehiculeService.recupererVehiculeByid(id);

        return vehicule == null
                ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(vehicule);
    }

    // SCENARIO 2 : Affecter un véhicule à une agence
    @PutMapping("/affecterAgence/{idVehicule}/{idAgence}")
    public ResponseEntity<Vehicule> affecterVehicule(
            @PathVariable Long idVehicule,
            @PathVariable Long idAgence) {

        return ResponseEntity.ok(
                VehiculeService.affecterVehicule(idVehicule, idAgence));
    }

    // SCENARIO 3 : Affecter un équipement à un véhicule
    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public ResponseEntity<Vehicule> affecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        return ResponseEntity.ok(
                VehiculeService.affecterEquipement(idVehicule, idEquipement));
    }

    // SCENARIO 3 : Désaffecter un équipement d'un véhicule
    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public ResponseEntity<Vehicule> desaffecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        return ResponseEntity.ok(
                VehiculeService.desaffecterEquipement(idVehicule, idEquipement));
    }
    @GetMapping("/marque")
    public List<Vehicule> getByMarque(@RequestParam String marque) {
        return VehiculeService.getByMarque(marque);
    }

    @GetMapping("/categorie")
    public List<Vehicule> getByCategorie(@RequestParam CategorieVehicule categorie) {
        return VehiculeService.getByCategorie(categorie);
    }

    @GetMapping("/disponibles")
    public List<Vehicule> getDisponibles() {
        return VehiculeService.getDisponibles();
    }

    @GetMapping("/marque-contient")
    public List<Vehicule> getByMarqueContaining(@RequestParam String texte) {
        return VehiculeService.getByMarqueContaining(texte);
    }

    @GetMapping("/modele-commence")
    public List<Vehicule> getByModeleStartingWith(@RequestParam String debut) {
        return VehiculeService.getByModeleStartingWith(debut);
    }
    @GetMapping("/tarif-sup-100")
    public List<Vehicule> getTarifSup100() {
        return VehiculeService.getTarifSup100();
    }

    @GetMapping("/tarif-inf-50")
    public List<Vehicule> getTarifInf50() {
        return VehiculeService.getTarifInf50();
    }

    @GetMapping("/tarif-sup-egal-80")
    public List<Vehicule> getTarifSupEgal80() {
        return VehiculeService.getTarifSupEgal80();
    }
    @GetMapping("/marque-disponible")
    public List<Vehicule> getByMarqueDisponible(@RequestParam String marque) {
        return VehiculeService.getByMarqueDisponible(marque);
    }

    @GetMapping("/suv-ou-berline")
    public List<Vehicule> getSuvOuBerline() {
        return VehiculeService.getSuvOuBerline();
    }

    @GetMapping("/marque-tarif-inf-100")
    public List<Vehicule> getByMarqueTarifInf100(@RequestParam String marque) {
        return VehiculeService.getByMarqueTarifInf100(marque);
    }
    @GetMapping("/disponibles-tri-croissant")
    public List<Vehicule> getDisponiblesTriesCroissant() {
        return VehiculeService.getDisponiblesTriesCroissant();
    }

    @GetMapping("/tri-tarif-decroissant")
    public List<Vehicule> getTousTriesDecroissant() {
        return VehiculeService.getTousTriesDecroissant();
    }
}
