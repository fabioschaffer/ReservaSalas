package reserva.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import reserva.domain.entidades.Sala;

public interface SalaRepository extends JpaRepository<Sala, Long> {
}
