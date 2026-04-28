package org.lapaloma.gecovip.AEZvo;

import java.util.Date;

public class T_Gasto {
	private int id_gasto;

	private int identificador;
	private double cantidad;
	private double precioUnidad;
	private Date fechaGasto;
	private Date fechaCreacion;
	private Date fechaModificacion;
	private Concepto concepto;
	private ProyectoInstitutoCurso proyectoCurso;

	public int getId_gasto() {
		return id_gasto;
	}

	public void setId_gasto(int id_gasto) {
		this.id_gasto = id_gasto;
	}

	public int getIdentificador() {
		return identificador;
	}

	public void setIdentificador(int identificador) {
		this.identificador = identificador;
	}

	public double getCantidad() {
		return cantidad;
	}

	public void setCantidad(double cantidad) {
		this.cantidad = cantidad;
	}

	public double getPrecioUnidad() {
		return precioUnidad;
	}

	public void setPrecioUnidad(double precioUnidad) {
		this.precioUnidad = precioUnidad;
	}

	public Date getFechaGasto() {
		return fechaGasto;
	}

	public void setFechaGasto(Date fechaGasto) {
		this.fechaGasto = fechaGasto;
	}

	public Date getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public Date getFechaModificacion() {
		return fechaModificacion;
	}

	public void setFechaModificacion(Date fechaModificacion) {
		this.fechaModificacion = fechaModificacion;
	}

	public Concepto getConcepto() {
		return concepto;
	}

	public void setConcepto(Concepto concepto) {
		this.concepto = concepto;
	}

	public ProyectoInstitutoCurso getProyectoCurso() {
		return proyectoCurso;
	}

	public void setProyectoCurso(ProyectoInstitutoCurso proyectoCurso) {
		this.proyectoCurso = proyectoCurso;
	}

}
