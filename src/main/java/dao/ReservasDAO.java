package dao;

import java.util.List;

import model.Reservas;

public interface ReservasDAO {
	
	public void create(Reservas reservas);
	public void update(Reservas reservas);
	public void deleted(Integer id);
	public Reservas find(Integer id);
	public List<Reservas> findAll();
}
