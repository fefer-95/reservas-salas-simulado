// Pacote Java: deve corresponder à estrutura de diretórios. Se renomear, ajuste imports também.
package br.com.senai.reservas.model;

// Imports: trazem tipos e anotações usados nesta classe.
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

// Imports: trazem tipos e anotações usados nesta classe.
import java.time.LocalDateTime;

// Marca a classe como entidade persistida pelo JPA.
@Entity
// Define o nome da tabela no PostgreSQL.
@Table(name = "reservas")
// Entidade dependente: contém a chave estrangeira para Sala.
public class Reserva {

    // Chave primária da entidade.
    @Id
    // O banco gera o identificador automaticamente.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Campo id: tipo Long; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private Long id;

    // Configura coluna, obrigatoriedade e/ou tamanho. Mantenha igual ao SQL.
    @Column(nullable = false, length = 150)
    // Campo responsavel: tipo String; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private String responsavel;

    // Configura coluna, obrigatoriedade e/ou tamanho. Mantenha igual ao SQL.
    @Column(name = "email_responsavel", nullable = false, length = 150)
    // Campo emailResponsavel: tipo String; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private String emailResponsavel;

    // Configura coluna, obrigatoriedade e/ou tamanho. Mantenha igual ao SQL.
    @Column(name = "quantidade_participantes", nullable = false)
    // Campo quantidadeParticipantes: tipo Integer; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private Integer quantidadeParticipantes;

    // Configura coluna, obrigatoriedade e/ou tamanho. Mantenha igual ao SQL.
    @Column(name = "data_hora_inicio", nullable = false)
    // Campo dataHoraInicio: tipo LocalDateTime; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private LocalDateTime dataHoraInicio;

    // Configura coluna, obrigatoriedade e/ou tamanho. Mantenha igual ao SQL.
    @Column(name = "data_hora_fim", nullable = false)
    // Campo dataHoraFim: tipo LocalDateTime; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private LocalDateTime dataHoraFim;

    // Configura coluna, obrigatoriedade e/ou tamanho. Mantenha igual ao SQL.
    @Column(nullable = false)
    // Campo finalidade: tipo String; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private String finalidade;

    // STRING grava o nome ("AGENDADA"); ORDINAL quebraria se a ordem do enum mudasse
    // Persiste o texto do enum, não sua posição numérica.
    @Enumerated(EnumType.STRING)
    // Configura coluna, obrigatoriedade e/ou tamanho. Mantenha igual ao SQL.
    @Column(nullable = false, length = 20)
    // Campo status: tipo StatusReserva; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private StatusReserva status;

    // Muitas reservas -> uma sala. O lado "dono" da relação (com a FK) é a reserva.
    // Muitas entidades deste tipo podem apontar para uma entidade pai; LAZY carrega sob demanda.
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    // Nome da coluna de chave estrangeira, igual ao SQL.
    @JoinColumn(name = "sala_id", nullable = false)
    // Campo sala: tipo Sala; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private Sala sala;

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
    public Sala getSala() { return sala; }
    // Setter: atualiza o valor do campo.
    public void setSala(Sala sala) { this.sala = sala; }
}
