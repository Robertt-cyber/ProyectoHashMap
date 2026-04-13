package Interface;

import Dominio.Proveedores;

public interface Metodos {
	
	public void guardar(Proveedores proveedore);
	
	public void mostrar();
	
	public Proveedores buscar(String nombre);
	
	public void edita(Proveedores proveedor);
	
	public void eliminar(String nombre);
	
}
