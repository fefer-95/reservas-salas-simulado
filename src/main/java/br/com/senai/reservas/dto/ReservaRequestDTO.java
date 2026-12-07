// Pacote Java: deve corresponder à estrutura de diretórios. Se renomear, ajuste imports também.
package br.com.senai.reservas.dto;

// Imports: trazem tipos e anotações usados nesta classe.
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

// Imports: trazem tipos e anotações usados nesta classe.
import java.time.LocalDateTime;

// DTO de entrada: define campos aceitos no JSON e validações.
public class ReservaRequestDTO {

    // Rejeita texto nulo, vazio ou só espaços.
    @NotBlank(message = "O nome do responsável é obrigatório")
    // Campo responsavel: tipo String; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private String responsavel;

    // Rejeita texto nulo, vazio ou só espaços.
    @NotBlank(message = "O e-mail do responsável é obrigatório")
    // Valida o formato do e-mail.
    @Email(message = "O e-mail do responsável é inválido")
    // Campo emailResponsavel: tipo String; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private String emailResponsavel;

    // Rejeita ausência ou valor nulo.
    @NotNull(message = "A quantidade de participantes é obrigatória")
    // Exige número maior que zero.
    @Positive(message = "A quantidade de participantes deve ser maior que zero")
    // Campo quantidadeParticipantes: tipo Integer; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private Integer quantidadeParticipantes;

    // Rejeita ausência ou valor nulo.
    @NotNull(message = "A data e hora de início são obrigatórias")
    // Campo dataHoraInicio: tipo LocalDateTime; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private LocalDateTime dataHoraInicio;

    // Rejeita ausência ou valor nulo.
    @NotNull(message = "A data e hora de término são obrigatórias")
    // Campo dataHoraFim: tipo LocalDateTime; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private LocalDateTime dataHoraFim;

    // Rejeita texto nulo, vazio ou só espaços.
    @NotBlank(message = "A finalidade é obrigatória")
    // Campo finalidade: tipo String; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private String finalidade;

    // Rejeita ausência ou valor nulo.
    @NotNull(message = "A sala é obrigatória")
    // Campo salaId: tipo Long; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private Long salaId;

    // Validação cruzada entre dois campos. Se algum for nulo, o @NotNull já reclama.
    // Não expõe este método como propriedade JSON.
    @JsonIgnore
    // Validação personalizada: o método precisa retornar true.
    @AssertTrue(message = "O início deve ser anterior ao término")
    // Compara início e fim; campos nulos são tratados por @NotNull.
    public boolean isPeriodoValido() {
        // Condição: executa o bloco somente se a expressão for verdadeira.
        if (dataHoraInicio == null || dataHoraFim == null) {
            return true;
        }
        return dataHoraInicio.isBefore(dataHoraFim);
    }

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
    public Long getSalaId() { return salaId; }
    // Setter: atualiza o valor do campo.
    public void setSalaId(Long salaId) { this.salaId = salaId; }
}
