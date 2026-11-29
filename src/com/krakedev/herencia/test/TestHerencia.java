package com.krakedev.herencia.test;

import com.krakedev.herencia.Hija;

public class TestHerencia {

	public static void main(String[] args) {
		
		Hija hija = new Hija("Ana", 10,3);
		
		hija.setDefectos(3);
		hija.setVirtudes(5);

		hija.imprimir();
		
	}

}
