// Pacote Java: deve corresponder à estrutura de diretórios. Se renomear, ajuste imports também.
package br.com.senai.reservas.dto;

// Imports: trazem tipos e anotações usados nesta classe.
import br.com.senai.reservas.model.Reserva;
import br.com.senai.reservas.model.StatusReserva;

// Imports: trazem tipos e anotações usados nesta classe.
import java.time.LocalDateTime;

// DTO de saída: define exatamente os campos retornados em JSON.
public class ReservaResponseDTO {

    // Campo id: tipo Long; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private Long id;
    // Campo responsavel: tipo String; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private String responsavel;
    // Campo emailResponsavel: tipo String; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private String emailResponsavel;
    // Campo quantidadeParticipantes: tipo Integer; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private Integer quantidadeParticipantes;
    // Campo dataHoraInicio: tipo LocalDateTime; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private LocalDateTime dataHoraInicio;
    // Campo dataHoraFim: tipo LocalDateTime; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private LocalDateTime dataHoraFim;
    // Campo finalidade: tipo String; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private String finalidade;
    // Campo status: tipo StatusReserva; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private StatusReserva status;
    // Campo sala: tipo SalaResumoResponseDTO; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private SalaResumoResponseDTO sala;

    // Fábrica estática: converte a entidade em DTO de resposta (ou cria o erro).
    public static ReservaResponseDTO de(Reserva reserva) {
        ReservaResponseDTO response = new ReservaResponseDTO();
        // Define o campo a partir da entrada ou da regra de negócio.
        response.setId(reserva.getId());
        // Define o campo a partir da entrada ou da regra de negócio.
        response.setResponsavel(reserva.getResponsavel());
        // Define o campo a partir da entrada ou da regra de negócio.
        response.setEmailResponsavel(reserva.getEmailResponsavel());
        // Define o campo a partir da entrada ou da regra de negócio.
        response.setQuantidadeParticipantes(reserva.getQuantidadeParticipantes());
        // Define o campo a partir da entrada ou da regra de negócio.
        response.setDataHoraInicio(reserva.getDataHoraInicio());
        // Define o campo a partir da entrada ou da regra de negócio.
        response.setDataHoraFim(reserva.getDataHoraFim());
        // Define o campo a partir da entrada ou da regra de negócio.
        response.setFinalidade(reserva.getFinalidade());
        // Define o campo a partir da entrada ou da regra de negócio.
        response.setStatus(reserva.getStatus());
        // Define o campo a partir da entrada ou da regra de negócio.
        response.setSala(SalaResumoResponseDTO.de(reserva.getSala()));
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
    public String getEmailResponsavel() { return emailResponsavel; }
    // Setter: atualiza o valor do campo.
    public void setEmailResponsavel(String emailResponsavel) { this.emailResponsavel = emailResponsavel; }

    // Getter: devolve o valor do campo.
    public Integer getQuantidadeParticipantes() { return quantidadeParticipantes; }
    // Setter: atualiza o valor do campo.
    public void setQuantidadeParticipantes(Integer quantidadeParticipantes) { this.quantidadeParticipantes = quantidadeParticipantes; }

    // Getter: devolve o valor do campo.
    public LocalDateTime getDataHoraInicio() { return dataHoraInicio; }
    // Setter: atualiza o valor do campo.
    public void setDataHoraInicio(LocalDateTime dataHoraInicio) { this.dataHoraInicio = dataHoraInicio; }

    // Getter: devolve o valor do campo.
    public LocalDateTime getDataHoraFim() { return dataHoraFim; }
    // Setter: atualiza o valor do campo.
    public void setDataHoraFim(LocalDateTime dataHoraFim) { this.dataHoraFim = dataHoraFim; }

    // Getter: devolve o valor do campo.
    public String getFinalidade() { return finalidade; }
    // Setter: atualiza o valor do campo.
    public void setFinalidade(String finalidade) { this.finalidade = finalidade; }

    // Getter: devolve o valor do campo.
    public StatusReserva getStatus() { return status; }
    // Setter: atualiza o valor do campo.
    public void setStatus(StatusReserva status) { this.status = status; }

    // Getter: devolve o valor do campo.
    public SalaResumoResponseDTO getSala() { return sala; }
    // Setter: atualiza o valor do campo.
    public void setSala(SalaResumoResponseDTO sala) { this.sala = sala; }
}
