package br.rocket.sistema.domain.repositories;

import br.rocket.sistema.domain.models.Tutor;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

/**
 * Repositório responsável pelas operações de persistência e consulta da entidade
 * {@link Tutor}.
 * 
 * <p>Além das operações básicas herdadas de {@link JpaRepository}, disponibiliza
 * consultas customizadas de acordo com as características da entidade.</p> 
 * <p>E, como forma de complemento, foram herdados operações do {@link JpaSpecificationExecutor} 
 * para tornar as consultas customizadas mais práticas diminuindo a quantidade 
 * de endpoints usados pela entidade.</p>
 * 
 * @author nckz06_
 * @since 1.0
 * @see Tutor
 * @see br.rocket.sistema.domain.services.TutorService
 */

@Repository
public interface TutorRepository extends JpaRepository<Tutor, Long>, JpaSpecificationExecutor<Tutor> {
    
    List<Tutor> findByNomeContainingIgnoreCase(String nome);
    Optional<Tutor> findByCpf(String cpf);
    Optional<Tutor> findByEmail(String email);
    List<Tutor> findByTelefoneContaining(String telefone);
    
}
