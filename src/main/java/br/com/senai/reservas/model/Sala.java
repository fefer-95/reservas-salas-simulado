// Pacote Java: deve corresponder à estrutura de diretórios. Se renomear, ajuste imports também.
package br.com.senai.reservas.model;

// Imports: trazem tipos e anotações usados nesta classe.
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// Marca a classe como entidade persistida pelo JPA.
@Entity
// Define o nome da tabela no PostgreSQL.
@Table(name = "salas")
// Entidade JPA da tabela salas. Adapte atributos e migration ao tema.
public class Sala {

    // Chave primária da entidade.
    @Id
    // O banco gera o identificador automaticamente.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Campo id: tipo Long; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private Long id;

    // Configura coluna, obrigatoriedade e/ou tamanho. Mantenha igual ao SQL.
    @Column(nullable = false, length = 120)
    // Campo nome: tipo String; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private String nome;

    // Configura coluna, obrigatoriedade e/ou tamanho. Mantenha igual ao SQL.
    @Column(nullable = false, length = 200)
    // Campo localizacao: tipo String; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private String localizacao;

    // Configura coluna, obrigatoriedade e/ou tamanho. Mantenha igual ao SQL.
    @Column(nullable = false)
    // Campo capacidade: tipo Integer; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private Integer capacidade;

    // Configura coluna, obrigatoriedade e/ou tamanho. Mantenha igual ao SQL.
    @Column(nullable = false)
    // Campo ativa: tipo boolean; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private boolean ativa;

    // Getter: devolve o valor do campo.
    public Long getId() { return id; }
    // Setter: atualiza o valor do campo.
    public void setId(Long id) { this.id = id; }

    // Getter: devolve o valor do campo.
    public String getNome() { return nome; }
    // Setter: atualiza o valor do campo.
    public void setNome(String nome) { this.nome = nome; }

    // Getter: devolve o valor do campo.
    public String getLocalizacao() { return localizacao; }
    // Setter: atualiza o valor do campo.
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }

    // Getter: devolve o valor do campo.
    public Integer getCapacidade() { return capacidade; }
    // Setter: atualiza o valor do campo.
    public void setCapacidade(Integer capacidade) { this.capacidade = capacidade; }

    // Getter: devolve o valor do campo.
    public boolean isAtiva() { return ativa; }
    // Setter: atualiza o valor do campo.
    public void setAtiva(boolean ativa) { this.ativa = ativa; }
}
