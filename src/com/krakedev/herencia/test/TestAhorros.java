package com.krakedev.herencia.test;

import com.krakedev.herencia.Hija;
import com.krakedev.herencia.Hijo;
import com.krakedev.herencia.Padre;

public class TestAhorros {

	public static void main(String[] args) {
		
		double monto = 100.0;
		
		Padre padre = new Padre("Carlos",2, 10);
		padre.ahorrar(monto);
		System.out.println("Padre -> " + padre);
		
		Hija hija = new Hija("Ana", 8, 5);
		hija.ahorrar(monto);
		System.out.println("Hija  -> " + hija);
		
		Hijo hijo = new Hijo("Mateo", 9, 5, 9);
		hijo.ahorrar(monto);
		System.out.println("Hijo  -> " + hijo);
		
		

	}

}
