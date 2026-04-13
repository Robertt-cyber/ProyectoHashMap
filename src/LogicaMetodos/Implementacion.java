package LogicaMetodos;

import java.util.HashMap;

import Dominio.Proveedores;
import Interface.Metodos;

public class Implementacion implements Metodos{
	private HashMap<String, Proveedores> registros = new HashMap<String, Proveedores>();

	@Override
	public void guardar(Proveedores proveedore) {
		// TODO Auto-generated method stub
		registros.put(proveedore.getNombre(), proveedore);
	}

	@Override
	public void mostrar() {
		// TODO Auto-generated method stub
		if (registros.size() > 0)
		System.out.println(registros);
		else System.out.println("No hay registros");
		System.out.println(registros);
	}

	@Override
	public Proveedores buscar(String nombre) {
		// TODO Auto-generated method stub
		return registros.get(nombre);
	}

	@Override
	public void edita(Proveedores proveedor) {
		// TODO Auto-generated method stub
		registros.put(proveedor.getNombre(), proveedor);
	}

	@Override
	public void eliminar(String nombre) {
		// TODO Auto-generated method stub
		registros.remove(nombre);
	}

}
