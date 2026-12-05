package tn.esprit.autoloc.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.Entities.reservation;

import java.time.LocalDate;
import java.util.List;


@Repository
public interface reservationRepository extends JpaRepository <reservation, Long> {
    List<reservation> findByClient_IdClient(Long idClient);
    List<reservation> findByDateDebutAfter(LocalDate date);   // scénario 14
    List<reservation> findByDateFinBefore(LocalDate date);    // scénario 15

}
