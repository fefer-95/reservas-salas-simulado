// Pacote Java: deve corresponder à estrutura de diretórios. Se renomear, ajuste imports também.
package br.com.senai.reservas.dto;

// DTO de saída: define exatamente os campos retornados em JSON.
public class StatusResponseDTO {

    // Campo status: tipo String; adapte junto aos DTOs, SQL e mapeamentos quando necessário.
    private String status;

    // Construtor: inicializa o objeto ou recebe dependências do Spring.
    public StatusResponseDTO() {
    }

    // Construtor: inicializa o objeto ou recebe dependências do Spring.
    public StatusResponseDTO(String status) {
        // Atribui o valor recebido ao campo deste objeto.
        this.status = status;
    }

    // Getter: devolve o valor do campo.
    public String getStatus() { return status; }
    // Setter: atualiza o valor do campo.
    public void setStatus(String status) { this.status = status; }
}
