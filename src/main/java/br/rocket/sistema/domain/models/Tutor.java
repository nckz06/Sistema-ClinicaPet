package br.rocket.sistema.domain.models;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.hibernate.validator.constraints.br.CPF;

/**
 * Representa um cadastro de um cliente/tutor no sistema geral da clínica
 * 
 * <p>Armazena os principais dados do cliente, como nome completo, CPF, e-mail, 
 * telefone e endereço para vínculo com a unidade do local. Além de puxar os pets
 * que estão associados a ele</p>
 * 
 * @author nckz06_
 * @since 1.1
 */

@Entity
public class Tutor {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank
    @Size(max = 60)
    private String nome;
    
    @CPF(message = "CPF inválido! Informe um CPF válido e sem pontuações")
    @Size(max = 11)
    @Column(nullable = false, unique = true)
    private String cpf;
    
    @Email(message = "E-mail inválido! Digite um endereço de e-mail válido (ex.: nome@exemplo.com).")
    @Size(max = 50)
    @Column(nullable = false, unique = true)
    private String email;
    
    @Pattern(
        regexp = "^[1-9]{2}9[0-9]{8}$",
        message = "Celular inválido! Informe o DDD seguido de 9 dígitos (ex: 11988887777)."
    )
    @Size(max = 11)
    @Column(nullable = false)
    private String telefone;
    
    @Column(nullable = false, length = 64)
    private String password;
    
    @NotBlank
    private String endereco;
    
    @Enumerated(EnumType.STRING)
    private TipoAcesso acesso = TipoAcesso.ROLE_USER;

    public Tutor() {
    }
    
    public Tutor(String nome, String cpf, String email, String telefone, String endereco) {
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.telefone = telefone;
        this.endereco = endereco;
    }

    public Tutor(Long id, String nome, String cpf, String email, String telefone, String password, String endereco) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.telefone = telefone;
        this.password = password;
        this.endereco = endereco;
    }
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public TipoAcesso getAcesso() {
        return acesso;
    }

    public void setAcesso(TipoAcesso acesso) {
        this.acesso = acesso;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 37 * hash + Objects.hashCode(this.cpf);
        hash = 37 * hash + Objects.hashCode(this.email);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Tutor other = (Tutor) obj;
        if (!Objects.equals(this.cpf, other.cpf)) {
            return false;
        }
        return Objects.equals(this.email, other.email);
    }

    
    
}
