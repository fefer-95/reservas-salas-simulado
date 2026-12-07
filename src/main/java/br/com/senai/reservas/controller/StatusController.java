// Pacote Java: deve corresponder à estrutura de diretórios. Se renomear, ajuste imports também.
package br.com.senai.reservas.controller;

// Imports: trazem tipos e anotações usados nesta classe.
import br.com.senai.reservas.dto.StatusResponseDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// Converte retorno dos métodos em JSON automaticamente.
@RestController
// Endpoint público para verificar se a API está online.
public class StatusController {

    // GET: consulta recursos; normalmente retorna 200.
    @GetMapping("/status")
    // Confirma que o servidor está respondendo.
    public StatusResponseDTO status() {
        return new StatusResponseDTO("online");
    }
}
