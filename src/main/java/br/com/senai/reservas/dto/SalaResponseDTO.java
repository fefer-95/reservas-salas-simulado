// Pacote Java: deve corresponder à estrutura de diretórios. Se renomear, ajuste imports também.
package br.com.senai.reservas.dto;

// Imports: trazem tipos e anotações usados nesta classe.
import br.com.senai.reservas.model.Sala;

// DTO de saída: define exatamente os campos retornados em JSON.
public class SalaResponseDTO {

    // Campo id: tipo Long; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private Long id;
    // Campo nome: tipo String; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private String nome;
    // Campo localizacao: tipo String; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private String localizacao;
    // Campo capacidade: tipo Integer; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private Integer capacidade;
    // Campo ativa: tipo boolean; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private boolean ativa;

    // Converte a entidade no DTO de resposta
    // Fábrica estática: converte a entidade em DTO de resposta (ou cria o erro).
    public static SalaResponseDTO de(Sala sala) {
        SalaResponseDTO response = new SalaResponseDTO();
        // Define o campo a partir da entrada ou da regra de negócio.
        response.setId(sala.getId());
        // Define o campo a partir da entrada ou da regra de negócio.
        response.setNome(sala.getNome());
        // Define o campo a partir da entrada ou da regra de negócio.
        response.setLocalizacao(sala.getLocalizacao());
        // Define o campo a partir da entrada ou da regra de negócio.
        response.setCapacidade(sala.getCapacidade());
        // Define o campo a partir da entrada ou da regra de negócio.
        response.setAtiva(sala.isAtiva());
        return response;
    }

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
