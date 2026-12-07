package br.rocket.sistema.domain.specs;

import br.rocket.sistema.domain.models.Funcionario;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.jpa.domain.Specification;

/**
 * Classe responsável pela definição de critérios dinâmicos de consulta
 * para a entidade {@link Funcionario}.
 *
 * <p>Utiliza a API de Specifications do Spring Data JPA para construir
 * consultas de acordo com os parâmetros recebidos.
 *
 * <p>Os critérios são adicionados individualmente conforme os filtros
 * informados e combinados por meio de uma condição lógica {@code AND},
 * permitindo realizar pesquisas com múltiplos parâmetros.
 *
 * @author MateusVSZ
 * @since 1.0
 * @see
 * @see Funcionario
 */


public class FuncionarioSpecs {

    public static Specification<Funcionario> comFiltros(
            String nome,
            String email,
            String cpf,
            String telefone,
            String cargo,
            String tipoAcesso,
            String unidade,
            String crmv
    ) {
        return (root, query, criteriaBuilder) -> { //root = entidade, query = consulta a ser contruida, criteria..serve para construir as condições da consulta
            List<Predicate> predicates = new ArrayList<>();

            if (nome != null && !nome.isEmpty()) {
                predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("nome")), "%" + nome.toLowerCase() + "%"));
            }
            if (email != null && !email.isEmpty()) {
                predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("email")), "%" + email.toLowerCase() + "%"));
            }

            if (cpf != null && !cpf.isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get("cpf"), cpf));
            }

            if (telefone != null && !telefone.isEmpty()) {
                predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("telefone")),"%" + telefone.toLowerCase() + "%"));
            }
            if (cargo != null && !cargo.isEmpty()) {
                predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("cargo")), "%" + cargo.toLowerCase() + "%"));
            }
            if (tipoAcesso != null) {
                predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("tipoAcesso")), "%" + tipoAcesso.toLowerCase() + "%"));
            }
            if (crmv != null && !crmv.isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get("crmv"), crmv));
            }
            if (unidade != null && !unidade.isEmpty()) {
                predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("unidade")), "%" + unidade.toLowerCase() + "%"));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };

    }
}
