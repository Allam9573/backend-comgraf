package com.comgraf.backend.models.entities;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "tbl_ordenes")
@Data
public class Orden {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_orden")
    private int idOrden;
    @Column(nullable = false)
    private String cliente;
    @Column(nullable = false)
    private String tipoTalonario;
    @Column(name = "cantidad_talonarios", nullable = false)
    private int cantidadTalonarios;
    @Column(nullable = false)
    private String tamanio;
    @Column(nullable = false)
    private String material;
    @Column(nullable = false)
    private String cantidadCopias;
    @Column(name = "fecha_orden", nullable = false)
    private LocalDate fechaOrden;
    @Column(name = "fecha_entrega", nullable = false)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaEntrega;
    @Column(name = "estado_solicitud", nullable = false)
    private String estadoSolicitud;

    @PrePersist
    public void prePersist() {
        this.fechaOrden = LocalDate.now();
    }

}
