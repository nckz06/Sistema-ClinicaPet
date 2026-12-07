/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.rocket.sistema.domain.repositories;

import br.rocket.sistema.domain.models.Funcionario;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 *
 * @author digma
 */
@Repository
public interface FuncionarioRepository extends JpaRepository <Funcionario, Long>, JpaSpecificationExecutor<Funcionario> {

    List<Funcionario> findByNomeContainingIgnoreCase(String nome);

    Optional<Funcionario> findByCpf(String cpf);

    Optional<Funcionario> findByEmailIgnoreCase(String email);

    List<Funcionario> findByCargoContainingIgnoreCase(String cargo);

    Optional<Funcionario> findByTelefone(String telefone);

    List<Funcionario> findByUnidadeContainingIgnoreCase(String unidade);

    @Query(nativeQuery = true, value = "SELECT * FROM Funcionario f WHERE LOWER(f.tipo_acesso) = LOWER(:tipoAcesso)")
    List<Funcionario> findByAcesso(@Param("tipoAcesso") String tipo);

    Optional<Funcionario> findByCrmv(String crmv);
}
