package org.lapaloma.gecovip.AEZ.vo;

import java.util.Date;

public class T_Gasto {
	
	private int identificador;
	private int cantidad;
	private double precioUnidad;
	private Date fechaGasto;
	private Date fechaCreacion;
	private Date fechaModificacion;
	private Concepto concepto;
	private ProyectoCursoAcademico proyectoCursoAcademico;
	public int getIdentificador() {
		return identificador;
	}
	public void setIdentificador(int identificador) {
		this.identificador = identificador;
	}
	public int getCantidad() {
		return cantidad;
	}
	public void setCantidad(int cantidad) {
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
	public ProyectoCursoAcademico getProyectoCursoAcademico() {
		return proyectoCursoAcademico;
	}
	public void setProyectoCursoAcademico(ProyectoCursoAcademico proyectoCursoAcademico) {
		this.proyectoCursoAcademico = proyectoCursoAcademico;
	}
	
	
	
}
