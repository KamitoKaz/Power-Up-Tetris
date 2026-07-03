package FinalProject;

import java.awt.Graphics2D;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class Block extends JPanel{
	
	//Instantiate needed variable type
	public int x, y;
	public static final int size = 30;
	public Image image;
	ImageIcon gImage = new ImageIcon(getClass().getResource("/fgold.gif"));
	Image image2 = gImage.getImage();//Transform ImageIcon to image
	
	public Block(Image image) { //Get block image
		this.image = image;
	}
	
	//Draw placed block
	public void draw(Graphics2D g2) {
		if (GameManager.goldRush == false) { //If not gold rush display normal
			g2.drawImage(image, x, y, Block.size, Block.size, this);
		} else {
			g2.drawImage(image2, x, y, Block.size, Block.size, this); //Become golden block
		}
	}
}

class Shapes extends JPanel {
	
	//Set array for the blocks
	public Block b[] = new Block[4];
	public Block tempB[] = new Block[4];
	
	//Instantiate needed variable type
	boolean leftCollision, rightCollision, bottomCollision;
	public boolean onGame= true;
	public boolean holdPiece = false;
	public boolean delayPlacedBlock;
	int deleyPlacedBlockTimer = 0;
	private int autoDropCounter = 0;
	public int direction = 1;
	public boolean skipDeley;
	
	//Assigning values to array
	public void create(Image image) {
		b[0] = new Block(image);
		b[1] = new Block(image);
		b[2] = new Block(image);
		b[3] = new Block(image);
		tempB[0] = new Block(image);
		tempB[1] = new Block(image);
		tempB[2] = new Block(image);
		tempB[3] = new Block(image);
	}
	
	public void setXY(int x, int y) {} //Placing of piece
	public void refreshXY(int direction) { //Check position before moving to another
		
		//Check rotation collision
		checkRotation();
		
		//If no collision then change to assigned location
		if (leftCollision == false && rightCollision == false && bottomCollision == false) {
			this.direction = direction;
			b[0].x = tempB[0].x;
			b[0].y = tempB[0].y;
			b[1].x = tempB[1].x;
			b[1].y = tempB[1].y;
			b[2].x = tempB[2].x;
			b[2].y = tempB[2].y;
			b[3].x = tempB[3].x;
			b[3].y = tempB[3].y;
		}
	}
	//Methods for rotation
	public void getDirection1() {}
	public void getDirection2() {}
	public void getDirection3() {}
	public void getDirection4() {}
	
	//Check collision on borders
	public void checkPosition() {
		
		leftCollision = false;
		rightCollision = false;
		bottomCollision = false;
		
		//Check collision for placed blocks
		placedBlockCollision();
		
		//Array only indicates point position not whole block
		
		//leftCollision
		for (int i = 0; i < b.length; i++) { //Check all blocks in the piece
			if (b[i].x == GameManager.left_x) { //Check block array if it is equal to left side
				leftCollision = true; //Return left collision true
			}
		}
		//rightCollision
		for (int i = 0; i < b.length; i++ ) { //Check all blocks in the piece
			if (b[i].x + Block.size == GameManager.right_x) { //Add block size because it starts at left
				rightCollision = true; //Return true
			}
		}
		//bottomCollision
		for (int i = 0; i < b.length; i++) { //Check all blocks in the piece
			if (b[i].y + Block.size == GameManager.bottom_y) { //Add block size because it starts at top
				bottomCollision = true; //Return true
			}
		}
	}
	
	//Check rotation collision on border
	public void checkRotation() {
		leftCollision = false;
		rightCollision = false;
		bottomCollision = false;
		
		//Check rotation collision in placed blocks
		placedBlockCollision();
		
		//This only calculates position by passing to temporary array
		
		//leftCollision
		for (int i = 0; i < b.length; i++) { //Check each blocks
			if (tempB[i].x < GameManager.left_x) { //If blocks are going outside the board
				leftCollision = true; //return true
			}
		}
		//rightCollision
		for (int i = 0; i < b.length; i++ ) {
			if (tempB[i].x + Block.size > GameManager.right_x) { //If blocks are going outside the board
				rightCollision = true; //return true
			}
		}
		//bottomCollision
		for (int i = 0; i < b.length; i++) {
			if (tempB[i].y + Block.size > GameManager.bottom_y) { //If blocks are going outside the board
				bottomCollision = true; //return true
			}
		}
	}
	
