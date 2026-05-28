package test;

import dao.ClienteDAO;
import dao.ClienteDAOImpl;
import model.Cliente;

public class Test01 {

	public static void main(String[] args) {
		
		ClienteDAO dao = new ClienteDAOImpl();
		Cliente cliente = new Cliente();
		
		cliente.setNombres("Josue");
		cliente.setApellidos("Carrion");
		cliente.setDni(72522919);
		cliente.setTelefono(922755568);
		cliente.setCorreo("example@correo.com");
		
		dao.create(cliente);
		
	}

}
