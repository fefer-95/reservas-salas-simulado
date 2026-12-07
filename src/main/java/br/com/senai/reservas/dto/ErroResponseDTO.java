// Pacote Java: deve corresponder à estrutura de diretórios. Se renomear, ajuste imports também.
package br.com.senai.reservas.dto;

// Imports: trazem tipos e anotações usados nesta classe.
import java.util.List;

// DTO de saída: define exatamente os campos retornados em JSON.
public class ErroResponseDTO {

    // Campo status: tipo int; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private int status;
    // Campo mensagem: tipo String; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private String mensagem;
    // Campo detalhes: tipo List<String>; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private List<String> detalhes;

    // Construtor: inicializa o objeto ou recebe dependências do Spring.
    public ErroResponseDTO() {
    }

    // Construtor: inicializa o objeto ou recebe dependências do Spring.
    public ErroResponseDTO(int status, String mensagem, List<String> detalhes) {
        // Atribui o valor recebido ao campo deste objeto.
        this.status = status;
        // Atribui o valor recebido ao campo deste objeto.
        this.mensagem = mensagem;
        // Atribui o valor recebido ao campo deste objeto.
        this.detalhes = detalhes;
    }

    // Fábrica estática: converte a entidade em DTO de resposta (ou cria o erro).
    public static ErroResponseDTO de(int status, String mensagem) {
        return new ErroResponseDTO(status, mensagem, List.of());
    }

    // Getter: devolve o valor do campo.
    public int getStatus() { return status; }
    // Setter: atualiza o valor do campo.
    public void setStatus(int status) { this.status = status; }

    // Getter: devolve o valor do campo.
    public String getMensagem() { return mensagem; }
    // Setter: atualiza o valor do campo.
    public void setMensagem(String mensagem) { this.mensagem = mensagem; }

    // Getter: devolve o valor do campo.
    public List<String> getDetalhes() { return detalhes; }
    // Setter: atualiza o valor do campo.
    public void setDetalhes(List<String> detalhes) { this.detalhes = detalhes; }
}
