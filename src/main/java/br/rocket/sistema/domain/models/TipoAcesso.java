
package br.rocket.sistema.domain.models;

/**
 * Define os níveis de acesso disponíveis para os funcionários
 * cadastrados no sistema.
 *
 * <p>Cada valor representa um perfil de acesso da aplicação.
 * O atributo {@code descricao} permite associar uma identificação
 * textual ao perfil, facilitando sua apresentação ao usuário.
 *
 * <p>A descrição pode ser nula quando não for explicitamente
 * definida no construtor.
 *
 * @author MateusVSZ
 * @since 1.0
 */

public enum TipoAcesso {
    
    ADMIN("Administrador"), PROFISSIONAL, RECEPCAO;
    
    private final String descricao;
    
    TipoAcesso(String descricao){
        this.descricao = descricao;
        
    }
    TipoAcesso(){
        this.descricao = null;
    }
    public String getDescricao(){
        return descricao;
    }
 
}
