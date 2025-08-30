package models;

import interfaces.Shape;

public class Triangle implements Shape {
	private final double base;
	private final double height;
	
	public Triangle(double base, double height) {
		this.base = base;
		this.height = height;
	}
	
	public double getBase() { 
		return this.base;
	}
	
	public double getHeight() {
		return this.height;
	}
	
	public double getArea() {
		return getBase() * getHeight()/2;
	}
}
