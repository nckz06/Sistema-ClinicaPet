package br.rocket.sistema.api.exceptionhandlers;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Representa a estrutura utilizada para as exceções lançadas pelos controladores
 * HTTP.
 * 
 * <p>Armazena os principais dados da exceção, como título do problema localizado,
 * código de status HTTP, data e hora do acontecimento e os campos referente ao 
 * cadastro que causaram o problema.</p>
 * 
 * @author nckz06_
 * @since 1.0
 * @see ApiExceptionHandler
 */
public class ProblemaException {
    
    private Integer status;
    private LocalDateTime dataHora;
    private String titulo;
    
    private List<CampoProblema> problemas;

    public ProblemaException(
            String titulo, Integer status, LocalDateTime dataHora, 
            List<CampoProblema> problemas
    ) {
        this.titulo = titulo;
        this.status = status;
        this.dataHora = dataHora;
        this.problemas = problemas;
    }

    public ProblemaException() {
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    
    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public List<CampoProblema> getProblemas() {
        return problemas;
    }

    public void setProblemas(List<CampoProblema> problemas) {
        this.problemas = problemas;
    }
    
    public static class CampoProblema {
        
        private String campo;
        private String mensagem;

        public CampoProblema() {
        }
        
        public CampoProblema(String campo, String mensagem) {
            this.campo = campo;
            this.mensagem = mensagem;
        }

        public String getCampo() {
            return campo;
        }

        public void setCampo(String campo) {
            this.campo = campo;
        }

        public String getMensagem() {
            return mensagem;
        }

        public void setMensagem(String mensagem) {
            this.mensagem = mensagem;
        }
        
    }
    
}
