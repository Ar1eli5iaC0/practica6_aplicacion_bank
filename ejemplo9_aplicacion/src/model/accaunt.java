package model;

import java.time.LocalDate;

import libreria_generica.generic;

public class accaunt {
	generic<Integer,Double> gen1;
	generic<LocalDate,?> gen2;
	public accaunt(int cuenta, double saldo, int movimiento, double monto, LocalDate fecha) {
		super();
		this.gen1= new generic(cuenta,movimiento,saldo,monto);
		this.gen2=new generic(fecha);
	}
	public int getCuenta() {
		return gen1.getAttribute1();
	}
	public double getSaldo() {
		return gen1.getAttribute3();
	}
	public int getMovimiento() {
		return gen1.getAttribute2();
	}
	public double getMonto() {
		return gen1.getAttribute4();
	}
	public LocalDate getFecha() {
		return gen2.getAttribute1();
	}
	public void setCuenta(int cuenta) {
		gen1.setAttribute1(Integer.valueOf(cuenta));
	}
	public void setSaldo(double saldo) {
		gen1.setAttribute3(Double.valueOf(saldo));
	}
	public void setMovimiento(int movimiento) {
		gen1.setAttribute2(Integer.valueOf(movimiento));
	}
	public void setMonto(double monto) {
		gen1.setAttribute4(Double.valueOf(monto));
	}
	public void setFecha(LocalDate fecha) {
		gen2.setAttribute1(fecha);
	}
	public String toString() {
		return String.valueOf(getCuenta())+";"
				+String.valueOf(getSaldo())+";"
				+String.valueOf(getMovimiento())+";"
				+String.valueOf(getMonto())+";"
				+String.valueOf(getFecha());
	}
	

}
