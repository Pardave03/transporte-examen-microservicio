package com.transporte.reserva.repository;

import com.transporte.reserva.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, String> {
    List<Reserva> findByCodCli(String codCli);
    List<Reserva> findByFechaReser(LocalDate fechaReser);
    List<Reserva> findByIdProg(Integer idProg);
    List<Reserva> findByCodDest(String codDest);
}
