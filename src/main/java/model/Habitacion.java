package model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="Habitacion")
@NamedQuery(name="Habitacion.findAll", query="Select h from Habitacion h")
public class Habitacion {
	
	@Id
	@Column(name="idHabitacion")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idHabitacion;
	
	@Column(name="numeroHabitacion")
	private int numeroHabitacion;
	
	@Column(name="tipo")
	private String tipo;
	
	@Column(name="capacidad")
	private int capacidad;
	
	@Column(name="precio")
	private double precio;
	
    @OneToMany(mappedBy="habitacion", cascade=CascadeType.ALL)
    private List<Reservas> reservas;

	public Habitacion() {

	}

	public int getIdHabitacion() {
		return idHabitacion;
	}

	public void setIdHabitacion(int idHabitacion) {
		this.idHabitacion = idHabitacion;
	}

	public int getNumeroHabitacion() {
		return numeroHabitacion;
	}

	public void setNumeroHabitacion(int numeroHabitacion) {
		this.numeroHabitacion = numeroHabitacion;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public int getCapacidad() {
		return capacidad;
	}

	public void setCapacidad(int capacidad) {
		this.capacidad = capacidad;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}
	
}
