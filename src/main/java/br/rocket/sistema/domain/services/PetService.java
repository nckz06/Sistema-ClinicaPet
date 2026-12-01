package br.rocket.sistema.domain.services;

import br.rocket.sistema.api.controllers.PetController;
import br.rocket.sistema.domain.models.Pet;
import br.rocket.sistema.domain.repositories.PetRepository;
import br.rocket.sistema.domain.specs.PetSpecs;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

/**
 * Serviço responsável pelas regras de negócio e gerenciamento das funcionalidades 
 * do {@link Pet}.
 * 
 * <p>Coordena a criação, validação dos dados e aplicação das operações disponibilizadas 
 * pelo {@link Specification}, garantindo a consistência transacional das operações.</p>
 *
 * @author nckz06_
 * @since 1.0
 * @see Pet
 * @see PetRepository
 */

@Service
public class PetService {
    
    @Autowired
    private PetRepository repository;
    
    public List<Pet> buscarPet(PetController.FiltroPet filtro) {
        
        String nome = filtro.nome();
        String especie = filtro.especie();
        String raca = filtro.raca();
        String sexo = filtro.sexo();
        String statusReprodutivo = filtro.statusReprodutivo();
        Double pesoMinimo = filtro.pesoMinimo();
        Double pesoMaximo = filtro.pesoMaximo();
        String nomeTutor = filtro.nomeTutor();
        String cpfTutor = filtro.cpfTutor();
        
        Specification<Pet> spec = PetSpecs.comFiltros(
            nome, especie, raca, sexo, statusReprodutivo,
            pesoMinimo, pesoMaximo, nomeTutor, cpfTutor
        );
        
        return repository.findAll(spec);
        
    }
    
}
