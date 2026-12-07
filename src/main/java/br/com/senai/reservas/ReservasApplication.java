// Pacote Java: deve corresponder à estrutura de diretórios. Se renomear, ajuste imports também.
package br.com.senai.reservas;

// Imports: trazem tipos e anotações usados nesta classe.
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Ativa configuração automática e busca componentes nos subpacotes.
@SpringBootApplication
// Ponto de entrada: inicia Spring, servidor HTTP e configuração automática.
public class ReservasApplication {

    // Método responsável por esta operação; confira entrada e retorno.
    public static void main(String[] args) {
        // Inicia o servidor e o contexto Spring.
        SpringApplication.run(ReservasApplication.class, args);
    }
}
