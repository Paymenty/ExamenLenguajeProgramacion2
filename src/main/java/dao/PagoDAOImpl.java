package dao;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
import model.Pago;

public class PagoDAOImpl implements PagoDAO{
	
	EntityManagerFactory fabric;
	EntityManager em;
	
	public PagoDAOImpl() {
		fabric = Persistence.createEntityManagerFactory("ExamenLenguajeProgramacion2");
		em = fabric.createEntityManager();
	}

	@Override
	public void create(Pago pago) {
		em.getTransaction().begin();
		em.persist(pago);
		em.getTransaction().commit();
	}

	@Override
	public void update(Pago pago) {
		em.getTransaction().begin();
		em.merge(pago);
		em.getTransaction().commit();
	}

	@Override
	public void deleted(Integer id) {
		em.getTransaction().begin();
		em.remove(id);
		em.getTransaction().commit();
	}

	@Override
	public Pago find(Integer id) {
		return em.find(Pago.class, id);
	}

	@Override
	public List<Pago> findAll() {
		Query query = em.createNamedQuery("Pago.findAll");
		List<Pago> list = null;
		
		try {
			list = query.getResultList();
		} catch (Exception e) {
			list = null;
		}
		
		return list;
	}


}
