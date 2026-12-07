// Pacote Java: deve corresponder à estrutura de diretórios. Se renomear, ajuste imports também.
package br.com.senai.reservas.dto;

// Imports: trazem tipos e anotações usados nesta classe.
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

// DTO de entrada: define campos aceitos no JSON e validações.
public class SalaRequestDTO {

    // Rejeita texto nulo, vazio ou só espaços.
    @NotBlank(message = "O nome da sala é obrigatório")
    // Campo nome: tipo String; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private String nome;

    // Rejeita texto nulo, vazio ou só espaços.
    @NotBlank(message = "A localização da sala é obrigatória")
    // Campo localizacao: tipo String; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private String localizacao;

    // Rejeita ausência ou valor nulo.
    @NotNull(message = "A capacidade é obrigatória")
    // Exige número maior que zero.
    @Positive(message = "A capacidade deve ser maior que zero")
    // Campo capacidade: tipo Integer; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private Integer capacidade;

    // Opcional: se não for informado, a sala nasce ativa
    // Campo ativa: tipo Boolean; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private Boolean ativa;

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
    public Boolean getAtiva() { return ativa; }
    // Setter: atualiza o valor do campo.
    public void setAtiva(Boolean ativa) { this.ativa = ativa; }
}
