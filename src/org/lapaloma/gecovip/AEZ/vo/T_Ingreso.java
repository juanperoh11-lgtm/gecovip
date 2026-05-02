package org.lapaloma.gecovip.AEZ.vo;

import java.util.Date;

public class T_Ingreso {

	private int identificador;
	private int cantidad;
	private String observacion;
	private Date fechaIngreso;
	private Date fechaCreacion;
	private Date fechaModificacion;
	private Patrocinador patrocinador;
	private ProyectoCursoAcademico proyectoInstitutoCurso;
	/**
	 * @return the identificador
	 */
	public int getIdentificador() {
		return identificador;
	}
	/**
	 * @param identificador the identificador to set
	 */
	public void setIdentificador(int identificador) {
		this.identificador = identificador;
	}
	/**
	 * @return the cantidad
	 */
	public int getCantidad() {
		return cantidad;
	}
	/**
	 * @param cantidad the cantidad to set
	 */
	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}
	/**
	 * @return the observacion
	 */
	public String getObservacion() {
		return observacion;
	}
	/**
	 * @param observacion the observacion to set
	 */
	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}
	/**
	 * @return the fechaIngreso
	 */
	public Date getFechaIngreso() {
		return fechaIngreso;
	}
	/**
	 * @param fechaIngreso the fechaIngreso to set
	 */
	public void setFechaIngreso(Date fechaIngreso) {
		this.fechaIngreso = fechaIngreso;
	}
	/**
	 * @return the fechaCreacion
	 */
	public Date getFechaCreacion() {
		return fechaCreacion;
	}
	/**
	 * @param fechaCreacion the fechaCreacion to set
	 */
	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}
	/**
	 * @return the fechaModificacion
	 */
	public Date getFechaModificacion() {
		return fechaModificacion;
	}
	/**
	 * @param fechaModificacion the fechaModificacion to set
	 */
	public void setFechaModificacion(Date fechaModificacion) {
		this.fechaModificacion = fechaModificacion;
	}
	/**
	 * @return the patrocinador
	 */
	public Patrocinador getPatrocinador() {
		return patrocinador;
	}
	/**
	 * @param patrocinador the patrocinador to set
	 */
	public void setPatrocinador(Patrocinador patrocinador) {
		this.patrocinador = patrocinador;
	}
	/**
	 * @return the proyectoInstitutoCurso
	 */
	public ProyectoCursoAcademico getProyectoInstitutoCurso() {
		return proyectoInstitutoCurso;
	}
	/**
	 * @param proyectoInstitutoCurso the proyectoInstitutoCurso to set
	 */
	public void setProyectoInstitutoCurso(ProyectoCursoAcademico proyectoInstitutoCurso) {
		this.proyectoInstitutoCurso = proyectoInstitutoCurso;
	}
	
	
	
	
}
