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
@Table(name = "atividades")
public class Atividade {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String descricao;
    private LocalTime horario;
    
    @ManyToOne
    @JoinColumn(name = "idoso_id")
    private Idoso idoso;
    
    private boolean realizada;
    private LocalDate dataReferencia;
}
