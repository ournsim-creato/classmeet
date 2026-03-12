package edu.handong.csee.java.example.keyboard.characters;

public class Rectangle extends ShapeBasics implements RectangleInterface {
    // Instance variables to store the height and width of the rectangle
	private int height;
	private int width;
    // Default constructor to initialize the rectangle with default values
	public Rectangle() {
		super();
		height = 0;
		width = 0;
	}
// Constructor to initialize the rectangle with specified offset, height, and width
	public Rectangle(int theOffset, int theHeight, int theWidth) {
		super(theOffset);
		height = theHeight;
		width = theWidth;
	}

	@Override
	public void set(int newHeight, int newWidth) {
		height = newHeight;
		width = newWidth;
	}

	private void drawHorizontalLine()
	{
		// Draws a horizontal line of the rectangle, taking into account the offset.
		skipSpaces(getOffset());
		for (int count = 0; count < width; count++)
			System.out.print('-');
		System.out.println();
	}
	
	private void drawSides() {
		for (int count = 0; count < (height - 2); count++)
			drawOneLineOfSides();
	}
	
	 public void drawHere()
	 {
	     drawHorizontalLine();
	     drawSides();
	     drawHorizontalLine();
	 }
	
	private void drawOneLineOfSides() {
		skipSpaces(getOffset());
		System.out.print('|');
		skipSpaces(width - 2);
		System.out.println('|');
	}
	
	//Writes the indicated number of spaces.
	private static void skipSpaces(int number)
	{
		for (int count = 0; count < number; count++)
			System.out.print(' ');
	}
}
