package edu.handong.csee.java.example;

public class Circle implements Measurable {
	private double myRadius;
	// Constructor to initialize the radius of the circle
	public Circle(double radius) {
		myRadius = radius;
	}
	// Method to calculate the perimeter (circumference) of the circle
	public double getPerimeter() {
		return 2 * Math.PI * myRadius;
	}
	// Method to calculate the circumference of the circle, which is the same as the perimeter
	public double getCircumference() {
		return getPerimeter();
	}
	// Method to calculate the area of the circle
	public double getArea() {
		return Math.PI * myRadius * myRadius;
	}
}

