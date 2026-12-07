// Pacote Java: deve corresponder à estrutura de diretórios. Se renomear, ajuste imports também.
package br.com.senai.reservas.service;

// Imports: trazem tipos e anotações usados nesta classe.
import br.com.senai.reservas.dto.CancelamentoResponseDTO;
import br.com.senai.reservas.dto.ReservaRequestDTO;
import br.com.senai.reservas.dto.ReservaResponseDTO;
import br.com.senai.reservas.exception.ConflitoException;
import br.com.senai.reservas.exception.RecursoNaoEncontradoException;
import br.com.senai.reservas.exception.RegraNegocioException;
import br.com.senai.reservas.model.Reserva;
import br.com.senai.reservas.model.Sala;
import br.com.senai.reservas.model.StatusReserva;
import br.com.senai.reservas.repository.ReservaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// Imports: trazem tipos e anotações usados nesta classe.
import java.util.List;

// Componente Spring que concentra regras de negócio.
@Service
// Regras de negócio, consultas, alterações e conversão em DTOs.
public class ReservaService {

    // Campo reservaRepository: dependência injetada pelo construtor.
    private final ReservaRepository reservaRepository;
    // Campo salaService: dependência injetada pelo construtor.
    private final SalaService salaService;

    // Construtor: inicializa o objeto ou recebe dependências do Spring.
    public ReservaService(ReservaRepository reservaRepository, SalaService salaService) {
        // Atribui o valor recebido ao campo deste objeto.
        this.reservaRepository = reservaRepository;
        // Atribui o valor recebido ao campo deste objeto.
        this.salaService = salaService;
    }

    // Executa operações em transação; readOnly indica consulta.
    @Transactional
    // Cria um recurso usando os dados validados e retorna sua representação.
    public ReservaResponseDTO cadastrar(ReservaRequestDTO request) {
        Sala sala = salaService.buscarEntidade(request.getSalaId());           // 404 se não existir
        validarRegras(request, sala, null, true);

        Reserva reserva = new Reserva();
        preencher(reserva, request, sala);
        // Define o campo a partir da entrada ou da regra de negócio.
        reserva.setStatus(StatusReserva.AGENDADA);                          // o cliente nunca define o status
        // Persiste no banco e converte o resultado para o DTO.
        return ReservaResponseDTO.de(reservaRepository.save(reserva));
    }

    // Executa operações em transação; readOnly indica consulta.
    @Transactional(readOnly = true)
    // Consulta todos ou aplica filtros fornecidos; retorna DTOs.
    public List<ReservaResponseDTO> listar(Long salaId, StatusReserva status) {
        List<Reserva> reservas;
        // Condição: executa o bloco somente se a expressão for verdadeira.
        if (salaId != null && status != null) {
            reservas = reservaRepository.findBySalaIdAndStatus(salaId, status);
        // Condição: executa o bloco somente se a expressão for verdadeira.
        } else if (salaId != null) {
            reservas = reservaRepository.findBySalaId(salaId);
        // Condição: executa o bloco somente se a expressão for verdadeira.
        } else if (status != null) {
            reservas = reservaRepository.findByStatus(status);
        } else {
            reservas = reservaRepository.findAll();
        }
        // Transforma cada entidade da lista em DTO de resposta.
        return reservas.stream().map(ReservaResponseDTO::de).toList();
    }

    // Executa operações em transação; readOnly indica consulta.
    @Transactional(readOnly = true)
    // Consulta pelo ID da URL e devolve o DTO correspondente.
    public ReservaResponseDTO buscarPorId(Long id) {
        return ReservaResponseDTO.de(buscarEntidade(id));
    }

    // Executa operações em transação; readOnly indica consulta.
    @Transactional
    // Busca o recurso existente, valida os novos dados e salva mantendo o ID.
    public ReservaResponseDTO atualizar(Long id, ReservaRequestDTO request) {
        Reserva reserva = buscarEntidade(id);                               // 404 se a reserva não existir
        Sala sala = salaService.buscarEntidade(request.getSalaId());           // 404 se a sala não existir

        // Reserva cancelada/concluída não ocupa a sala, então não faz sentido checar conflito para ela
        boolean verificarConflito = reserva.getStatus() == StatusReserva.AGENDADA;
        validarRegras(request, sala, id, verificarConflito);

        preencher(reserva, request, sala);                                  // id e status são preservados
        // Persiste no banco e converte o resultado para o DTO.
        return ReservaResponseDTO.de(reservaRepository.save(reserva));
    }

