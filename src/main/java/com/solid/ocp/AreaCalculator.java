package com.solid.ocp;

/**
 * Utility class for area calculations that works with any Shape.
 * Demonstrates OCP - open for extension, closed for modification.
 */
public final class AreaCalculator {

	private AreaCalculator() {
		// prevent instantiation
	}

	public static double calculateTotalArea(Shape[] shapes) {
		double totalArea = 0;
		for (Shape shape : shapes) {
			totalArea += shape.calculateArea();
		}
		return totalArea;
	}

}

