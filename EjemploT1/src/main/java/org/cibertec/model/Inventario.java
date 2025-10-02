package org.cibertec.model;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

@Entity
@Table(name="inventario")
@Setter
@Getter
public class Inventario implements Serializable {
	
	private static final long serialVersionUID=1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="nro_inventario")
	private int nroInventario;
	
	@Column(columnDefinition="TiMESTAMP DEFAULT CURRENT_TIMESTAMP")
	private LocalDateTime fecha;
	
	@ManyToOne
	@JoinColumn(name="id_prod", nullable=false)
	private Producto producto;
	
	@NonNull
	//@Transient //no serializable 
	@Column(name="costo_ingreso")
	private double costoIngreso;
	
}
