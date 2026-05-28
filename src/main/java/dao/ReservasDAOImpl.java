package dao;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
import model.Reservas;

public class ReservasDAOImpl implements ReservasDAO{
	
	EntityManagerFactory fabric;
	EntityManager em;
	
	public ReservasDAOImpl() {
		fabric = Persistence.createEntityManagerFactory("ExamenLenguajeProgramacion2");
		em = fabric.createEntityManager();
	}

	@Override
	public void create(Reservas reserva) {
		em.getTransaction().begin();
		em.persist(reserva);
		em.getTransaction().commit();
	}

	@Override
	public void update(Reservas reserva) {
		em.getTransaction().begin();
		em.merge(reserva);
		em.getTransaction().commit();
	}

	@Override
	public void deleted(Integer id) {
		em.getTransaction().begin();
		em.remove(id);
		em.getTransaction().commit();
	}

	@Override
	public Reservas find(Integer id) {
		return em.find(Reservas.class, id);
	}

	@Override
	public List<Reservas> findAll() {
		Query query = em.createNamedQuery("Reservas.findAll");
		List<Reservas> list = null;
		
		try {
			list = query.getResultList();
		} catch (Exception e) {
			list = null;
		}
		
		return list;
	}

}
