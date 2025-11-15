package br.com.opala.EstudeX.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "TBL_SERIE")
public class Serie
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idSerie")
    private Integer id;
    @Column(name = "inicio")
    private String inicio;
    @Column(name = "ano")
    private String ano;
    @Column(name = "turno")
    private String turno;
}
