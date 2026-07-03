package FinalProject;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JTextField;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.PlainDocument;

public class TaskManager extends JPanel implements Runnable{
	
	//Instantiating needed variable types
	JFrame frame;
	public static int width;
	public static int height;
	
	final int FPS = 60;
	
	//Adding thread to run game loop more efficiently without interrupting main method
	Thread gameThread;
	GameManager gm;
	
	static JButton restartButton, restart1Button, continueButton, exitButton, pauseButton,
		okSave, endButton, yes1Button, yes2Button, noButton;
	static JProgressBar bar;
	static JTextField nameBox;
	
	//Instantiate background and sound effect audio
	public static Sounds bgMusic = new Sounds(); 
	public static Sounds soundEffect = new Sounds();
	
	public TaskManager(JFrame frame, int width, int height) {
		
		//Setting panel
		this.frame = frame;
		this.width = width;
		this.height = height;
		this.setPreferredSize(new Dimension(width,height));
		this.setLayout(null);
		this.addKeyListener(new KeyBindings());
		this.setFocusable(true);
		gm = new GameManager();
		
		//Text box for player name
		nameBox = new JTextField();
		nameBox.setDocument(new CharLimiter(7));
		nameBox.setFont(new Font("Impact", Font.PLAIN, 20));
		nameBox.setBounds(TaskManager.width / 2 - 75, TaskManager.height / 2 - 20, 150, 50);
		nameBox.setBorder(null);
		nameBox.setText("Unknown");
		nameBox.setCaretColor(new Color(0xffffff));
		nameBox.setBackground(new Color(0x111111));
		nameBox.setForeground(new Color(0xffffff));
		nameBox.setVisible(false);
		
		//Adding GoldRush gauge bar
		bar = new JProgressBar(0, 7);
		bar.setBounds(190,250,230,30);
		bar.setForeground(new Color(0xe3c500));
		bar.setVisible(true);
		bar.setBackground(Color.white);
		
		//Adding buttons on the game panel
		ImageIcon imageIcon = new ImageIcon(getClass().getResource("/settings.png"));
		Image image = imageIcon.getImage(); // transform it to image
		Image newimg = image.getScaledInstance(50, 50,  java.awt.Image.SCALE_SMOOTH); // scale the image
		ImageIcon image3 = new ImageIcon(newimg);
		pauseButton = designButtons("");
		pauseButton.setIcon(image3); //insert image inside button
		pauseButton.setBounds(1200, 5, 55, 55);
		pauseButton.setVisible(true); //When start show pause button
		
		//Creating buttons and positioning
		continueButton = designButtons("CONTINUE");
		continueButton.setBounds(TaskManager.width / 2 - 75, TaskManager.height / 2 - 70, 150, 50);
		restartButton = designButtons("START AGAIN");
		restartButton.setBounds(TaskManager.width / 2 - 75, TaskManager.height / 2 - 20, 150, 50);
		restart1Button = designButtons("RESTART");
		restart1Button.setBounds(TaskManager.width / 2 - 75, TaskManager.height / 2 - 20, 150, 50);
		exitButton = designButtons("MAIN MENU");
		exitButton.setBounds(TaskManager.width / 2 - 75, TaskManager.height / 2 + 30, 150, 50);
		endButton = designButtons("END GAME");
		endButton.setBounds(TaskManager.width / 2 - 75, TaskManager.height / 2 + 30, 150, 50);
		yes1Button = designButtons("YES");
		yes1Button.setBounds(TaskManager.width / 2 - 75, TaskManager.height / 2 - 20, 150, 50);
		yes2Button = designButtons("YES");
		yes2Button.setBounds(TaskManager.width / 2 - 75, TaskManager.height / 2 - 20, 150, 50);
		noButton = designButtons("NO");
		noButton.setBounds(TaskManager.width / 2 - 75, TaskManager.height / 2 + 30, 150, 50);
		okSave = designButtons("Next");
		okSave.setBounds(TaskManager.width / 2 - 75, TaskManager.height / 2 + 30, 150, 50);
		
		//Actions when clicked
		continueButton.addActionListener(e -> continueGame());
		restartButton.addActionListener(e -> {gm.confirm=true; gm.r=true;});
		restart1Button.addActionListener(e -> restartGame());
		pauseButton.addActionListener(e -> pauseGame());
		okSave.addActionListener(e -> gatherInfo());
		endButton.addActionListener(e -> {gm.confirm=true; gm.e=true;});
		yes1Button.addActionListener(e -> endGame());
		yes2Button.addActionListener(e -> restartGame());
		noButton.addActionListener(e -> {
			gm.confirm=false;
			gm.r = false;
			gm.e = false;
			//Make them disappear
			yes1Button.setVisible(false);
			yes2Button.setVisible(false);
			noButton.setVisible(false);
			//Show
			continueButton.setVisible(true);
			restartButton.setVisible(true);
			endButton.setVisible(true);
			});
		exitButton.addActionListener(e -> startUpMenu());
		
		//Add buttons to the panel
		this.add(continueButton);
		this.add(restartButton);
		this.add(restart1Button);
        this.add(exitButton);
		this.add(pauseButton);
		this.add(endButton);
		this.add(yes1Button);
		this.add(yes2Button);
		this.add(noButton);
		this.add(okSave);
		this.add(bar);
		this.add(nameBox);
		
		//Start game
		this.startGame();
	}
	
	public void startGame() {
		gameThread = new Thread(this); //Initializing thread
		gameThread.start(); //Call run() method
		
		//Play background music in the panel
		bgMusic.play(1, true);
		bgMusic.loop();
	}
	
