package edu.handong.csee.java.example.keyboard.characters;

public class ShapeBasics implements ShapeInterface {
// Instance variable to store the offset of the shape
	private int offset;
    // Default constructor to initialize the shape with an offset of 0
	public ShapeBasics() {
		offset = 0;
	}
   // Constructor to initialize the shape with a specified offset
	public ShapeBasics(int theOffset) {
		offset = theOffset;
	}

	@Override
	public void setOffset(int newOffset) {
		offset = newOffset;
	}
  // Method to get the current offset of the shape
	@Override
	public int getOffset() {
		return offset;
	}
// Method to draw the shape at a specified line number
	@Override
	public void drawAt(int lineNumber) {
		for (int count = 0; count < lineNumber; count++)
			System.out.println();
		drawHere();
	}

	@Override
	public void drawHere() {
		for (int count = 0; count < offset; count++)
			System.out.print(' ');
		System.out.println('*');
	}

}
