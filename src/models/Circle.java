package models;

import interfaces.Shape;

public class Circle implements Shape {
	private final double radius;
	
	public Circle(double radius) {
	this.radius = radius;
	}
	
	public double getRadius() { 
		return this.radius;
	}
	
	public double getArea() {
		return Math.PI * getRadius() * getRadius();
	}
}


