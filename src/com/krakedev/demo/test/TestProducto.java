package com.krakedev.demo.test;

import com.krakedev.demo.Producto;

public class TestProducto {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String descripcion="Modelo: G15, Procesador: Intel i7, RAM: 32GB";
		double peso=7.5;	
		Producto p=new Producto(1,"Laptop DELL");
		
		p.setDescripcion(descripcion);
		p.setPeso(peso);
		
		System.out.println("Descripcion del producto:\n");
		System.out.println("- Codigo: "+p.getCodigo());
		System.out.println("- Nombre: "+p.getNombre());
		System.out.println("- Descripcion: "+p.getDescripcion());
		System.out.println("- Peso (kg): "+p.getPeso());

	}

}
