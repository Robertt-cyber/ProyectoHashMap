package Dominio;

public class Proveedores {
	
	private String nombre; // este sera la llave 
	private long celular;
	private String correo;
	private boolean estatus;
	public Proveedores(String nombre, long celular, String correo, boolean estatus) {
		this.nombre = nombre;
		this.celular = celular;
		this.correo = correo;
		this.estatus = estatus;
	}
	@Override
	public String toString() {
		return "proveedores [nombre=" + nombre + ", celular=" + celular + ", correo=" + correo + ", estatus=" + estatus
				+ "]/n";
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public long getCelular() {
		return celular;
	}
	public void setCelular(long celular) {
		this.celular = celular;
	}
	public String getCorreo() {
		return correo;
	}
	public void setCorreo(String correo) {
		this.correo = correo;
	}
	public boolean isEstatus() {
		return estatus;
	}
	public void setEstatus(boolean estatus) {
		this.estatus = estatus;
	}
	
	
}