    // Executa operações em transação; readOnly indica consulta.
    @Transactional
    // Muda o status sem apagar o registro.
    public CancelamentoResponseDTO cancelar(Long id) {
        Reserva reserva = buscarEntidade(id);

        // Condição: executa o bloco somente se a expressão for verdadeira.
        if (reserva.getStatus() == StatusReserva.CANCELADA) {
            // Interrompe a operação; o tratamento global define o HTTP correspondente.
            throw new ConflitoException("A reserva já está cancelada");
        }
        // Condição: executa o bloco somente se a expressão for verdadeira.
        if (reserva.getStatus() == StatusReserva.CONCLUIDA) {
            // Interrompe a operação; o tratamento global define o HTTP correspondente.
            throw new ConflitoException("Uma reserva concluída não pode ser cancelada");
        }

        // Define o campo a partir da entrada ou da regra de negócio.
        reserva.setStatus(StatusReserva.CANCELADA);
        // Persiste no banco e converte o resultado para o DTO.
        return CancelamentoResponseDTO.de(reservaRepository.save(reserva));
    }

    // ------------------------------------------------------------------

    // Busca a entidade no banco; lança exceção 404 se ausente.
    private Reserva buscarEntidade(Long id) {
        return reservaRepository.findById(id)
                // Se o Optional estiver vazio, lança a exceção indicada.
                .orElseThrow(() -> new RecursoNaoEncontradoException("Reserva não encontrada: " + id));
    }

    /**
     * @param reservaIdAtual id da reserva sendo atualizada (null no cadastro)
     */
    // Concentra regras do enunciado; adapte os if e as mensagens ao novo tema.
    private void validarRegras(ReservaRequestDTO request, Sala sala, Long reservaIdAtual, boolean verificarConflito) {
        // Condição: executa o bloco somente se a expressão for verdadeira.
        if (!sala.isAtiva()) {
            // Interrompe a operação; o tratamento global define o HTTP correspondente.
            throw new RegraNegocioException("A sala está inativa para novas reservas");
        }
        // Condição: executa o bloco somente se a expressão for verdadeira.
        if (request.getQuantidadeParticipantes() > sala.getCapacidade()) {
            // Interrompe a operação; o tratamento global define o HTTP correspondente.
            throw new RegraNegocioException("A quantidade de participantes (" + request.getQuantidadeParticipantes()
                    + ") ultrapassa a capacidade da sala (" + sala.getCapacidade() + ")");
        }
        // Condição: executa o bloco somente se a expressão for verdadeira.
        if (!request.getDataHoraInicio().isBefore(request.getDataHoraFim())) {
            // Interrompe a operação; o tratamento global define o HTTP correspondente.
            throw new RegraNegocioException("O início deve ser anterior ao término");
        }
        // Condição: executa o bloco somente se a expressão for verdadeira.
        if (verificarConflito && existeConflito(request, sala, reservaIdAtual)) {
            // Interrompe a operação; o tratamento global define o HTTP correspondente.
            throw new ConflitoException("Já existe uma reserva agendada para esta sala neste horário");
        }
    }

    // Verifica se existe registro impeditivo; diferencia cadastro e atualização.
    private boolean existeConflito(ReservaRequestDTO request, Sala sala, Long reservaIdAtual) {
        // Só reservas AGENDADAS bloqueiam o horário: canceladas e concluídas são ignoradas
        // Condição: executa o bloco somente se a expressão for verdadeira.
        if (reservaIdAtual == null) {
            return reservaRepository.existeConflito(
                    sala.getId(), StatusReserva.AGENDADA,
                    request.getDataHoraInicio(), request.getDataHoraFim());
        }
        return reservaRepository.existeConflitoExceto(
                sala.getId(), reservaIdAtual, StatusReserva.AGENDADA,
                request.getDataHoraInicio(), request.getDataHoraFim());
    }

    // Copia os campos do DTO para a entidade; atualize se mudar os atributos.
    private void preencher(Reserva reserva, ReservaRequestDTO request, Sala sala) {
        // Define o campo a partir da entrada ou da regra de negócio.
        reserva.setResponsavel(request.getResponsavel());
        // Define o campo a partir da entrada ou da regra de negócio.
        reserva.setEmailResponsavel(request.getEmailResponsavel());
        // Define o campo a partir da entrada ou da regra de negócio.
        reserva.setQuantidadeParticipantes(request.getQuantidadeParticipantes());
        // Define o campo a partir da entrada ou da regra de negócio.
        reserva.setDataHoraInicio(request.getDataHoraInicio());
        // Define o campo a partir da entrada ou da regra de negócio.
        reserva.setDataHoraFim(request.getDataHoraFim());
        // Define o campo a partir da entrada ou da regra de negócio.
        reserva.setFinalidade(request.getFinalidade());
        // Define o campo a partir da entrada ou da regra de negócio.
        reserva.setSala(sala);
    }
}
