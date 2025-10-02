package org.cibertec.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;

@Entity
@Table(name = "categoria")
@Data
@NoArgsConstructor
@Setter
@Getter
public class Categoria implements Serializable {
	private static final long serialVersionUID=1L;
	
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id_cate")
	private int idCate;
	
	@NonNull
	@Column(nullable=false,length=100)
	private String descripcion;
	
	
	@Enumerated(EnumType.STRING)
	@Column(nullable=false,length=20, name="frecuencia_compra")
	private FrecuenciaCompra frecuenciaCompra;
	

}
