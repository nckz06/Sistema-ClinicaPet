package br.rocket.sistema.domain.repositories;

import br.rocket.sistema.domain.models.Pet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

/**
 * Repositório responsável pelas operações de persistência e consulta da entidade
 * {@link Pet}.
 * 
 * <p>Além das operações básicas herdadas de {@link JpaRepository}, disponibiliza
 * consultas customizadas de acordo com as características da entidade.</p> 
 * <p>E, como forma de complemento, foram herdados operações do {@link JpaSpecificationExecutor} para tornar as consultas customizadas mais práticas
 * diminuindo a quantidade de endpoints usados pela entidade.</p>
 * 
 * @author nckz06_
 * @since 1.0
 * @see Pet
 * @see br.rocket.sistema.domain.services.PetService
 */
public interface PetRepository extends JpaRepository<Pet, Long>, JpaSpecificationExecutor<Pet>  {
    
    
    
}
