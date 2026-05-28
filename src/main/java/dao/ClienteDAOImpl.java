package dao;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
import model.Cliente;

public class ClienteDAOImpl implements ClienteDAO {
	
	EntityManagerFactory fabric;
	EntityManager em;
	
	public ClienteDAOImpl() {
		fabric = Persistence.createEntityManagerFactory("ExamenLenguajeProgramacion2");
		em = fabric.createEntityManager();
	}

	@Override
	public void create(Cliente cliente) {
		em.getTransaction().begin();
		em.persist(cliente);
		em.getTransaction().commit();
	}

	@Override
	public void update(Cliente cliente) {
		em.getTransaction().begin();
		em.merge(cliente);
		em.getTransaction().commit();
	}

	@Override
	public void deleted(Integer id) {
		em.getTransaction().begin();
		em.remove(id);
		em.getTransaction().commit();
	}

	@Override
	public Cliente find(Integer id) {
		return em.find(Cliente.class, id);
	}

	@Override
	public List<Cliente> findAll() {
		Query query = em.createNamedQuery("Cliente.findAll");
		List<Cliente> list = null;
		
		try {
			list = query.getResultList();
		} catch (Exception e) {
			list = null;
		}
		
		return list;
	}

}
