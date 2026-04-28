package org.lapaloma.gecovip.AEZ;

import java.util.Date;

import org.lapaloma.gecovip.AEZvo.T_Curso_Academico;
import org.lapaloma.gecovip.AEZvo.T_Proyecto;

public class Main {

	public static void main(String[] args) {

		System.out.println("Iniciando sistema GECO-VIP...");
		System.out.println("IES Virgen de la Paloma - Entornos de Desarrollo\n");

		T_Proyecto miProyecto = new T_Proyecto();
		miProyecto.setIdentificador(1);
		miProyecto.setNombe("Proyecto Hiperbaric");
		miProyecto.setDescripción("Gestión de transporte y mantenimiento");
		miProyecto.setUrl("http://url-del-logo.com");

		T_Curso_Academico curso2425 = new T_Curso_Academico();
		curso2425.setCódigo("2024/2025");
		curso2425.setNombre("Ciclo Formativo Grado Superior");
		curso2425.setFechaInicio(new Date());

		System.out.println("Proyecto cargado correctamente: " + miProyecto.getNombe());
		System.out.println("Curso asignado: " + curso2425.getCódigo());

		System.out.println("\nEstructura de persistencia lista para subir a GitHub (repo: gecovip).");
	}

}
