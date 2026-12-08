package br.rocket.sistema.domain.services;

import br.rocket.sistema.api.controllers.FuncionarioController;
import br.rocket.sistema.api.controllers.FuncionarioController.FiltroFuncionario;
import br.rocket.sistema.domain.models.Funcionario;
import br.rocket.sistema.domain.repositories.FuncionarioRepository;
import br.rocket.sistema.domain.specs.FuncionarioSpecs;
import br.rocket.sistema.security.entities.User;
import br.rocket.sistema.security.repositories.UserRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Serviço responsável por coordenar a busca personalizada de funcionários.
 *
 * <p>
 * Recebe os critérios de pesquisa definidos em {@link Filtro}, encaminha os
 * parâmetros para a construção de uma {@link Specification} por meio de
 * {@link FuncionarioSpecs} e delega a execução da consulta ao
 * {@link FuncionarioRepository}.
 *
 * @author MateusVSZ
 * @since 1.0
 * @see FuncionarioSpecs
 * @see FuncionarioRepository
 */
@Service
public class FuncionarioService {

    @Autowired
    private FuncionarioRepository repository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    public Funcionario adicionarFuncionario(Funcionario funcionario) {
        
        User usuario = new User(
                funcionario.getEmail(), 
                passwordEncoder.encode(funcionario.getPassword()),
                funcionario.getTipoAcesso().toString());
        
        userRepository.save(usuario);
        
        return repository.save(funcionario);
        
    }
    
    /**
     * Método buscarFuncionario Busca funcionários de acordo com os critérios
     * informados.
     *
     * <p>
     * Os filtros são utilizados para construir uma consulta dinâmica,
     * permitindo combinar diferentes parâmetros de pesquisa.
     *
     * @param busca objeto contendo os critérios de pesquisa
     * @return lista de funcionários que atendem aos critérios informados
     */
    public List<Funcionario> buscarFuncionario(FiltroFuncionario busca) {
        String nome = busca.nome();
        String email = busca.email();
        String cpf = busca.cpf();
        String telefone = busca.telefone();
        String cargo = busca.cargo();
        String tipoAcesso = busca.tipoAcesso();
        String unidade = busca.unidade();
        String crmv = busca.crmv();

        Specification<Funcionario> spec = FuncionarioSpecs.comFiltros(nome, email, cpf, telefone, cargo, tipoAcesso, unidade, crmv);
        return repository.findAll(spec);

    }
}
