package reserva.service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reserva.domain.entidades.Sala;
import reserva.dto.sala.AtualizarDto;
import reserva.dto.sala.BuscarPorIdDto;
import reserva.dto.sala.CriarDto;
import reserva.dto.sala.ListarDto;
import reserva.repository.SalaRepository;

import java.util.List;

@Service
public class SalaService {

    private final SalaRepository salaRepository;

    public SalaService(SalaRepository salaRepository) {
        this.salaRepository = salaRepository;
    }

    @Transactional
    public Sala criar(CriarDto dto) {
        Sala novaSala = new Sala(dto.nome());
        return salaRepository.save(novaSala);
    }

    public List<ListarDto> listarTodas() {
        return salaRepository.findAll().stream()
                .map(sala -> new ListarDto(sala.getId(), sala.getNome()))
                .toList();
    }

    public BuscarPorIdDto buscarPorId(Long id) {
        Sala sala = buscarSalaPorId(id);
        return new BuscarPorIdDto(sala.getId(), sala.getNome());
    }

    @Transactional
    public Sala atualizar(Long id, AtualizarDto dto) {
        Sala salaExistente = buscarSalaPorId(id);
        salaExistente.setNome(dto.nome());
        salaExistente.setStatus(dto.status());
        return salaRepository.save(salaExistente);
    }

    @Transactional
    public void excluir(Long id) {
        Sala sala = buscarSalaPorId(id);
        salaRepository.delete(sala);
    }

    private Sala buscarSalaPorId(Long id) {
        return salaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Sala nao encontrada com id: " + id));
    }
}
