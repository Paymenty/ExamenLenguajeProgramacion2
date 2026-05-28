package dao;

import java.util.List;

import model.Pago;

public interface PagoDAO {
	
	public void create(Pago pago);
	public void update(Pago pago);
	public void deleted(Integer id);
	public Pago find(Integer id);
	public List<Pago> findAll();
}
