package edu.handong.csee.java.example.keyboard.characters;

public class TreeDemonstrator {
// Constants to define the indentation and dimensions of the tree
	public final int INDENT = 5;
	public static final int TREE_TOP_WIDTH = 21;// must be odd
	public static final int TREE_BOTTOM_WIDTH = 4;
	public static final int TREE_BOTTOM_HEIGHT = 4;

	public static void main(String[] args) {
		// Create an instance of TreeDemonstrator and draw the tree with specified dimensions
		TreeDemonstrator demonstrator = new TreeDemonstrator();
		demonstrator.drawTree(TREE_TOP_WIDTH, TREE_BOTTOM_WIDTH,
				TREE_BOTTOM_HEIGHT);
	}
// Method to draw a tree with specified top width, bottom width, and bottom height
	public void drawTree(int topWidth, int bottomWidth, int bottomHeight)
	{
		// Print a message to encourage saving the redwoods before drawing the tree
		System.out.println(" Save the Redwoods!");
		TriangleInterface treeTop = new Triangle(INDENT, topWidth);
		drawTop(treeTop);
		RectangleInterface treeTrunk = new Rectangle(INDENT +
				(topWidth / 2) - (bottomWidth / 2),
				bottomHeight, bottomWidth);
		drawTrunk(treeTrunk);
	}
    // Method to draw the top of the tree using the TriangleInterface
	private void drawTop(TriangleInterface treeTop) {
		treeTop.drawAt(1);
	}
  // Method to draw the trunk of the tree using the RectangleInterface
	private void drawTrunk(RectangleInterface treeTrunk) {
		treeTrunk.drawHere(); // or treeTrunk.drawAt(0); }

	}
}