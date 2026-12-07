// Pacote Java: deve corresponder à estrutura de diretórios. Se renomear, ajuste imports também.
package br.com.senai.reservas.exception;

/** Vira HTTP 404. */
// Exceção de negócio encaminhada ao GlobalExceptionHandler.
public class RecursoNaoEncontradoException extends RuntimeException {
    // Construtor: inicializa o objeto ou recebe dependências do Spring.
    public RecursoNaoEncontradoException(String mensagem) {
        // Encaminha a mensagem ao construtor da exceção pai.
        super(mensagem);
    }
}
