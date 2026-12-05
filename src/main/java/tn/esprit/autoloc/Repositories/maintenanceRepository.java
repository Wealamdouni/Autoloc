package tn.esprit.autoloc.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.Entities.maintenance;

import java.time.LocalDate;
import java.util.List;


@Repository
public interface maintenanceRepository extends JpaRepository <maintenance, Long> {
    List<maintenance> findByDateFinBetween(LocalDate debut, LocalDate fin);  // scénario 16
}
