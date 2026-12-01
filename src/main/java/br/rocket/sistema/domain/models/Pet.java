package br.rocket.sistema.domain.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Representa um cadastro de um pet no sistema geral da clínica.
 * 
 * <p>Armazena os principais dados do animal de estimação, como nome, espécie,
 * raça, sexo, status de reprodução, peso e tutor associado.</p>
 * 
 * @author nckz06_
 * @since 1.0
 * @see Tutor
 * @see SexoEnum
 * @see StatusReprodutivo
 */

@Entity
public class Pet {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank
    @Size(max = 60)
    private String nome;
    
    @NotBlank
    private String especie;
    
    @NotBlank
    private String raca;
    
    @Enumerated(EnumType.STRING)
    private SexoEnum sexo;
     
    @Enumerated(EnumType.STRING)
    private StatusReprodutivo statusReprodutivo;
    
    @NotNull
    private double peso;
    
    @ManyToOne
    @JsonBackReference
    @JoinColumn(name = "tutor_id")
    private Tutor tutor;

    public Pet() {
    }

    public Pet(Long id, String nome, String especie, String raca, SexoEnum sexo, StatusReprodutivo statusReprodutivo, double peso, Tutor tutor) {
        this.id = id;
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        this.sexo = sexo;
        this.statusReprodutivo = statusReprodutivo;
        this.peso = peso;
        this.tutor = tutor;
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

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public SexoEnum getSexo() {
        return sexo;
    }

    public void setSexo(SexoEnum sexo) {
        this.sexo = sexo;
    }

    public StatusReprodutivo getStatusReprodutivo() {
        return statusReprodutivo;
    }

    public void setStatusReprodutivo(StatusReprodutivo statusReprodutivo) {
        this.statusReprodutivo = statusReprodutivo;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public Tutor getTutor() {
        return tutor;
    }

    public void setTutor(Tutor tutor) {
        this.tutor = tutor;
    }
    
}
