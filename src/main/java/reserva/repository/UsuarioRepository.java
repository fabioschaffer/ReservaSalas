package reserva.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import reserva.domain.entidades.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
