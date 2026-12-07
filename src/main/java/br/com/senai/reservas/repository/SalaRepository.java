// Pacote Java: deve corresponder à estrutura de diretórios. Se renomear, ajuste imports também.
package br.com.senai.reservas.repository;

// Imports: trazem tipos e anotações usados nesta classe.
import br.com.senai.reservas.model.Sala;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Componente responsável por acessar o banco.
@Repository
// Interface que herda CRUD pronto do Spring Data JPA.
public interface SalaRepository extends JpaRepository<Sala, Long> {

}
