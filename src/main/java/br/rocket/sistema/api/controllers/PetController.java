package br.rocket.sistema.api.controllers;

import br.rocket.sistema.domain.models.Pet;
import br.rocket.sistema.domain.models.Tutor;
import br.rocket.sistema.domain.repositories.PetRepository;
import br.rocket.sistema.domain.services.PetService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST responsável por expor os endpoints de gerenciamento de pets.
 *
 * <p>Disponibiliza operações HTTP sob a rota base {@code /api/pets} para criação,
 * consulta e exclusão dos pets no formato JSON. Requer usuário autenticado.</p>
 * 
 * @author nckz06_
 * @since 1.0
 * @see Pet
 * @see PetRepository
 * @see PetService
 */

@CrossOrigin
@RestController
@RequestMapping("/api/pets")
public class PetController {

    public record FiltroPet(
        String nome, String especie, String raca,
        String sexo, String statusReprodutivo, Double pesoMinimo,
        Double pesoMaximo, String nomeTutor, String cpfTutor
    ) {}
    
    @Autowired
    private PetRepository repository;
    
    @Autowired
    private PetService service;
    
    @GetMapping
    public ResponseEntity<List<Pet>> listarTodos(
            @RequestBody(required = false) FiltroPet filtro) {
        
        if (filtro == null) {
            filtro = new FiltroPet(
                    null, null, null, null, null, null, null, null, null);
        }
        
        List<Pet> result = service.buscarPet(filtro);
        
        if (result.isEmpty()) return ResponseEntity.notFound().build();
        
        return ResponseEntity.ok(result);
        
    }
    
    @GetMapping("/id/{id}")
    public ResponseEntity<Pet> listarPorId(@PathVariable Long id) {
        
        Optional<Pet> result = repository.findById(id);
        
        if (result.isEmpty()) return ResponseEntity.notFound().build();
        
        return ResponseEntity.ok(result.get());
        
    }
    
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Pet adicionarRegistro(@Valid @RequestBody Pet pet) {
        
        return repository.save(pet);
        
    }
    
    @PutMapping("/id/{id}")
    public ResponseEntity<Pet> atualizarRegistro(
            @PathVariable Long id,
            @Valid @RequestBody Pet pet) {
        
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        
        pet.setId(id);
        pet = repository.save(pet);
        return ResponseEntity.ok(pet);
        
    }
    
    @DeleteMapping("/id/{id}")
    public ResponseEntity<Void> excluirRegistro(@PathVariable Long id) {
        
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
        
    }
    
}
