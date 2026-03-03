package br.com.vetus.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "idosos")
public class Idoso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nome;
    private LocalDate dataNascimento;
    private String cpf;
    
    @ManyToOne
    @JoinColumn(name = "quarto_id")
    private Quarto quarto;
    
    @OneToMany(mappedBy = "idoso")
    private List<Familiar> familiares;
    
    @OneToMany(mappedBy = "idoso")
    private List<Medicamento> medicamentos;
    
    @OneToMany(mappedBy = "idoso")
    private List<Atividade> atividadesPadrao;
    
    @OneToMany(mappedBy = "idoso")
    private List<Ocorrencia> ocorrencias;
    
    @Column(columnDefinition = "TEXT")
    private String observacoesGerais;
}
