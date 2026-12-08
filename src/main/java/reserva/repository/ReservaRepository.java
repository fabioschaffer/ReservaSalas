package reserva.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import reserva.domain.entidades.Reserva;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {
}
