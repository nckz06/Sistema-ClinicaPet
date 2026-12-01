package br.rocket.sistema.domain.models;

/**
 * 
 *
 * @author nckz06_
 * @since 1.0
 */
public enum StatusReprodutivo {
 
    ATIVO("Não Castrado"), CASTRADO("Castrado");
    
    private final String descricao;
    
    StatusReprodutivo(String descricao) {
        this.descricao = descricao;
    }    
    
    public String getDescricao() {
        return descricao;
    }
    
}
