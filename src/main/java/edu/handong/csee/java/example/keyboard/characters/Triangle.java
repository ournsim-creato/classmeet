package edu.handong.csee.java.example.keyboard.characters;

public class Triangle extends ShapeBasics implements TriangleInterface {
    // Instance variable to store the base of the triangle
	private int base;
	
	public Triangle() {
		super();
		base = 0;
	}
	// Constructor to initialize the triangle with a specified offset and base
	public Triangle(int theOffset, int theBase) {
		super(theOffset);
		base = theBase;
	}

	@Override
	public void set(int newBase) {
		base = newBase;
	}
	
	 public void drawHere()
	 {
		 drawTop();
	     drawBase();
	 }
	 
	 private void drawBase()
	 {
		// Draws the base of the triangle, taking into account the offset.
	     skipSpaces(getOffset());
	     for (int count = 0; count < base; count++)
	          System.out.print('*');
	     System.out.println();
	 }
	 // Method to draw the top part of the triangle, calculating the appropriate spacing and number of asterisks for each line
	 private void drawTop() {
		// Draws the top part of the triangle, calculating the appropriate spacing and number of asterisks for each line.
		 int startOfLine = getOffset() + base / 2;
		 skipSpaces(startOfLine);
		 System.out.println('*');
		 
		 int lineCount = base / 2 - 1;
		 int insideWidth = 1;
		 
		 for(int count = 0; count < lineCount; count++) {
			 startOfLine--;
			 skipSpaces(startOfLine);
			 System.out.print('*');
			 skipSpaces(insideWidth);
			 System.out.println('*');
			 
			 insideWidth = insideWidth + 2;
		 }
	 }
// Writes the indicated number of spaces.
	private static void skipSpaces(int number) {
		for(int count = 0; count < number; count++) {
			System.out.print(' ');
		}
	}

	 
}
