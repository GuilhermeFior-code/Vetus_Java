package br.com.vetus.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "medicamentos")
public class Medicamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nome;
    private String dosagem;
    private LocalTime horarioPrescrito;
    
    @Column(columnDefinition = "TEXT")
    private String observacoes;
    
    @ManyToOne
    @JoinColumn(name = "idoso_id")
    private Idoso idoso;
    
    @OneToMany(mappedBy = "medicamento")
    private List<AdministracaoMedicamento> historicoAdministracao;
}
