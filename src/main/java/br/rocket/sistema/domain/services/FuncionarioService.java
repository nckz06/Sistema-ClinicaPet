/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.rocket.sistema.domain.services;

import br.rocket.sistema.api.controllers.FuncionarioController.Filtro;
import br.rocket.sistema.domain.models.Funcionario;
import br.rocket.sistema.domain.repositories.FuncionarioRepository;
import br.rocket.sistema.domain.specs.FuncionarioSpecs;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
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
    private FuncionarioRepository funcionarioRepository;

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
    public List<Funcionario> buscarFuncionario(Filtro busca) {
        String nome = busca.nome();
        String email = busca.email();
        String cpf = busca.cpf();
        String telefone = busca.telefone();
        String cargo = busca.cargo();
        String tipoAcesso = busca.tipoAcesso();
        String unidade = busca.unidade();
        String crmv = busca.crmv();

        Specification<Funcionario> spec = FuncionarioSpecs.comFiltros(nome, email, cpf, telefone, cargo, tipoAcesso, unidade, crmv);
        return funcionarioRepository.findAll(spec);

    }
}
