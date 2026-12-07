// Pacote Java: deve corresponder à estrutura de diretórios. Se renomear, ajuste imports também.
package br.com.senai.reservas.exception;

/** Conflito com o estado atual dos dados (horário ocupado, status inválido para a operação). Vira HTTP 409. */
// Exceção de negócio encaminhada ao GlobalExceptionHandler.
public class ConflitoException extends RuntimeException {
    // Construtor: inicializa o objeto ou recebe dependências do Spring.
    public ConflitoException(String mensagem) {
        // Encaminha a mensagem ao construtor da exceção pai.
        super(mensagem);
    }
}
