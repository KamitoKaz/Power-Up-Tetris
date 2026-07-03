package FinalProject;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class GameManager extends JPanel {
	
	//Game board final width and height
	final int width = 360;
	final int height = 600;
	
	//Settings images to be used
	ImageIcon banners = new ImageIcon(getClass().getResource("/banner.png"));
	ImageIcon board = new ImageIcon(getClass().getResource("/glass.png"));
	ImageIcon effects = new ImageIcon(getClass().getResource("/YCZG.gif"));
	ImageIcon gold = new ImageIcon(getClass().getResource("/goldenE.gif"));
	ImageIcon bgImage1 = new ImageIcon(getClass().getResource("/goldenCoin.gif")); 
	ImageIcon icon = new ImageIcon(getClass().getResource("/mlogo.png"));
	Image image1 = bgImage1.getImage();
	Image banner = banners.getImage();
	Image panel = board.getImage();
	Image im = icon.getImage();
	Image deleteGold = gold.getImage();
	Image deleteEffect = effects.getImage();
	
	//Each side of the board
	public static int left_x;
	public static int right_x;
	public static int top_y;
	public static int bottom_y;
	
	//Position of the piece when spawned on board
	static Shapes currentPiece;
	static int pieceStart_X;
	static int pieceStart_Y;
	
	//Position of next piece
	static Shapes nextPiece;
	static int nPiece_x;
	static int nPiece_y;
	
	//Array of placed or static block
	public static ArrayList<Block>placedBlock = new ArrayList<>();
	
	//Position of held piece
	static Shapes holdPiece;
	static int holdPieceX;
	static int holdPieceY;
	static boolean alreadySwapped = false;
	
	//Speed of the falling piece
	public static int pieceFPS = 60;
	
	//Game effects and indicator
	boolean gameOver;
	boolean effectTimerOn;
	int effectTimer;
	ArrayList<Integer> effectY = new ArrayList<>();
	
	//Game variables
	int level = 1;
	static int score;
	int line = 0;
	int points = 0;
	public static String playerName;
	
	//Saving variables
	SaveLoad saveLoad = new SaveLoad(this);
	static List<TetrisScore> scoreBoard = new ArrayList<>();
	public boolean gameName = false;
	public boolean detailSaved = false;
	public boolean skipSave = false;
	boolean confirm = false;
	boolean e = false;
	boolean r = false;
	
	//Gold Rush variables
	static boolean goldRush = false;
	boolean rushSpeed1 = false;
	boolean rushSpeed2 = false;
	boolean rushSpeed3 = false;
	int goldRushTimer = 0;
	int goldRushDuration = 1200;
	int counter = 0;
	
	public GameManager() {
		//Manually place Java effects
		this.setLayout(null);
		
		//Assigning values
		left_x = (TaskManager.width/2) - (width/2);
		right_x = left_x + width;
		top_y = 50;
		bottom_y = top_y + height;
		
		pieceStart_X = left_x + (width/2) - Block.size;
		pieceStart_Y = top_y + Block.size;
		currentPiece = randomPiece();
		currentPiece.setXY(pieceStart_X, pieceStart_Y);	
		
		nPiece_x = right_x - 470;
		nPiece_y = top_y + 50;
		nextPiece = randomPiece();
		nextPiece.setXY(nPiece_x, nPiece_y);
		
		holdPieceX = right_x + 70;
		holdPieceY = top_y + 90;
	}
	
	//Random piece to be spawned
	public static Shapes randomPiece() {
		Shapes piece = null;
		int i = new Random().nextInt(8);
		
		switch(i) {
		case 0: piece = new L_Piece();break;
		case 1: piece = new J_Piece();break;
		case 2: piece = new I_Piece();break;
		case 3: piece = new O_Piece();break;
		case 4: piece = new S_Piece();break;
		case 5: piece = new Z_Piece();break;
		case 6: piece = new T_Piece();break;
		case 7: {
				int j = new Random().nextInt(9); //To reduce the chance of getting curse piece
				switch(j) {
				case 0: piece = new L_Piece();break;
				case 1: piece = new J_Piece();break;
				case 2: piece = new I_Piece();break;
				case 3: piece = new O_Piece();break;
				case 4: piece = new S_Piece();break;
				case 5: piece = new Z_Piece();break;
				case 6: piece = new T_Piece();break;
				case 7: piece = new I_Piece();break;
				case 8: {
					int k = new Random().nextInt(5); //Types of curse piece
					switch(k) {
						case 0: piece = new C1_Piece();break;
						case 1: piece = new C2_Piece();break;
						case 2: piece = new C3_Piece();break;
						case 3: piece = new C4_Piece();break;
						case 4: piece = new C5_Piece();break;
						}
					}break;
				}
			} break;
		}
		return piece;
	}
	
	public void refresh() {
		//If current piece reach bottom add it to array
		if(currentPiece.onGame == false) {
			placedBlock.add(currentPiece.b[0]);
			placedBlock.add(currentPiece.b[1]);
			placedBlock.add(currentPiece.b[2]);
			placedBlock.add(currentPiece.b[3]);
			
			//If new spawned piece position have placed block set game over
			if (currentPiece.b[0].x == pieceStart_X && currentPiece.b[0].y == pieceStart_Y) {
				
				//Play sound effect and stop BGMusic
				TaskManager.bgMusic.stop();
				TaskManager.soundEffect.play(3, false);	
				
				TaskManager.nameBox.setVisible(true);
				
				//Stop game
				gameOver = true;
			}
			//If not game over
			currentPiece.delayPlacedBlock = false;
			currentPiece.skipDeley = false;
			alreadySwapped = false; //Prevent swapping multiple times
			
			//Swap next piece to current and generate new next piece
			currentPiece = nextPiece;
			currentPiece.setXY(pieceStart_X, pieceStart_Y);
			nextPiece = randomPiece();
			nextPiece.setXY(nPiece_x, nPiece_y);
			
			//Check if gold rush or full rows
			onGoldRush();
			clearFullRows();
			
		} else {
			//If piece is still on board check gold rush and draw current piece
			onGoldRush();
			currentPiece.refresh();
		}
	}
	
	//Clear full horizontal rows
	public void clearFullRows() {
		
		int x = left_x;
		int y = top_y;
		int rowCount = 0;
		int lineCount = 0;
		int barPoint = 0;
		
		//Count how many placed block on horizontal row
		while (x < right_x && y < bottom_y) {
			for (int i = 0; i < placedBlock.size(); i++) {
				//Check if the slot have a placed block or array list value
				if (placedBlock.get(i).x == x && placedBlock.get(i).y == y) {
					rowCount++;
				}
			}
			
			x += Block.size; //To scan all the blocks in each horizontal row
			if (x == right_x) {
				if (rowCount == 12) { //If 12 placed blocks detected
						
						//Start effect timer and add the y value to effects array
						effectTimerOn = true;
						effectY.add(y);
						
						//After adding them to effects delete it to placed blocks
						for (int i = placedBlock.size() - 1; i > -1; i--) {
							if (placedBlock.get(i).y == y) {
								placedBlock.remove(i);
							}
						}
						
						//increase line display
						lineCount++;
						line++;
						//Add level every 10 lines, if line%10 doesn't have remainder
						if (line % 10 == 0 && pieceFPS > 1) {
							TaskManager.soundEffect.play(9, false);
							level++;
							if (pieceFPS>5) {
								pieceFPS-=5;
							} else {
								pieceFPS -=1;
							}
						}
						//Add a y row at the top of placed blocks when there is deleted line
						for (int i = 0; i < placedBlock.size(); i++) {
							if (placedBlock.get(i).y < y) {
								placedBlock.get(i).y += Block.size;
							}
						}
					}
					
					rowCount = 0;
					x = left_x;//Reset value of x
					y += Block.size;//Add to check another row
				}
			}
			if (goldRush) {
				if (lineCount > 0) {
					//Change sound effect when gold rush
					TaskManager.soundEffect.play(10, false);
					int singleLineScore = 10 * level;
					score += singleLineScore * lineCount*4; //Quadruple points when gold rush
					barPoint+=lineCount;
					bar(barPoint); //Add value to bar before resetting value
					barPoint = 0;
				}
			} else if (lineCount > 0) {
				TaskManager.soundEffect.play(4, false);
				int singleLineScore = 10 * level;
				score += singleLineScore * lineCount;
				barPoint+=lineCount;
				bar(barPoint); //Add value to bar before resetting value
				barPoint = 0;
			}
		}
	
	public static void holdPiece(){
		
		//Check if already swapped
		if (alreadySwapped) {//To prevent multiple swap of hold piece
			return;//Return if already swapped
		}
		
		if (holdPiece == null) {
			//If hold piece doesn't have any piece
			TaskManager.soundEffect.play(8, false); //Play sound effect
			
			//Get current piece = to hold piece and call for another next piece
			holdPiece = currentPiece;
			holdPiece.setXY(holdPieceX, holdPieceY);
			currentPiece = nextPiece;
			currentPiece.setXY(pieceStart_X, pieceStart_Y);
			nextPiece = randomPiece();
			nextPiece.setXY(nPiece_x, nPiece_y);
		} else {
			//If hold piece has a piece 
			TaskManager.soundEffect.play(8, false); //Play sound effect
			
			//Swap current piece to hold piece
			Shapes temp = currentPiece;
			currentPiece = holdPiece;
			holdPiece = temp; //Temporary variable
			holdPiece.setXY(holdPieceX, holdPieceY);
			currentPiece.setXY(pieceStart_X, pieceStart_Y);
		}
		alreadySwapped = true; //Set already swapped to prevent multiple swaps
	}
	
	//Check if gold rush
	public void onGoldRush() {
		
		if (goldRush) {
			//Start timer if gold rush
			goldRushTimer++;
			points = 0;
			goldRushFPSdrop(); //Increase or stop the drop speed
			if (goldRushTimer == goldRushDuration) {
				//stop current music
				TaskManager.bgMusic.stop();
				//After duration reset some variables
				goldRushTimer = 0;
				counter = 0;
				int speed = 20;
				int speed1 = 10;
				int speed2 = 1;
				//After gold rush is finished reset GoldRush drop speed
				if (rushSpeed1) {
					pieceFPS+=speed;
					rushSpeed1 = false;
				} else if (rushSpeed2) {
					pieceFPS += speed1;
					rushSpeed2 = false;
				} else if (rushSpeed3) {
					pieceFPS += speed2;
					rushSpeed3 = false;
				}
				//Reset Value of goldRush to 0
				TaskManager.bar.setValue(0);
				goldRush = false;
				//Play the main background
				TaskManager.bgMusic.play(1,true);
				TaskManager.bgMusic.loop();
			}
		}
	}
	
	public void goldRushFPSdrop() {
		//Increase the speed or stop it when FPS is 1
		counter++;
		int speed = 20;
		int speed1 = 10;
		int speed2 = 1;
		if (counter == 1) { //To prevent repeating the process
			TaskManager.bgMusic.stop(); //Stop music
			if (pieceFPS > 45) { //Increase drop by 20
				TaskManager.bgMusic.play(11,true); //Play gold rush music
				TaskManager.bgMusic.loop();
				pieceFPS-=speed;
				rushSpeed1 = true;
			} else if (pieceFPS <= 45 && pieceFPS > 10) { //Increase drop by 10
				TaskManager.bgMusic.play(11,true); //Play gold rush music
				TaskManager.bgMusic.loop();
				pieceFPS -= speed1;
				rushSpeed2 = true;
			} else if (pieceFPS <= 10) { //Increase drop by 1
				TaskManager.bgMusic.play(11,true); //Play gold rush music
				TaskManager.bgMusic.loop();
				pieceFPS -= speed2;
				rushSpeed3 = true;
			}
		}
	}
	
	public void bar(int lineCounts) {
		
		//Set value when tetris
		points += lineCounts;
		TaskManager.bar.setValue(points);
		
		//Activate goldRush after 7 deleted lines
		if (points >= 7) {
			goldRush = true;
			points = 0;
		}
		
	}
	
	public void addScore(int level, String playerName, int score, int line) { //Get values 
	        scoreBoard.add(new TetrisScore(level, playerName, score, line)); //Add to array
	        sortScores(); //sort from highest to lowest
	        if (scoreBoard.size() > 10) {
	            scoreBoard.remove(scoreBoard.size() - 1); //If more than 10, delete one line
	        }
	        saveScores(); //Save scores
	        StartUpMenu.updateScoreDisplay(); //Update score board
	}
	
	//Save scores
	 private void saveScores() {
	        saveLoad.save(scoreBoard);
	    }
	
	//Load scores
	public void loadScores() {
	        scoreBoard = saveLoad.load();
	        sortScores();
	}
	
	//Sort the scores
	void sortScores() {
        scoreBoard.sort((a, b) -> Integer.compare(b.score, a.score));
    }
	
	public void draw(Graphics2D g2) {
		//Set board to play
		g2.drawImage(panel, left_x - 23, top_y - 18, width + 46, height + 36, this);
		
		int x = right_x - 600;
		int y = bottom_y - 600;
		
		//Adding some indicators to the play screen
		g2.setColor(Color.white);
		g2.setFont(new Font("Impact", Font.PLAIN, 30));
		g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
		g2.drawString("Next: ",x + 30, y + 70);
		
		g2.drawString("Hold: ", right_x + 50, y + 40);
		
		g2.drawImage(panel, x, bottom_y - 350, 200, 200, this);
		x += 40;
		y = bottom_y - 130;
		g2.drawString("Level: " + level, x-10, y - 180); y+=70;
		g2.drawString("Score: " + score, x-10, y - 180); y+=70;
		g2.drawString("Lines: " + line, x-10, y - 180);
		
		//Gold rush border
		g2.setColor(new Color(0xe3c500));
		g2.setStroke(new BasicStroke(2f));
		g2.drawRoundRect(185, 245, 240, 40, 20, 20);
		g2.setFont(g2.getFont().deriveFont(20f));
		g2.drawString("GoldRush:", x-65, y - 420);
		
		//Draw current piece in board
		if(currentPiece != null) {
			currentPiece.draw(g2);
		}
		
		//Draw the hold piece
		if (holdPiece != null) {
			holdPiece.draw(g2);
		}
		//Draw next piece
		nextPiece.draw(g2);
		
		for (int i = 0; i <placedBlock.size(); i++) {
			placedBlock.get(i).draw(g2);
		}
		
		//Effects of deleted lines
		if (effectTimerOn) {
			effectTimer++;
			
			for (int i = 0; i < effectY.size(); i++) {
				//Get the added value to effects and change image
				if (goldRush) {
					g2.drawImage(deleteGold, left_x - 10, effectY.get(i), width + 10, Block.size, this);
				} else {
					g2.drawImage(deleteEffect, left_x - 10, effectY.get(i), width + 10, Block.size, this);
				}
			}
			//If timer ended delete the added value
			if (effectTimer == 20) {
				effectTimer = 0;
				effectTimerOn = false;
				effectY.clear();
			}
		}
		
		//Indicator of goldRush
		if (goldRush) {
			x = left_x - 40;
			y = top_y + 320;
			g2.drawImage(banner, x + 10, y - 430,  430, 200, this);
			g2.setFont(g2.getFont().deriveFont(60f));
			g2.setColor(new Color(0xe3c500));
			g2.drawString("GOLDRUSH!", x + 90, y - 305);
			g2.drawImage(image1, 0,0, 1280, 720, this);
		} 
		
		//Indicator when game is over
		if (gameOver) {
			//Hide pause button
			TaskManager.pauseButton.setVisible(false);
			//Display for game over
			x = left_x - 40;
			y = top_y + 320;
			g2.setStroke(new BasicStroke(4f));
			g2.setColor(Color.red);
			g2.drawRect(x + 16, y - 252,  404, 404);
			g2.setColor(new Color(0x3f4145));
			g2.fillRect(x + 18, y - 250, 400, 400);
			g2.setFont(g2.getFont().deriveFont(80f));
			g2.setColor(Color.white);
			g2.drawString("GAME OVER", x + 45, y - 100);
			g2.setFont(g2.getFont().deriveFont(20f));
			
			//Show details when quit or game over
			if (skipSave) {
				TaskManager.exitButton.setVisible(true);
				
				g2.setColor(Color.yellow);
				g2.drawString("You ended the game!", x + 140, y - 50);

			} else {
				TaskManager.okSave.setVisible(true);
			
				//Preparation for saving game
				if (detailSaved) {
					TaskManager.okSave.setVisible(false);
					g2.setColor(Color.yellow);
					g2.drawString(playerName + " the total score you got is " + score, x + 70, y - 50);
				} else {
					g2.setColor(Color.yellow);
					g2.drawString("What is your name?: ", x + 135, y - 50);
				}
			}
			
		//Indicator when paused
		} else if (KeyBindings.pauseKey) {
				x = left_x + 40;
				y = top_y + 320;
				g2.setColor(Color.cyan);
				g2.drawRect(x - 10, y - 180, 300, 300);
				g2.setColor(new Color(0x111111));
				g2.fillRect(x - 8, y - 178, 296, 296);
				g2.setColor(Color.white);
				g2.setFont(g2.getFont().deriveFont(50f));
				g2.drawString("Game Paused", x, y - 110);
				
				//Make buttons appear
				TaskManager.continueButton.setVisible(true);
				TaskManager.restartButton.setVisible(true);
				TaskManager.endButton.setVisible(true);
				TaskManager.pauseButton.setVisible(false);
		} else {
			//Make them disappear
			TaskManager.continueButton.setVisible(false);
			TaskManager.restartButton.setVisible(false);
			TaskManager.endButton.setVisible(false);
			TaskManager.yes1Button.setVisible(false);
			TaskManager.yes2Button.setVisible(false);
			TaskManager.noButton.setVisible(false);
			TaskManager.pauseButton.setVisible(true);
			confirm=false;
			r = false;
			e = false;
		}
		
		//draw Confirmation
		if (confirm) {
			x = left_x + 40;
			y = top_y + 320;
			g2.setColor(Color.YELLOW);
			g2.setFont(g2.getFont().deriveFont(20f));
			g2.drawString("Are you sure?", x + 90, y - 80);
			g2.setColor(Color.RED);
			g2.drawString("(score will not be saved)", x + 40, y - 50);
			if (e) {
				TaskManager.yes1Button.setVisible(true);
			}
			if (r) {
				TaskManager.yes2Button.setVisible(true);
			}
			TaskManager.noButton.setVisible(true);
			//Make them disappear
			TaskManager.continueButton.setVisible(false);
			TaskManager.restartButton.setVisible(false);
			TaskManager.endButton.setVisible(false);
		}
		
		//Some Info's
		x = right_x + 35;
		y = top_y + 520;
		
		g2.setColor(Color.white);
		g2.setFont(new Font("Times New Roman", Font.ITALIC, 60));
		
		g2.setFont(g2.getFont().deriveFont(20f));
		g2.drawString("W - Rotate",x - 600, y - 10);
		g2.drawString("A - Move to left",x - 600, y + 20);
		g2.drawString("D - Move to right",x - 600, y + 50);
		g2.drawString("S - Move down",x - 600, y + 80);
		g2.drawString("SHIFT - Hold piece",x - 800, y - 10);
		g2.drawString("SPACE - Max down",x - 800, y + 20);
		g2.drawImage(im, x, y - 410, 400, 400, this);
		
		g2.setFont(g2.getFont().deriveFont(20f));
		g2.drawString("Produced by: Karlo and Kenneth", x , y + 60);
		
		g2.drawString("pieceFPS: "+pieceFPS , x + 10 , y + 20);
	}
}