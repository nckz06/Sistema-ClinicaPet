package br.rocket.sistema.domain.specs;

import br.rocket.sistema.domain.models.Pet;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

/**
 * Define especificações ({@link Specification}) reutilizáveis para consultas 
 * dinâmicas da entidade {@link Pet}.
 * 
 * <p>Permite combinar critérios de filtragem como nome, especie, raca, sexo, 
 * status de reprodução, peso, nome do tutor e cpf do tutor do pet. Filtros 
 * informados como {@code null} são ignorados na composição da consulta.</p>
 * 
 * @author nckz06_
 * @since 1.0
 * @see Pet
 * @see br.rocket.sistema.domain.repositories.PetRepository
 */
public class PetSpecs {
    
    public static Specification<Pet> comFiltros(
        String nome, String especie, String raca, String sexo,
        String statusReprodutivo, Double pesoMinimo, Double pesoMaximo, 
        String nomeTutor, String cpfTutor
    ) {
        
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();
            
            if (nome != null && !nome.isEmpty()) {
                predicates.add(
                    criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("nome")),
                        "%" + nome.toLowerCase() + "%"
                ));
            }
            
            if (especie != null && !especie.isEmpty()) {
                predicates.add(
                    criteriaBuilder.equal(
                        criteriaBuilder.lower(root.get("especie")), 
                        especie.toLowerCase()
                    )
                );
            }
            
            if (raca != null && !raca.isEmpty()) {
                predicates.add(
                    criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("raca")),
                        "%" + raca.toLowerCase() + "%"
                    )
                );
            }
            
            if (sexo != null && !sexo.isEmpty()) {
                predicates.add(
                    criteriaBuilder.equal(
                        criteriaBuilder.lower(root.get("sexo")), 
                        sexo.toLowerCase()
                    )
                );
            }
            
            if (statusReprodutivo != null && !statusReprodutivo.isEmpty()) {
                predicates.add(
                    criteriaBuilder.equal(
                        criteriaBuilder.lower(root.get("statusReprodutivo")), 
                        statusReprodutivo.toLowerCase()
                    )
                );
            }
            
            if (pesoMinimo != null && pesoMaximo != null) {
                predicates.add(
                    criteriaBuilder.between(
                            root.get("peso"), pesoMinimo, pesoMaximo
                    )
                );
            }
            else if (pesoMinimo != null) {
                predicates.add(
                    criteriaBuilder.greaterThanOrEqualTo(
                            root.get("peso"), pesoMinimo
                    )
                );
            }
            else if (pesoMaximo != null) {
                predicates.add(
                    criteriaBuilder.lessThanOrEqualTo(
                            root.get("peso"), pesoMaximo
                    )
                );
            }
            
            if (nomeTutor != null && !nomeTutor.isEmpty()) {
                predicates.add(
                    criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("tutor").get("nome")), 
                        "%" + nomeTutor.toLowerCase() + "%"
                    )
                );
            }
            
            if (cpfTutor != null && !cpfTutor.isEmpty()) {
                predicates.add(
                    criteriaBuilder.equal(
                        root.get("tutor").get("cpf"), 
                        cpfTutor
                    )
                );
            }
            
            return criteriaBuilder.and(predicates.toArray(new jakarta.persistence.criteria.Predicate[0]));
        };
        
    }
    
}