	public void placedBlockCollision() {
		
		//For each element in placed block
		for (int i = 0; i < GameManager.placedBlock.size();i++) {
			
			int placedX = GameManager.placedBlock.get(i).x;
			int placedY = GameManager.placedBlock.get(i).y;
			
			// Placed Block bottom collision
			for (int j = 0; j <b.length; j++) { //Check each blocks
				if (b[j].y + Block.size == placedY && b[j].x == placedX) { //Check if down row have array list
					bottomCollision = true; //return true
				}
			}
			// Placed block left collision
			for (int j = 0; j <b.length; j++) {
				if (b[j].x - Block.size == placedX && b[j].y == placedY) { //Check if down row have array list
					leftCollision = true; //return true
				}
			}
			// Placed block right collision
			for (int j = 0; j <b.length; j++) {
				if (b[j].x + Block.size == placedX && b[j].y == placedY) { //Check if down row have array list
					rightCollision = true; //return true
				}
			}
		}
	}
	
	//Refresh piece position
	public void refresh() {
		
		//Delay before locking a block
		if (delayPlacedBlock) {
			delayPlacedBlock();
		}
		//keyBindings
		if (KeyBindings.upKey) { //When "W" is pressed	
			//Rotate piece direction
			switch (direction) {
			case 1: getDirection2();break;
			case 2: getDirection3();break;
			case 3: getDirection4();break;
			case 4: getDirection1();break;
			}
			//Play sound effect
			KeyBindings.upKey = false;
			TaskManager.soundEffect.play(7,false);
		}
		//Check position for collision
		checkPosition();
		if (KeyBindings.holdKey) { //When "SHIFT" is pressed
			if (bottomCollision == false && GameManager.top_y + Block.size*5 > b[0].y) {
				GameManager.holdPiece();
			}
			KeyBindings.holdKey = false;
		}
		if (KeyBindings.leftKey) { //When "A" is pressed
			if (leftCollision == false) { //only perform if collision is false
				b[0].x -= Block.size;
				b[1].x -= Block.size;
				b[2].x -= Block.size;
				b[3].x -= Block.size;
			}
			KeyBindings.leftKey = false;
		}
		if (KeyBindings.rightKey) { //When "D" is pressed
			if (rightCollision == false) { //only perform if collision is false
				b[0].x += Block.size;
				b[1].x += Block.size;
				b[2].x += Block.size;
				b[3].x += Block.size;
			}
			KeyBindings.rightKey = false;
		}
		if (KeyBindings.downKey) { //When "S" is pressed 
			if (bottomCollision == false) { //only perform if collision is false
				b[0].y += Block.size;
				b[1].y += Block.size;
				b[2].y += Block.size;
				b[3].y += Block.size;
				//Reset counter	
				autoDropCounter=0;
			}
			KeyBindings.downKey = false;
		}
		if (KeyBindings.spaceKey) { //When "SPACE" is pressed
			if(bottomCollision == false) { //only perform if collision is false
				maxDown();
				//Reset counter
				autoDropCounter = 0;
			}
			KeyBindings.spaceKey = false;
		}
			
		// When bottom collision happens
		if (bottomCollision) {
			if (delayPlacedBlock == false) {
				TaskManager.soundEffect.play(5, false); //Play sound effect
			}
			delayPlacedBlock = true; //Delay time to lock a block	
		} else {
			//If no bottom collision, piece will go down
			if(autoDropCounter == GameManager.pieceFPS) { //If counter reached falling piece FPS
				//Go down by 1 block size
				b[0].y += Block.size;
				b[1].y += Block.size;
				b[2].y += Block.size;
				b[3].y += Block.size;
				//Reset counter
				autoDropCounter = 0;
			}
		autoDropCounter++;
		}
	}
	//When "SPACE" is clicked
	public void maxDown() {
		int targetY = Integer.MAX_VALUE; //Get highest integer value
		for (int i = 0; i < b.length; i++) {
			int currentY = 0;
			//Calculate for how many block to go down
			while (true) {
				int newY = b[i].y + currentY + Block.size; //Check current position
				if (newY == GameManager.bottom_y||checkBlocks(b[i].x,newY)) { //Check border and placed block collision
					break; //If there are collision, stop the loop
				}
				//If no block, go down by 1
				currentY += Block.size;
	        }
			targetY = Math.min(targetY, currentY); //Get the lowest value
		}
		for (int j = 0; j < b.length; j++) {
			b[j].y += targetY; //Add calculated blocks to the piece
		}
		bottomCollision=true; //Set bottom collision to true
	}
	
