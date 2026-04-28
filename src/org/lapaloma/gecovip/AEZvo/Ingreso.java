package org.lapaloma.gecovip.AEZvo;

import java.util.Date;

public class Ingreso {
	private int identificador;
	private double cantidad;
	private String observacion;
	private Date fechaIngreso;
	private Date fechaCreacion;
	private Date fechaModificacion;
	private Patrocinador patrocinador;
	private ProyectoInstitutoCurso proyectoCurso;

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

	public String getObservacion() {
		return observacion;
	}

	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}

	public Date getFechaIngreso() {
		return fechaIngreso;
	}

	public void setFechaIngreso(Date fechaIngreso) {
		this.fechaIngreso = fechaIngreso;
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

	public Patrocinador getPatrocinador() {
		return patrocinador;
	}

	public void setPatrocinador(Patrocinador patrocinador) {
		this.patrocinador = patrocinador;
	}

	public ProyectoInstitutoCurso getProyectoCurso() {
		return proyectoCurso;
	}

	public void setProyectoCurso(ProyectoInstitutoCurso proyectoCurso) {
		this.proyectoCurso = proyectoCurso;
	}

}
