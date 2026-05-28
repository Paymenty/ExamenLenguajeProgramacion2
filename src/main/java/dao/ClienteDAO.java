package dao;

import java.util.List;

import model.Cliente;

public interface ClienteDAO {
	
	public void create(Cliente cliente);
	public void update(Cliente cliente);
	public void deleted(Integer id);
	public Cliente find(Integer id);
	public List<Cliente> findAll();
}
