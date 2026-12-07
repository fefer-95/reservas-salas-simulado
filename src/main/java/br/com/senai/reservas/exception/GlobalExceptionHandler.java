// Pacote Java: deve corresponder à estrutura de diretórios. Se renomear, ajuste imports também.
package br.com.senai.reservas.exception;

// Imports: trazem tipos e anotações usados nesta classe.
import br.com.senai.reservas.dto.ErroResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

// Imports: trazem tipos e anotações usados nesta classe.
import java.util.List;

// Intercepta exceções dos controllers.
@RestControllerAdvice
// Centraliza erros e os transforma em respostas HTTP padronizadas.
public class GlobalExceptionHandler {

    // Seleciona a exceção tratada pelo método abaixo.
    @ExceptionHandler(RecursoNaoEncontradoException.class)
    // Método responsável por esta operação; confira entrada e retorno.
    public ResponseEntity<ErroResponseDTO> naoEncontrado(RecursoNaoEncontradoException ex) {
        return resposta(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    // Seleciona a exceção tratada pelo método abaixo.
    @ExceptionHandler(RegraNegocioException.class)
    // Método responsável por esta operação; confira entrada e retorno.
    public ResponseEntity<ErroResponseDTO> regraNegocio(RegraNegocioException ex) {
        return resposta(HttpStatus.UNPROCESSABLE_ENTITY, ex.getMessage());
    }

    // Seleciona a exceção tratada pelo método abaixo.
    @ExceptionHandler(ConflitoException.class)
    // Método responsável por esta operação; confira entrada e retorno.
    public ResponseEntity<ErroResponseDTO> conflito(ConflitoException ex) {
        return resposta(HttpStatus.CONFLICT, ex.getMessage());
    }

    // Falha no @Valid do corpo da requisição
    // Seleciona a exceção tratada pelo método abaixo.
    @ExceptionHandler(MethodArgumentNotValidException.class)
    // Método responsável por esta operação; confira entrada e retorno.
    public ResponseEntity<ErroResponseDTO> validacao(MethodArgumentNotValidException ex) {
        List<String> detalhes = ex.getBindingResult().getAllErrors().stream()
                .map(erro -> erro.getDefaultMessage())
                .sorted()
                .toList();
        return ResponseEntity.badRequest()
                .body(new ErroResponseDTO(HttpStatus.BAD_REQUEST.value(), "Dados inválidos", detalhes));
    }

    // JSON malformado, data em formato errado, etc.
    // Seleciona a exceção tratada pelo método abaixo.
    @ExceptionHandler(HttpMessageNotReadableException.class)
    // Método responsável por esta operação; confira entrada e retorno.
    public ResponseEntity<ErroResponseDTO> corpoIlegivel(HttpMessageNotReadableException ex) {
        return resposta(HttpStatus.BAD_REQUEST, "Corpo da requisição inválido ou mal formatado");
    }

    // /reservas/abc ou /reservas?status=XYZ
    // Seleciona a exceção tratada pelo método abaixo.
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    // Método responsável por esta operação; confira entrada e retorno.
    public ResponseEntity<ErroResponseDTO> tipoInvalido(MethodArgumentTypeMismatchException ex) {
        return resposta(HttpStatus.BAD_REQUEST, "Valor inválido para o parâmetro '" + ex.getName() + "'");
    }

    // Cria a resposta HTTP com status e corpo de erro.
    private ResponseEntity<ErroResponseDTO> resposta(HttpStatus status, String mensagem) {
        return ResponseEntity.status(status).body(ErroResponseDTO.de(status.value(), mensagem));
    }
}
