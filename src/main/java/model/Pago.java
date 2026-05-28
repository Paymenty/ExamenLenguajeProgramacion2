package model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

@Entity
@Table(name="Pago")
@NamedQuery(name="Pago.findAll", query="Select p from Pago p")
public class Pago {
	
	@Id
	@Column(name="idPago")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idPago;
	
    @ManyToOne
    @JoinColumn(name="idReserva", referencedColumnName="idReserva")
	private Reservas reserva;
	
	@Column(name="monto")
	private double monto;
	
	@Column(name="metodo")
	private String metodo;
	
	@Column(name="fecha_pago")
	private LocalDate fecha_pago;
	

	public Pago() {
		
	}


	public int getIdPago() {
		return idPago;
	}


	public void setIdPago(int idPago) {
		this.idPago = idPago;
	}


	public Reservas getReserva() {
		return reserva;
	}


	public void setReserva(Reservas reserva) {
		this.reserva = reserva;
	}


	public double getMonto() {
		return monto;
	}


	public void setMonto(double monto) {
		this.monto = monto;
	}


	public String getMetodo() {
		return metodo;
	}


	public void setMetodo(String metodo) {
		this.metodo = metodo;
	}


	public LocalDate getFecha_pago() {
		return fecha_pago;
	}


	public void setFecha_pago(LocalDate fecha_pago) {
		this.fecha_pago = fecha_pago;
	}

}
