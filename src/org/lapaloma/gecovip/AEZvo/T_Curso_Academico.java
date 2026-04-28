package org.lapaloma.gecovip.AEZvo;

import java.util.Date;

public class T_Curso_Academico {
	private String código;
	private Date fechaInicio;
    private Date fechaFin;
    private String nombre;
    
	public String getCódigo() {
		return código;
	}
	public void setCódigo(String string) {
		this.código = string;
	}
	public Date getFechaInicio() {
		return fechaInicio;
	}
	public void setFechaInicio(Date fechaInicio) {
		this.fechaInicio = fechaInicio;
	}
	public Date getFechaFin() {
		return fechaFin;
	}
	public void setFechaFin(Date fechaFin) {
		this.fechaFin = fechaFin;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
    
    
    
}
