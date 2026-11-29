package com.krakedev.herencia.test;

import java.util.ArrayList;

import com.krakedev.herencia.Hija;

public class TestArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<Hija> listaDeHijas = new ArrayList<>();

		Hija hija1 = new Hija("Carla", 1,3);
		
		hija1.setDefectos(3);
		hija1.setVirtudes(6);
		
		listaDeHijas.add(hija1);
		
		Hija hija2 = new Hija("Ana", 2,2);
		
		hija2.setDefectos(2);
		hija2.setVirtudes(9);
		
		listaDeHijas.add(hija2);
		
		Hija hija3 = new Hija("Camila", 7,7);
		
		hija3.setDefectos(2);
		hija3.setVirtudes(9);
		
		listaDeHijas.add(hija3);
		
		System.out.println(listaDeHijas);
		
		
		
		

	}

}
