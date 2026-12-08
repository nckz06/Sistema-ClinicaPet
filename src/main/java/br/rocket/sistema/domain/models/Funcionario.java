package br.rocket.sistema.domain.models;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Representa a entidade Funcionário no sistema.
 *
 * <p>Mapeada pelo JPA para persistência no banco de dados, reúne as
 * informações de identificação, contato, vínculo profissional e
 * nível de acesso dos funcionários cadastrados.
 *
 * <p>O tipo de acesso é representado pelo enum {@link TipoAcesso},
 * permitindo identificar o perfil de cada funcionário na aplicação.
 *
 * @author MateusVSZ
 * @since 1.0
 * @see TipoAcesso
 */
@Entity
public class Funcionario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 60)
    private String nome;

    @NotBlank
    @Email
    @Size(max = 255)
    private String email;

    @NotBlank
    @Size(max = 11)
    private String cpf;

    @NotBlank
    @Size(max = 12)
    private String password;

    @NotBlank
    @Size(max = 11)
    private String telefone;

    @NotBlank
    @Size(max = 255)
    private String cargo;

    @Enumerated(EnumType.STRING)
    private TipoAcesso tipoAcesso;

    @NotBlank
    @Size(max = 255)
    private String unidade;

    @NotBlank
    @Size(max = 15)
    private String crmv;

    public Funcionario() {
    }

    public Funcionario(
            Long id, String nome, String email, String cpf, String password, 
            String telefone, String cargo, TipoAcesso tipoAcesso,
            String unidade, String crmv
    ) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.password = password;
        this.telefone = telefone;
        this.cargo = cargo;
        this.tipoAcesso = tipoAcesso;
        this.unidade = unidade;
        this.crmv = crmv;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getTipoAcesso() {
        return tipoAcesso.getDescricao();
    }

    public void setTipoAcesso(TipoAcesso tipoAcesso) {
        this.tipoAcesso = tipoAcesso;
    }

    public String getUnidade() {
        return unidade;
    }

    public void setUnidade(String unidade) {
        this.unidade = unidade;
    }

    public String getCrmv() {
        return crmv;
    }

    public void setCrmv(String crmv) {
        this.crmv = crmv;
    }
}