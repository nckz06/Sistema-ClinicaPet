package br.rocket.sistema.domain.exceptions;

/**
 * Interceptador global responsável por capturar exceções lançadas pelos controladores
 * e convertê-las em respostas HTTP padronizadas.
 *
 * <p>Padroniza o corpo das respostas de erro utilizando {@link ProblemaException}
 * e mapeia violações de regras de negócio, erros de validação e falhas inesperadas
 * para seus respectivos códigos de status HTTP.</p>
 * 
 * @author nckz06_
 * @since 1.0
 * @see br.rocket.sistema.api.exceptionhandlers.ProblemaException
 * @see br.rocket.sistema.api.exceptionhandlers.ApiExceptionHandler
 */
public class DomainException extends RuntimeException {
    
    private static final long serialVersionUID = 1L;
    
    public DomainException(String message) {
        super(message);
    }
    
}
