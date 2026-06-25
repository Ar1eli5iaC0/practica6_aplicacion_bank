package model;

import libreria_generica.generic;

public class user {
	generic<String,String> gen;

	public user(String usuario, String pdw) {
		super();
		this.gen= new generic(usuario,pdw);
	}

	public String getUsuario() {
		return gen.getAttribute1();
	}

	public void setUsuario(String usuario) {
		gen.setAttribute1(usuario);
	}

	public String getPdw() {
		return gen.getAttribute3();
	}

	public void setPdw(String pdw) {
		gen.setAttribute3(pdw);
	
	}
}
