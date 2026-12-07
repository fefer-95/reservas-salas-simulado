// Pacote Java: deve corresponder à estrutura de diretórios. Se renomear, ajuste imports também.
package br.com.senai.reservas.dto;

// Imports: trazem tipos e anotações usados nesta classe.
import br.com.senai.reservas.model.Sala;

/** Sala aninhada dentro da resposta de uma reserva (sem capacidade/ativa). */
// DTO de saída: define exatamente os campos retornados em JSON.
public class SalaResumoResponseDTO {

    // Campo id: tipo Long; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private Long id;
    // Campo nome: tipo String; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private String nome;
    // Campo localizacao: tipo String; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private String localizacao;

    // Fábrica estática: converte a entidade em DTO de resposta (ou cria o erro).
    public static SalaResumoResponseDTO de(Sala sala) {
        SalaResumoResponseDTO response = new SalaResumoResponseDTO();
        // Define o campo a partir da entrada ou da regra de negócio.
        response.setId(sala.getId());
        // Define o campo a partir da entrada ou da regra de negócio.
        response.setNome(sala.getNome());
        // Define o campo a partir da entrada ou da regra de negócio.
        response.setLocalizacao(sala.getLocalizacao());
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
}
