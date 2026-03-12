package edu.handong.csee.java.example;

public class Rectangle implements Measurable {
	private double myWidth;
	private double myHeight;
	// Constructor to initialize the width and height of the rectangle
	public Rectangle(double width, double height) {
		myWidth = width;
		myHeight = height;
	}
	// Method to calculate the perimeter of the rectangle
	public double getPerimeter() {
		return 2 * (myWidth + myHeight);
	}
	// Method to calculate the area of the rectangle
	public double getArea() {
		return myWidth * myHeight;
	}
} 
