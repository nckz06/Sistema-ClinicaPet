package br.rocket.sistema.domain.models;

/**
 *
 * @author nckz06_
 * @since 1.0
 */
public enum SexoEnum {
    
    MACHO("Macho"), FEMEA("Fêmea");
    
    private final String descricao;

    private SexoEnum(String descricao) {
        this.descricao = descricao;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
}
