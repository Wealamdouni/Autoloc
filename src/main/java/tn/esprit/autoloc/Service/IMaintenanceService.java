package tn.esprit.autoloc.Service;

import org.jspecify.annotations.Nullable;
import tn.esprit.autoloc.Entities.maintenance;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public interface IMaintenanceService {
    maintenance ajouterMaintenance(maintenance mt);
    void supprimerMaintenance(long idMaintenance);
    List<maintenance> recupererMaintenances();
    Set<maintenance> findMaintenances();
    maintenance recupererMaintenanceByid(long idMaintenance);

    @Nullable maintenance modifierMaintenance(maintenance maintenance);
    List<maintenance> getFinEntre(LocalDate debut, LocalDate fin);
}