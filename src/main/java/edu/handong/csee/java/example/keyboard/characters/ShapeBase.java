package edu.handong.csee.java.example.keyboard.characters;

public abstract class ShapeBase implements ShapeInterface {

	private int offset;
   // Default constructor to initialize the shape with an offset of 0
	public ShapeBase() {
		offset = 0;
	}
    // Constructor to initialize the shape with a specified offset
	public ShapeBase(int theOffset) {
		offset = theOffset;
	}

	@Override
	public void setOffset(int newOffset) {
		offset = newOffset;
	}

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
	public abstract void drawHere();

}
