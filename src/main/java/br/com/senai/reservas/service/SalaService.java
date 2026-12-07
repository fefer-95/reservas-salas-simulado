// Pacote Java: deve corresponder à estrutura de diretórios. Se renomear, ajuste imports também.
package br.com.senai.reservas.service;

// Imports: trazem tipos e anotações usados nesta classe.
import br.com.senai.reservas.dto.SalaRequestDTO;
import br.com.senai.reservas.dto.SalaResponseDTO;
import br.com.senai.reservas.exception.RecursoNaoEncontradoException;
import br.com.senai.reservas.model.Sala;
import br.com.senai.reservas.repository.SalaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// Imports: trazem tipos e anotações usados nesta classe.
import java.util.List;

// Componente Spring que concentra regras de negócio.
@Service
// Regras e persistência de salas; converte entidades em DTOs.
public class SalaService {

    // Campo salaRepository: dependência injetada pelo construtor.
    private final SalaRepository salaRepository;

    // Construtor: inicializa o objeto ou recebe dependências do Spring.
    public SalaService(SalaRepository salaRepository) {
        // Atribui o valor recebido ao campo deste objeto.
        this.salaRepository = salaRepository;
    }

    // Executa operações em transação; readOnly indica consulta.
    @Transactional
    // Cria um recurso usando os dados validados e retorna sua representação.
    public SalaResponseDTO cadastrar(SalaRequestDTO request) {
        Sala sala = new Sala();
        // Define o campo a partir da entrada ou da regra de negócio.
        sala.setNome(request.getNome());
        // Define o campo a partir da entrada ou da regra de negócio.
        sala.setLocalizacao(request.getLocalizacao());
        // Define o campo a partir da entrada ou da regra de negócio.
        sala.setCapacidade(request.getCapacidade());
        // Se "ativa" não vier no JSON, assume ativa
        // Define o campo a partir da entrada ou da regra de negócio.
        sala.setAtiva(request.getAtiva() == null || request.getAtiva());
        // Persiste no banco e converte o resultado para o DTO.
        return SalaResponseDTO.de(salaRepository.save(sala));
    }

    // Executa operações em transação; readOnly indica consulta.
    @Transactional(readOnly = true)
    // Consulta todos ou aplica filtros fornecidos; retorna DTOs.
    public List<SalaResponseDTO> listar() {
        // Transforma cada entidade da lista em DTO de resposta.
        return salaRepository.findAll().stream().map(SalaResponseDTO::de).toList();
    }

    // Executa operações em transação; readOnly indica consulta.
    @Transactional(readOnly = true)
    // Consulta pelo ID da URL e devolve o DTO correspondente.
    public SalaResponseDTO buscarPorId(Long id) {
        return SalaResponseDTO.de(buscarEntidade(id));
    }

    // Usado também pelo ReservaService
    // Busca a entidade no banco; lança exceção 404 se ausente.
    public Sala buscarEntidade(Long id) {
        return salaRepository.findById(id)
                // Se o Optional estiver vazio, lança a exceção indicada.
                .orElseThrow(() -> new RecursoNaoEncontradoException("Sala não encontrada: " + id));
    }
}
