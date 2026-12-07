// Pacote Java: deve corresponder à estrutura de diretórios. Se renomear, ajuste imports também.
package br.com.senai.reservas.controller;

// Imports: trazem tipos e anotações usados nesta classe.
import br.com.senai.reservas.dto.CancelamentoResponseDTO;
import br.com.senai.reservas.dto.ReservaRequestDTO;
import br.com.senai.reservas.dto.ReservaResponseDTO;
import br.com.senai.reservas.model.StatusReserva;
import br.com.senai.reservas.service.ReservaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// Imports: trazem tipos e anotações usados nesta classe.
import java.net.URI;
import java.util.List;

// Converte retorno dos métodos em JSON automaticamente.
@RestController
// Prefixo comum das rotas desta classe; altere conforme o enunciado.
@RequestMapping("/reservas")
// Expõe operações de reserva e filtros conforme o contrato HTTP.
public class ReservaController {

    // Campo reservaService: dependência injetada pelo construtor.
    private final ReservaService reservaService;

    // Construtor: inicializa o objeto ou recebe dependências do Spring.
    public ReservaController(ReservaService reservaService) {
        // Atribui o valor recebido ao campo deste objeto.
        this.reservaService = reservaService;
    }

    // POST: cadastra novo recurso; normalmente retorna 201.
    @PostMapping
    // Cria um recurso usando os dados validados e retorna sua representação.
    public ResponseEntity<ReservaResponseDTO> cadastrar(@RequestBody @Valid ReservaRequestDTO request) {
        ReservaResponseDTO criada = reservaService.cadastrar(request);
        return ResponseEntity.created(URI.create("/reservas/" + criada.getId())).body(criada);   // 201
    }

    // GET: consulta recursos; normalmente retorna 200.
    @GetMapping
    // Consulta todos ou aplica filtros fornecidos; retorna DTOs.
    public List<ReservaResponseDTO> listar(@RequestParam(required = false) Long salaId,
                                           @RequestParam(required = false) StatusReserva status) {
        return reservaService.listar(salaId, status);
    }

    // GET: consulta recursos; normalmente retorna 200.
    @GetMapping("/{id}")
    // Consulta pelo ID da URL e devolve o DTO correspondente.
    public ReservaResponseDTO buscarPorId(@PathVariable Long id) {
        return reservaService.buscarPorId(id);
    }

    // PUT: atualiza os dados do recurso identificado na URL.
    @PutMapping("/{id}")
    // Busca o recurso existente, valida os novos dados e salva mantendo o ID.
    public ReservaResponseDTO atualizar(@PathVariable Long id, @RequestBody @Valid ReservaRequestDTO request) {
        return reservaService.atualizar(id, request);
    }

    // Cancelar altera parcialmente um recurso existente (só o status) -> PATCH.
    // Não é DELETE: a reserva continua existindo, com status CANCELADA.
    // PATCH: altera parte do recurso, aqui apenas o status.
    @PatchMapping("/{id}/cancelamento")
    // Muda o status sem apagar o registro.
    public CancelamentoResponseDTO cancelar(@PathVariable Long id) {
        return reservaService.cancelar(id);
    }
}
