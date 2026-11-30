package br.rocket.sistema.domain.services;

import br.rocket.sistema.api.controllers.TutorController;
import br.rocket.sistema.domain.models.Tutor;
import br.rocket.sistema.domain.repositories.TutorRepository;
import br.rocket.sistema.domain.specs.TutorSpecs;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

/**
 * Serviço responsável pelas regras de negócio e gerenciamento das funcionalidades do {@link Tutor}.
 * 
 * <p>Coordena a criação, validação dos dados e aplicação das operações disponibilizadas 
 * pelo {@link JpaSpecificationExecutor} e {@link Specification}, garantindo a 
 * consistência transacional das operações.</p>
 * 
 * @author nckz06_
 * @since 1.0
 * @see Tutor
 * @see TutorRepository
 * @see TutorSpecs
 */

@Service
public class TutorService {
    
    @Autowired
    private TutorRepository repository;
    
    public List<Tutor> buscarTutor(TutorController.FiltroTutor filtro) {
        
        String nome = filtro.nome();
        String cpf = filtro.cpf();
        String email = filtro.email();
        String telefone = filtro.telefone();
        
        Specification<Tutor> spec = TutorSpecs.comFiltros(
                nome, cpf, email, telefone
        );
        
        return repository.findAll(spec);
        
    }
    
}
