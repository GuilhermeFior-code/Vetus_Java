package br.com.vetus.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "administracoes_medicamentos")
public class AdministracaoMedicamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "medicamento_id")
    private Medicamento medicamento;
    
    private LocalDate data;
    private LocalTime horarioReal;
    
    @Enumerated(EnumType.STRING)
    private StatusMedicamento status;
    
    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario responsavel;
}