	@Override
	public void run() { //GameLoop
		// TODO Auto-generated method stub
		double drawInterval = 1000000000/FPS; //1 Billion nanoseconds = 1 second
		double delta =0;
		long tempTime = System.nanoTime(); //Get system time in nanoseconds
		long newTime;
		
		while (gameThread != null) {
			
			//Setting how long it has to take before it refresh the screen
			newTime = System.nanoTime();
			delta += (newTime - tempTime)/drawInterval; //Delta is to calculate how much time have past
			tempTime = newTime;
			//Once delta reach draw interval it will call these methods
				if (delta>=1) { //This will loop 60 times per second
					refresh();
					repaint();
					delta--;
				}
		}
	}
	
	private void refresh() {
		//If game is not game over or paused loop the game
		if (KeyBindings.pauseKey == false && gm.gameOver == false) {
			gm.refresh();
		} 
	}
	
	private void restartGame() {
		
		//Stop game music
		bgMusic.stop();
		
        // Reset game variables
		gm.confirm=false;
		gm.r = false;
        gm.gameOver = false;
        KeyBindings.pauseKey = false;
        pauseButton.setVisible(true); //Show pause button
        gm.goldRush = false;
        gm.detailSaved = false; 
        gm.holdPiece = null; //Remove hold piece
        bar.setValue(0);
        gm.points = 0;
        gm.score = 0;
        gm.line = 0;
        gm.level = 1;
        gm.pieceFPS = 60;
        gm.placedBlock.clear(); //Clear placed or static blocks
        
        //Play BGMusic
        bgMusic.play(1, true);
        bgMusic.loop();

        // Generate new pieces
        gm.currentPiece = gm.randomPiece();
        gm.currentPiece.setXY(gm.pieceStart_X, gm.pieceStart_Y);
        gm.nextPiece = gm.randomPiece();
        gm.nextPiece.setXY(gm.nPiece_x, gm.nPiece_y);

        // Hide the buttons when restart
        continueButton.setVisible(false);
        restartButton.setVisible(false);
        restart1Button.setVisible(false);
        endButton.setVisible(false);
        exitButton.setVisible(false);
		yes2Button.setVisible(false);
		noButton.setVisible(false);

        // Repaint the panel
        gm.repaint();
    }
	private void continueGame() {
		KeyBindings.pauseKey= false;
		
		//Hide the buttons when button continue clicked
		continueButton.setVisible(false);
		restartButton.setVisible(false);
		endButton.setVisible(false);
	}
	
	private void pauseGame() {
		KeyBindings.pauseKey = true;
		
		//Show buttons when the game is paused
		continueButton.setVisible(true);
	    restartButton.setVisible(true);
	    endButton.setVisible(true);
	}
	
	private void gatherInfo() {
		//Hide and save Player name
		gm.playerName = nameBox.getText();
		nameBox.setVisible(false);
		gm.addScore(gm.level, gm.playerName, gm.score, gm.line);
		gm.detailSaved = true;
		
		//Show buttons
		restart1Button.setVisible(true);
		exitButton.setVisible(true);
	}
	
	private void endGame() {
		//Play game over sound
		bgMusic.stop();
		bgMusic.play(3, false);
		//Set value to skip saving information
		gm.gameOver = true;
		gm.skipSave = true;
		gm.confirm = false;
		gm.e = false;
		//Hide buttons when ESC pressed
		continueButton.setVisible(false);
		restartButton.setVisible(false);
		endButton.setVisible(false);
		yes1Button.setVisible(false);
		noButton.setVisible(false);
	}
	
	//Go back to Start up screen
	public void startUpMenu() {
			
		gm.skipSave = false;
		restartGame();
		bgMusic.stop(); //stop background music
			
		gameThread = null;
		frame.getContentPane().removeAll(); //remove all the content of this JPanel
		StartUpMenu sm = new StartUpMenu(frame, width, height);
		frame.add(sm);  //add new JPanel
		frame.revalidate();
		sm.requestFocusInWindow(); //Set priority of action to TaskManager class
	}
	
	//Method to design the buttons
	public JButton designButtons(String buttonName) {
		JButton button = new JButton(buttonName);
		button.setFont(new Font("Impact", Font.PLAIN, 20));
		button.setForeground(Color.WHITE);
		button.setBackground(new Color(0x555555));
		button.setFocusPainted(false);
		button.setContentAreaFilled(false);
		button.setVisible(false); // Initially hidden
		return button;
	}
	
	public void paintComponent (Graphics g) {
		super.paintComponent(g); //To call methods inside Graphics class
		Graphics2D g2 = (Graphics2D)g; //Convert to 2D
		
		//BG GIF in the game while playing
		ImageIcon im = new ImageIcon(getClass().getResource("/BG1gm.gif"));
		Image image = im.getImage();
		g.drawImage(image, 0,0,1280,720, this);
		gm.draw(g2);
	}
}

//Class to limit the Char in the nameBox
class CharLimiter extends PlainDocument{
	int limit;
	public CharLimiter(int limitation){ //Parameter is the limit of how many Char
		this.limit = limitation;
	}
	public void insertString(int offset, String str, AttributeSet set) throws BadLocationException{
		if (str == null) {
			return;
		} else if ((getLength() + str.length())<= limit) { //If the Char length less than the limit
			//str = str.toUpperCase();
			super.insertString(offset,  str,  set); //Enter the Char
		}
	}
}
