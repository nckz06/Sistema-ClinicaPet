package br.rocket.sistema.domain.specs;

import br.rocket.sistema.domain.models.Tutor;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

/**
 * Define especificações ({@link Specification}) reutilizáveis para consultas 
 * dinâmicas da entidade {@link Tutor}.
 * 
 * <p>Permite combinar critérios de filtragem como nome, cpf, e-mail e telefone
 * do cliente. Filtros informados como {@code null} são ignorados na composição da consulta.</p>
 * 
 * @author nckz06_
 * @since 1.0
 * @see Tutor
 * @see br.rocket.sistema.domain.repositories.TutorRepository
 */
public class TutorSpecs {
   
    public static Specification<Tutor> comFiltros(
            String nome, String cpf, String email, String telefone
    ) {
    
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();
            
            if (nome != null && !nome.isEmpty()) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("nome")), 
                        "%" + nome.toLowerCase() + "%"));
            }
            
            if (cpf != null && !cpf.isEmpty()) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("cpf")), 
                        "%" + cpf + "%"));
            }
            
            if (email != null && !email.isEmpty()) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("email")), 
                        "%" + email.toLowerCase() + "%"));
            }
            
            if (telefone != null && !telefone.isEmpty()) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("telefone")), 
                        "%" + telefone + "%"));
            }
            
            return criteriaBuilder.and(predicates.toArray(new jakarta.persistence.criteria.Predicate[0]));
            
        };
        
    }
    
}
