package com.gestion_eventos.gestion_ventos_registro_asistentes.entities;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "pagos")
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPago;

    @OneToOne
    @JoinColumn(name = "id_inscripcion", nullable = false)
    private Inscripcion inscripcion;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal monto;

    @Column(length = 3)
    private String moneda = "MXN";

    // PENDIENTE, COMPLETADO, FALLIDO, REEMBOLSADO
    @Column(name = "estado_pago", nullable = false)
    private String estadoPago;

    @Column(name = "metodo_pago")
    private String metodoPago; // Tarjeta, Transferencia, etc.

    @Column(name = "id_transaccion_externa", unique = true)
    private String idTransaccionExterna;

    @Column(name = "referencia_pago")
    private String referenciaInterna;

    @CreationTimestamp
    @Column(name = "fecha_pago", updatable = false)
    private LocalDateTime fechaPago;

    @UpdateTimestamp
    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;

    // Getters y Setters
}
