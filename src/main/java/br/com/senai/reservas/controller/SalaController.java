// Pacote Java: deve corresponder à estrutura de diretórios. Se renomear, ajuste imports também.
package br.com.senai.reservas.controller;

// Imports: trazem tipos e anotações usados nesta classe.
import br.com.senai.reservas.dto.SalaRequestDTO;
import br.com.senai.reservas.dto.SalaResponseDTO;
import br.com.senai.reservas.service.SalaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Imports: trazem tipos e anotações usados nesta classe.
import java.net.URI;
import java.util.List;

// Converte retorno dos métodos em JSON automaticamente.
@RestController
// Prefixo comum das rotas desta classe; altere conforme o enunciado.
@RequestMapping("/salas")
// Recebe HTTP para salas; delega ao service, não acessa o banco diretamente.
public class SalaController {

    // Campo salaService: dependência injetada pelo construtor.
    private final SalaService salaService;

    // Construtor: inicializa o objeto ou recebe dependências do Spring.
    public SalaController(SalaService salaService) {
        // Atribui o valor recebido ao campo deste objeto.
        this.salaService = salaService;
    }

    // POST: cadastra novo recurso; normalmente retorna 201.
    @PostMapping
    // Cria um recurso usando os dados validados e retorna sua representação.
    public ResponseEntity<SalaResponseDTO> cadastrar(@RequestBody @Valid SalaRequestDTO request) {
        SalaResponseDTO criada = salaService.cadastrar(request);
        return ResponseEntity.created(URI.create("/salas/" + criada.getId())).body(criada);   // 201 + Location
    }

    // GET: consulta recursos; normalmente retorna 200.
    @GetMapping
    // Consulta todos ou aplica filtros fornecidos; retorna DTOs.
    public List<SalaResponseDTO> listar() {
        return salaService.listar();                                                       // 200, [] se vazio
    }

    // GET: consulta recursos; normalmente retorna 200.
    @GetMapping("/{id}")
    // Consulta pelo ID da URL e devolve o DTO correspondente.
    public SalaResponseDTO buscarPorId(@PathVariable Long id) {
        return salaService.buscarPorId(id);                                                // 200 ou 404
    }
}
