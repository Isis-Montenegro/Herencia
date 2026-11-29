package com.krakedev.herencia;

public class Hija extends Padre{
	
	public Hija(String nombre, int virtudes, int defectos) {
		super(nombre, virtudes, defectos);
	}
	
	public void escucharEminen() { 
		
		System.out.println("Escuchando lo mejor");
		
	}
	
	@Override
	public String toString() {
	    return super.toString();
	}

	//@Override
	//public String toString() {
		//return "Defectos: " + getDefectos() + " Virtudes: " + getVirtudes();
	 //}
	
	
	
}