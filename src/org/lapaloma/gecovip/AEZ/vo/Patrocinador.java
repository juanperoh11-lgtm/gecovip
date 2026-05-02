package org.lapaloma.gecovip.AEZ.vo;

public class Patrocinador {

	private int identificador;
	private String nombre;
	private byte[] imgLogo;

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
	 * @return the nombre
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * @param nombre the nombre to set
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	/**
	 * @return the imgLogo
	 */
	public byte[] getImgLogo() {
		return imgLogo;
	}

	/**
	 * @param imgLogo the imgLogo to set
	 */
	public void setImgLogo(byte[] imgLogo) {
		this.imgLogo = imgLogo;
	}

}
