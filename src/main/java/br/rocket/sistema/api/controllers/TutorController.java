package br.rocket.sistema.api.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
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

import br.rocket.sistema.domain.models.TipoAcesso;
import br.rocket.sistema.domain.models.Tutor;
import br.rocket.sistema.domain.repositories.TutorRepository;
import br.rocket.sistema.domain.services.TutorService;
import jakarta.validation.Valid;

/**
 * Controlador REST responsável por expor os endpoints de gerenciamento de clientes.
 *
 * <p>Disponibiliza operações HTTP sob a rota base {@code /api/tutores} para criação,
 * consulta e exclusão de clientes no formato JSON. Requer usuário autenticado.</p>
 * 
 * @author nckz06_
 * @since 1.1
 * @see Tutor
 * @see TutorRepository
 * @see TutorService
 */

@CrossOrigin
@RestController
@RequestMapping("/api/tutores")
public class TutorController {
    
    public record FiltroTutor (
        String nome, String cpf, String email,
        String telefone
    ) {}
    
    @Autowired
    private TutorRepository repository;
    
    @Autowired
    private TutorService service;
    
    @GetMapping
    public ResponseEntity<List<Tutor>> listarTodosTutores(
            @RequestBody(required = false) FiltroTutor filtro) {
        
        if (filtro == null) {
            filtro = new FiltroTutor(null, null, null, null);
        }
        
        List<Tutor> result = service.buscarTutor(filtro);
        
        if (result.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        return ResponseEntity.ok(result);
    
    }
    
    @GetMapping("/id/{id}")
    public ResponseEntity<Tutor> listarTutorPorId(@PathVariable Long id) {
        
        Optional<Tutor> result = repository.findById(id);
        
        if (result.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        return ResponseEntity.ok(result.get());
        
    }
    
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Tutor adicionarTutor(@Valid @RequestBody Tutor tutor) {
        tutor.setAcesso(TipoAcesso.ROLE_USER);
        return service.adicionarTutor(tutor);
        
    }
    
    @PostMapping("/cadastro")
    @ResponseStatus(HttpStatus.CREATED)
    public Tutor cadastrarTutor(@Valid @RequestBody Tutor tutor) {
        tutor.setAcesso(TipoAcesso.ROLE_USER);
        return service.adicionarTutor(tutor);
    }
    
    @PutMapping("/id/{id}")
    public ResponseEntity<Tutor> atualizarTutor(
            @PathVariable Long id,
            @Valid @RequestBody Tutor tutor
    ) {
     
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        
        tutor.setId(id);
        tutor = repository.save(tutor);
        return ResponseEntity.ok(tutor);
        
    }
    
    @DeleteMapping("/id/{id}")
    public ResponseEntity<Void> excluirTutor(@PathVariable Long id) {
        
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
        
    }
    
    @GetMapping("/me")
    public ResponseEntity<Tutor> listarTutorAutenticado(Authentication authentication) {
        Optional<Tutor> tutor = repository.findByEmail(authentication.getName());
        return tutor.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
    
}
