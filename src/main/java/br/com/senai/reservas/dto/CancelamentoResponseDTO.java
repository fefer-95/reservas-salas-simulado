// Pacote Java: deve corresponder à estrutura de diretórios. Se renomear, ajuste imports também.
package br.com.senai.reservas.dto;

// Imports: trazem tipos e anotações usados nesta classe.
import br.com.senai.reservas.model.Reserva;
import br.com.senai.reservas.model.StatusReserva;

// DTO de saída: define exatamente os campos retornados em JSON.
public class CancelamentoResponseDTO {

    // Campo id: tipo Long; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private Long id;
    // Campo responsavel: tipo String; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private String responsavel;
    // Campo status: tipo StatusReserva; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private StatusReserva status;

    // Fábrica estática: converte a entidade em DTO de resposta (ou cria o erro).
    public static CancelamentoResponseDTO de(Reserva reserva) {
        CancelamentoResponseDTO response = new CancelamentoResponseDTO();
        // Define o campo a partir da entrada ou da regra de negócio.
        response.setId(reserva.getId());
        // Define o campo a partir da entrada ou da regra de negócio.
        response.setResponsavel(reserva.getResponsavel());
        // Define o campo a partir da entrada ou da regra de negócio.
        response.setStatus(reserva.getStatus());
        return response;
    }

    // Getter: devolve o valor do campo.
    public Long getId() { return id; }
    // Setter: atualiza o valor do campo.
    public void setId(Long id) { this.id = id; }

    // Getter: devolve o valor do campo.
    public String getResponsavel() { return responsavel; }
    // Setter: atualiza o valor do campo.
    public void setResponsavel(String responsavel) { this.responsavel = responsavel; }

    // Getter: devolve o valor do campo.
    public StatusReserva getStatus() { return status; }
    // Setter: atualiza o valor do campo.
    public void setStatus(StatusReserva status) { this.status = status; }
}