	//Check for placed block collision
	boolean checkBlocks(int x, int y) {
		//Check placed blocks
		for (Block placedBlock : GameManager.placedBlock) {
			if (placedBlock.x == x && placedBlock.y == y) {
				return true; //Return true if the're collision
			}
		}
		return false;
	}
	
	//Delay time before locking a block
	public void delayPlacedBlock() {
		deleyPlacedBlockTimer++; //Start timer
		
		if (deleyPlacedBlockTimer == 30) {
			deleyPlacedBlockTimer = 0;
			checkPosition(); //After delay, check position
			
			if (bottomCollision) {
				onGame = false; //Lock the piece in place
			}
			
		}
	}
	
	public void draw(Graphics2D g2) {
		//Draw piece when lock or placed
		if (GameManager.goldRush == false) {
		g2.drawImage(b[0].image, b[0].x, b[0].y, Block.size, Block.size, this);
		g2.drawImage(b[1].image, b[1].x, b[1].y, Block.size, Block.size, this);
		g2.drawImage(b[2].image, b[2].x, b[2].y, Block.size, Block.size, this);
		g2.drawImage(b[3].image, b[3].x, b[3].y, Block.size, Block.size, this);
		} else {
			//If gold rush change to golden block
			ImageIcon gImage = new ImageIcon(getClass().getResource("/fgold.gif"));
			Image image = gImage.getImage();
			g2.drawImage(image, b[0].x, b[0].y, Block.size, Block.size, this);
			g2.drawImage(image, b[1].x, b[1].y, Block.size, Block.size, this);
			g2.drawImage(image, b[2].x, b[2].y, Block.size, Block.size, this);
			g2.drawImage(image, b[3].x, b[3].y, Block.size, Block.size, this);
		}
	}
}
//Piece or Tetromino
class L_Piece extends Shapes{
	public L_Piece() {
		Image image = new ImageIcon(getClass().getResource("/Yellow.png")).getImage();
		create(image); //Set image of the piece
		}
	//Initial position and rotation of direction
	public void setXY(int x, int y) {
		b[0].x=x;
		b[0].y=y;
		b[1].x=b[0].x;
		b[1].y=b[0].y - Block.size;
		b[2].x=b[0].x;
		b[2].y=b[0].y + Block.size;
		b[3].x=b[0].x + Block.size;
		b[3].y=b[0].y + Block.size;
	}
	public void getDirection1() {
		tempB[0].x=b[0].x;
		tempB[0].y=b[0].y;
		tempB[1].x=b[0].x;
		tempB[1].y=b[0].y - Block.size;
		tempB[2].x=b[0].x;
		tempB[2].y=b[0].y + Block.size;
		tempB[3].x=b[0].x + Block.size;
		tempB[3].y=b[0].y + Block.size;
		
		refreshXY(1);
	}
	public void getDirection2() {
		tempB[0].x=b[0].x;
		tempB[0].y=b[0].y;
		tempB[1].x=b[0].x + Block.size;
		tempB[1].y=b[0].y;
		tempB[2].x=b[0].x - Block.size;
		tempB[2].y=b[0].y;
		tempB[3].x=b[0].x - Block.size;
		tempB[3].y=b[0].y + Block.size;
		
		refreshXY(2);
	}
	public void getDirection3() {
		tempB[0].x=b[0].x;
		tempB[0].y=b[0].y;
		tempB[1].x=b[0].x;
		tempB[1].y=b[0].y + Block.size;
		tempB[2].x=b[0].x;
		tempB[2].y=b[0].y - Block.size;
		tempB[3].x=b[0].x - Block.size;
		tempB[3].y=b[0].y - Block.size;
		
		refreshXY(3);
	}
	public void getDirection4() {
		tempB[0].x=b[0].x;
		tempB[0].y=b[0].y;
		tempB[1].x=b[0].x - Block.size;
		tempB[1].y=b[0].y;
		tempB[2].x=b[0].x + Block.size;
		tempB[2].y=b[0].y;
		tempB[3].x=b[0].x + Block.size;
		tempB[3].y=b[0].y - Block.size;
		
		refreshXY(4);
	}
}
class J_Piece extends Shapes{
	public J_Piece() {
		Image image = new ImageIcon(getClass().getResource("/Blue.png")).getImage();
		create(image); //Set image of the piece
	}
	//Initial position and rotation of direction
	public void setXY(int x, int y) {
		b[0].x=x;
		b[0].y=y;
		b[1].x=b[0].x;
		b[1].y=b[0].y - Block.size;
		b[2].x=b[0].x;
		b[2].y=b[0].y + Block.size;
		b[3].x=b[0].x - Block.size;
		b[3].y=b[0].y + Block.size;
	}
	public void getDirection1() {
		tempB[0].x=b[0].x;
		tempB[0].y=b[0].y;
		tempB[1].x=b[0].x;
		tempB[1].y=b[0].y - Block.size;
		tempB[2].x=b[0].x;
		tempB[2].y=b[0].y + Block.size;
		tempB[3].x=b[0].x - Block.size;
		tempB[3].y=b[0].y + Block.size;
		
		refreshXY(1);
	}
	public void getDirection2() {
		tempB[0].x=b[0].x;
		tempB[0].y=b[0].y;
		tempB[1].x=b[0].x + Block.size;
		tempB[1].y=b[0].y;
		tempB[2].x=b[0].x - Block.size;
		tempB[2].y=b[0].y;
		tempB[3].x=b[0].x - Block.size;
		tempB[3].y=b[0].y - Block.size;
		
		refreshXY(2);
	}
	public void getDirection3() {
		tempB[0].x=b[0].x;
		tempB[0].y=b[0].y;
		tempB[1].x=b[0].x;
		tempB[1].y=b[0].y + Block.size;
		tempB[2].x=b[0].x;
		tempB[2].y=b[0].y - Block.size;
		tempB[3].x=b[0].x + Block.size;
		tempB[3].y=b[0].y - Block.size;
		
		refreshXY(3);
	}
	public void getDirection4() {
		tempB[0].x=b[0].x;
		tempB[0].y=b[0].y;
		tempB[1].x=b[0].x - Block.size;
		tempB[1].y=b[0].y;
		tempB[2].x=b[0].x + Block.size;
		tempB[2].y=b[0].y;
		tempB[3].x=b[0].x + Block.size;
		tempB[3].y=b[0].y + Block.size;
		
		refreshXY(4);
	}
}
class I_Piece extends Shapes{
	public I_Piece() {
		Image image = new ImageIcon(getClass().getResource("/Cyan.png")).getImage();
		create(image); //Set image of the piece
	} 
	//Initial position and rotation of direction
	public void setXY(int x, int y) {
		b[0].x=x;
		b[0].y=y;
		b[1].x=b[0].x;
		b[1].y=b[0].y - Block.size;
		b[2].x=b[0].x;
		b[2].y=b[0].y + Block.size;
		b[3].x=b[0].x;
		b[3].y=b[0].y + (Block.size*2);
	}
	public void getDirection1() {
		tempB[0].x=b[0].x;
		tempB[0].y=b[0].y;
		tempB[1].x=b[0].x;
		tempB[1].y=b[0].y - Block.size;
		tempB[2].x=b[0].x;
		tempB[2].y=b[0].y + Block.size;
		tempB[3].x=b[0].x;
		tempB[3].y=b[0].y + (Block.size*2);
		
		refreshXY(1);
	}
	public void getDirection2() {
		tempB[0].x=b[0].x;
		tempB[0].y=b[0].y;
		tempB[1].x=b[0].x + Block.size;
		tempB[1].y=b[0].y;
		tempB[2].x=b[0].x - Block.size;
		tempB[2].y=b[0].y;
		tempB[3].x=b[0].x - (Block.size*2);
		tempB[3].y=b[0].y;
		
		refreshXY(2);
	}
	public void getDirection3() {
		getDirection1();
	}
	public void getDirection4() {
		getDirection2();
	}
}
class O_Piece extends Shapes{
	public O_Piece() {
		Image image = new ImageIcon(getClass().getResource("/Green.png")).getImage();
		create(image); //Set image of the piece
	}
	//Initial position and rotation of direction
	public void setXY(int x, int y) {
		b[0].x=x;
		b[0].y=y;
		b[1].x=b[0].x + Block.size;
		b[1].y=b[0].y;
		b[2].x=b[0].x + Block.size;
		b[2].y=b[0].y - Block.size;
		b[3].x=b[0].x;
		b[3].y=b[0].y - Block.size;
	}
	public void getDirection1() {}
	public void getDirection2() {}
	public void getDirection3() {}
	public void getDirection4() {}
}
class S_Piece extends Shapes{
	public S_Piece() {
		Image image = new ImageIcon(getClass().getResource("/Orange.png")).getImage();
		create(image); //Set image of the piece
	}
	//Initial position and rotation of direction
	public void setXY(int x, int y) {
		b[0].x=x;
		b[0].y=y;
		b[1].x=b[0].x;
		b[1].y=b[0].y - Block.size;
		b[2].x=b[0].x + Block.size;
		b[2].y=b[0].y - Block.size;
		b[3].x=b[0].x - Block.size;
		b[3].y=b[0].y;
	}
	public void getDirection1() {
		tempB[0].x=b[0].x;
		tempB[0].y=b[0].y;
		tempB[1].x=b[0].x;
		tempB[1].y=b[0].y - Block.size;
		tempB[2].x=b[0].x + Block.size;
		tempB[2].y=b[0].y - Block.size;
		tempB[3].x=b[0].x - Block.size;
		tempB[3].y=b[0].y;
		
		refreshXY(1);
	}
	public void getDirection2() {
		tempB[0].x=b[0].x;
		tempB[0].y=b[0].y;
		tempB[1].x=b[0].x;
		tempB[1].y=b[0].y + Block.size;
		tempB[2].x=b[0].x - Block.size;
		tempB[2].y=b[0].y;
		tempB[3].x=b[0].x - Block.size;
		tempB[3].y=b[0].y - Block.size;
		
		refreshXY(2);
	}
	public void getDirection3() {
		getDirection1();
	}
	public void getDirection4() {
		getDirection2();
	}
}
class Z_Piece extends Shapes{
	public Z_Piece() {
		Image image = new ImageIcon(getClass().getResource("/Red.png")).getImage();
		create(image); //Set image of the piece
	}
	//Initial position and rotation of direction
	public void setXY(int x, int y) {
		b[0].x=x;
		b[0].y=y;
		b[1].x=b[0].x + Block.size;;
		b[1].y=b[0].y;
		b[2].x=b[0].x;
		b[2].y=b[0].y - Block.size;
		b[3].x=b[0].x - Block.size;
		b[3].y=b[0].y - Block.size;
	}
	public void getDirection1() {
		tempB[0].x=b[0].x;
		tempB[0].y=b[0].y;
		tempB[1].x=b[0].x + Block.size;
		tempB[1].y=b[0].y;
		tempB[2].x=b[0].x;
		tempB[2].y=b[0].y - Block.size;
		tempB[3].x=b[0].x - Block.size;
		tempB[3].y=b[0].y - Block.size;
		
		refreshXY(1);
	}
	public void getDirection2() {
		tempB[0].x=b[0].x;
		tempB[0].y=b[0].y;
		tempB[1].x=b[0].x - Block.size;
		tempB[1].y=b[0].y;
		tempB[2].x=b[0].x - Block.size;
		tempB[2].y=b[0].y + Block.size;
		tempB[3].x=b[0].x;
		tempB[3].y=b[0].y - Block.size;
		
		refreshXY(2);
	}
	public void getDirection3() {
		getDirection1();
	}
	public void getDirection4() {
		getDirection2();
	}
}
class T_Piece extends Shapes{
	public T_Piece() {
		Image image = new ImageIcon(getClass().getResource("/Magenta.png")).getImage();
		create(image); //Set image of the piece
	}
	//Initial position and rotation of direction
	public void setXY(int x, int y) {
		b[0].x=x;
		b[0].y=y;
		b[1].x=b[0].x + Block.size;
		b[1].y=b[0].y;
		b[2].x=b[0].x - Block.size;
		b[2].y=b[0].y;
		b[3].x=b[0].x;
		b[3].y=b[0].y - Block.size;
	}
	public void getDirection1() {
		tempB[0].x=b[0].x;
		tempB[0].y=b[0].y;
		tempB[1].x=b[0].x + Block.size;
		tempB[1].y=b[0].y;
		tempB[2].x=b[0].x - Block.size;
		tempB[2].y=b[0].y;
		tempB[3].x=b[0].x;
		tempB[3].y=b[0].y - Block.size;
		
		refreshXY(1);
	}
	public void getDirection2() {
		tempB[0].x=b[0].x;
		tempB[0].y=b[0].y;
		tempB[1].x=b[0].x;
		tempB[1].y=b[0].y + Block.size;
		tempB[2].x=b[0].x;
		tempB[2].y=b[0].y - Block.size;
		tempB[3].x=b[0].x + Block.size;
		tempB[3].y=b[0].y;
		
		refreshXY(2);
	}
	public void getDirection3() {
		tempB[0].x=b[0].x;
		tempB[0].y=b[0].y;
		tempB[1].x=b[0].x - Block.size;
		tempB[1].y=b[0].y;
		tempB[2].x=b[0].x + Block.size;
		tempB[2].y=b[0].y;
		tempB[3].x=b[0].x;
		tempB[3].y=b[0].y + Block.size;

		refreshXY(3);
	}
	public void getDirection4() {
		tempB[0].x=b[0].x;
		tempB[0].y=b[0].y;
		tempB[1].x=b[0].x;
		tempB[1].y=b[0].y + Block.size;
		tempB[2].x=b[0].x;
		tempB[2].y=b[0].y - Block.size;
		tempB[3].x=b[0].x - Block.size;
		tempB[3].y=b[0].y;
		
		refreshXY(4);
	}
}
class C1_Piece extends Shapes{
	public C1_Piece() {
		Image image = new ImageIcon(getClass().getResource("/fGlitch.gif")).getImage();
		create(image); //Set image of the piece
	}
	//Initial position and rotation of direction
	public void setXY(int x, int y) {
		b[0].x=x;
		b[0].y=y;
		b[1].x=b[0].x - Block.size;
		b[1].y=b[0].y + Block.size;
		b[2].x=b[0].x + Block.size;
		b[2].y=b[0].y + Block.size;
		b[3].x=b[0].x;
		b[3].y=b[0].y - Block.size;
	}
	public void getDirection1() {}
	public void getDirection2() {}
	public void getDirection3() {}
	public void getDirection4() {}
}
class C2_Piece extends Shapes{
	public C2_Piece() {
		Image image = new ImageIcon(getClass().getResource("/fGlitch.gif")).getImage();
		create(image); //Set image of the piece
	}
	//Initial position and rotation of direction
	public void setXY(int x, int y) {
		b[0].x=x;
		b[0].y=y;
		b[1].x=b[0].x + Block.size;
		b[1].y=b[0].y - Block.size;
		b[2].x=b[0].x;
		b[2].y=b[0].y + Block.size;
		b[3].x=b[0].x + Block.size;
		b[3].y=b[0].y + Block.size;
	}
	public void getDirection1() {}
	public void getDirection2() {}
	public void getDirection3() {}
	public void getDirection4() {}
}
class C3_Piece extends Shapes{
	public C3_Piece() {
		Image image = new ImageIcon(getClass().getResource("/fGlitch.gif")).getImage();
		create(image); //Set image of the piece
	}
	//Initial position and rotation of direction
	public void setXY(int x, int y) {
		b[0].x=x;
		b[0].y=y;
		b[1].x=b[0].x - Block.size;
		b[1].y=b[0].y + Block.size;
		b[2].x=b[0].x + Block.size;
		b[2].y=b[0].y + Block.size;
		b[3].x=b[0].x;
		b[3].y=b[0].y + Block.size*2;
	}
	public void getDirection1() {}
	public void getDirection2() {}
	public void getDirection3() {}
	public void getDirection4() {}
}
class C4_Piece extends Shapes{
	public C4_Piece() {
		Image image = new ImageIcon(getClass().getResource("/fGlitch.gif")).getImage();
		create(image); //Set image of the piece
	}
	//Initial position and rotation of direction
	public void setXY(int x, int y) {
		b[0].x=x;
		b[0].y=y;
		b[1].x=b[0].x - Block.size;
		b[1].y=b[0].y - Block.size;
		b[2].x=b[0].x + Block.size;
		b[2].y=b[0].y + Block.size;
		b[3].x=b[0].x + Block.size*2;
		b[3].y=b[0].y + Block.size*2;
	}
	public void getDirection1() {}
	public void getDirection2() {}
	public void getDirection3() {}
	public void getDirection4() {}
}
class C5_Piece extends Shapes{
	public C5_Piece() {
		Image image = new ImageIcon(getClass().getResource("/fGlitch.gif")).getImage();
		create(image); //Set image of the piece
	}
	//Initial position and rotation of direction
	public void setXY(int x, int y) {
		b[0].x=x;
		b[0].y=y;
		b[1].x=b[0].x - Block.size;
		b[1].y=b[0].y;
		b[2].x=b[0].x + Block.size;
		b[2].y=b[0].y - Block.size;
		b[3].x=b[0].x + Block.size;
		b[3].y=b[0].y - Block.size*2;
	}
	public void getDirection1() {}
	public void getDirection2() {}
	public void getDirection3() {}
	public void getDirection4() {}
}
