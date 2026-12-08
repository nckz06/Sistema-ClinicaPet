package br.rocket.sistema.api.controllers;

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

import br.rocket.sistema.domain.models.Funcionario;
import br.rocket.sistema.domain.repositories.FuncionarioRepository;
import br.rocket.sistema.domain.services.FuncionarioService;
import jakarta.validation.Valid;

/**
 * Controlador REST responsável por disponibilizar os endpoints de gerenciamento
 * e consulta de funcionários.
 *
 * <p>
 * Disponibiliza operações de cadastro, listagem, atualização, exclusão e
 * pesquisa personalizada de funcionários.
 *
 * <p>
 * A pesquisa personalizada utiliza o record {@link Filtro}, que agrupa os
 * critérios de consulta e os encaminha ao {@link FuncionarioService} para
 * processamento.
 *
 * @author MateusVSZ
 * @since 1.0
 * @see Funcionario
 * @see FuncionarioRepository
 * @see FuncionarioService
 */
@CrossOrigin
@RestController
@RequestMapping("/api/funcionarios")
public class FuncionarioController {

    @Autowired
    private FuncionarioRepository repository;

    @Autowired
    private FuncionarioService service;

    public record FiltroFuncionario(
            String nome,
            String email,
            String cpf,
            String telefone,
            String cargo,
            String tipoAcesso,
            String unidade,
            String crmv
            ) {

    }

    @GetMapping
    public ResponseEntity<List<Funcionario>> listarTodos(
            @RequestBody(required = false) FiltroFuncionario filtro) {

        if (filtro == null) {
            filtro = new FiltroFuncionario(null, null, null, null, null, null, null, null);
        }

        List<Funcionario> result = service.buscarFuncionario(filtro);
        if (result.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(result);
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<Funcionario> procurarPorId(@PathVariable Long id) {
        Optional<Funcionario> result = repository.findById(id);
        if (result.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(result.get());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Funcionario cadastrar(@RequestBody @Valid Funcionario funcionario) {

        return service.adicionarFuncionario(funcionario);
    }

    @PutMapping("/id/{id}")
    public ResponseEntity<Funcionario> atualizar(@PathVariable Long id, @RequestBody @Valid Funcionario funcionario) {

        if (repository.existsById(id)) {
            funcionario.setId(id);
            funcionario = repository.save(funcionario);
            return ResponseEntity.ok(funcionario);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/id/{id}")
    public ResponseEntity<Funcionario> apagar(@PathVariable Long id) {

        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

}
