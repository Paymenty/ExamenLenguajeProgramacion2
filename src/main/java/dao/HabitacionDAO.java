package dao;

import java.util.List;

import model.Habitacion;

public interface HabitacionDAO {
	
	public void create(Habitacion habitacion);
	public void update(Habitacion habitacion);
	public void deleted(Integer id);
	public Habitacion find(Integer id);
	public List<Habitacion> findAll();
}
