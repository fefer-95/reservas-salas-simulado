// Pacote Java: deve corresponder à estrutura de diretórios. Se renomear, ajuste imports também.
package br.com.senai.reservas.exception;

/** Requisição bem formada, mas que viola uma regra de negócio. Vira HTTP 422. */
// Exceção de negócio encaminhada ao GlobalExceptionHandler.
public class RegraNegocioException extends RuntimeException {
    // Construtor: inicializa o objeto ou recebe dependências do Spring.
    public RegraNegocioException(String mensagem) {
        // Encaminha a mensagem ao construtor da exceção pai.
        super(mensagem);
    }
}
