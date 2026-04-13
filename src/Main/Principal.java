package Main;

import java.util.Scanner;

import Dominio.Proveedores;
import LogicaMetodos.Implementacion;

public class Principal {

	@SuppressWarnings("resource")
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner lectura = null;
		
		String nombre; // este sera la llave 
		long celular;
		String correo;
		boolean estatus;
		int menuPrin;
		Proveedores proveedor;
		
		Implementacion imp = new Implementacion();
		
		do {
			System.out.println("BIENVENIDO A SISTEMA");
			System.out.println("1---GUARDAR");
			System.out.println("2---MOSTRAR");
			System.out.println("3---BUSCAR");
			System.out.println("4---EDITAR EL CORREO");
			System.out.println("5---ELIMINAR");
			System.out.println("BIENVENIDO A SISTEMA");
			
			lectura = new Scanner(System.in);
			menuPrin  = lectura.nextInt();
			
			switch (menuPrin) {
			case 1:
				try {
					System.out.println("Ingrese el nombre");
					lectura = new Scanner(System.in);
					nombre = lectura.nextLine();
					
					System.out.println("Ingrese el numero de celular");
					lectura = new Scanner(System.in);
					celular = lectura.nextInt();
					
					System.out.println("Ingrese el correo");
					lectura = new Scanner(System.in);
					correo = lectura.nextLine();
					
					System.out.println("Ingresa el estatus");
					lectura = new Scanner(System.in);
					estatus = lectura.nextBoolean();
					
					//Crear el objeto
					proveedor = new Proveedores(nombre, celular, correo, estatus);
					
					//Agregar al HashMap
					imp.guardar(proveedor);;
					System.out.println("Se guardo");
					
				} catch (Exception e) {
					// TODO: handle exception
					System.out.println("Error al guardar");
				}
				break;

			case 2:
				imp.mostrar();
				break;
			case 3:
				System.out.println("Ingresa el nombre del proveedor");
				lectura = new Scanner(System.in);
				nombre = lectura.nextLine();
				
				//Busqueda
				proveedor = imp.buscar(nombre);
				if (proveedor != null)
					System.out.println(proveedor);
				else 
					System.out.println("No existe ese registro");
				break;
			case 4:
				System.out.println("Ingresa el nombre del proveedor");
				lectura = new Scanner(System.in);
				nombre = lectura.nextLine();
				
				//Busqueda
				proveedor = imp.buscar(nombre);
				
				if (proveedor != null) {
					System.out.println("Se encontro elproveedor"+proveedor.getNombre());
				
				//Proceso para editar
				System.out.println("Ingrese el nuevo correo");
				lectura = new Scanner(System.in);
				correo = lectura.nextLine();
				
				//Acutualizar elobjeto
				proveedor.setCorreo(correo);
				
				//Actualizar el objeto en el HashMap
				imp.edita(proveedor);
				
			}else 
					System.out.println("No existe ese registro");
				break;
			case 5:
				System.out.println("Se encontro el proveedor paraedor");
				lectura = new Scanner(System.in);
				nombre = lectura.nextLine();
				
				//Eliminar
				imp.eliminar(nombre);
				System.out.println("Se elimino");
				break;
			case 6:
				break;
			}
		} while (menuPrin < 6);
	}

}
