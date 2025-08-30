package models;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Test;

import controllers.AreaCalculator;
import interfaces.Shape;

class TriangleTest {

	@Test
	void test() {
		Shape[] shapes= new Shape[1];
		AreaCalculator calculadora= new AreaCalculator();
		shapes[0]=new Triangle(5,4);
		assertEquals(10,calculadora.sum(shapes));
	}

}
