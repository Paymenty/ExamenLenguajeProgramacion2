package dao;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
import model.Habitacion;

public class HabitacionDAOImpl implements HabitacionDAO{
	
	EntityManagerFactory fabric;
	EntityManager em;
	
	public HabitacionDAOImpl() {
		fabric = Persistence.createEntityManagerFactory("ExamenLenguajeProgramacion2");
		em = fabric.createEntityManager();
	}

	@Override
	public void create(Habitacion habitacion) {
		em.getTransaction().begin();
		em.persist(habitacion);
		em.getTransaction().commit();
	}

	@Override
	public void update(Habitacion habitacion) {
		em.getTransaction().begin();
		em.merge(habitacion);
		em.getTransaction().commit();
	}

	@Override
	public void deleted(Integer id) {
		em.getTransaction().begin();
		em.remove(id);
		em.getTransaction().commit();
	}

	@Override
	public Habitacion find(Integer id) {
		return em.find(Habitacion.class, id);
	}

	@Override
	public List<Habitacion> findAll() {
		Query query = em.createNamedQuery("Habitacion.findAll");
		List<Habitacion> list = null;
		
		try {
			list = query.getResultList();
		} catch (Exception e) {
			list = null;
		}
		
		return list;
	}

}
