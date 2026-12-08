package reserva.dto.sala;

import reserva.domain.enums.StatusSala;

public record AtualizarDto(String nome, StatusSala status) {
}
