package FinalProject;

import java.awt.*;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.plaf.basic.BasicScrollBarUI;
	
public class StartUpMenu extends JPanel{
	
	//Instantiate needed variable type
	private JFrame frame;
	private int width, height;
	ImageIcon bgImage, bgImage1;
	
	GameManager gm;
	
	JButton startButton, settingsButton, scoreButton, exitButton, goBackButton, confirmButton;
	boolean youWantToExit = false;
	
	private static JTextArea scoreDisplay;
	private static JTextArea mechanicsDisplay;
	private JScrollPane sp;
	private boolean scoreboard = false;
	private boolean mechanics = false;
	
	//Instantiate background and sound effect audio
	public static Sounds bgMusic = new Sounds(); 
	public static Sounds soundEffect = new Sounds();
	
	StartUpMenu(JFrame frame, int width, int height){ //Creation of constructor
		
		gm = new GameManager();
		//Setting the values in the parameter to this method
		this.frame = frame;
		this.width = width;
		this.height = height; 
		setLayout(null);
		
		// Play BGmusic upon opening
		bgMusic.play(0, true);
		bgMusic.loop();
		
		//Load scores
		gm.loadScores();
		
		//Adding buttons
		startButton = createStyledButton("Start");
		startButton.setBounds(100, 420, 280, 50);
		startButton.setVisible(true);
		settingsButton = createStyledButton("How to play");
		settingsButton.setBounds(120, 490, 450, 50);
		settingsButton.setVisible(true);
		scoreButton = createStyledButton("Scoreboard");
		scoreButton.setBounds(710, 490, 450, 50);
		scoreButton.setVisible(true);
		exitButton = createStyledButton("Exit");
		exitButton.setBounds(910, 420, 280, 50);
		exitButton.setVisible(true);
		confirmButton = createStyledButton("Exit");
		confirmButton.setBounds(500, 500, 280, 50);
		confirmButton.setBorderPainted(true);
		goBackButton = createStyledButton("Close");
		goBackButton.setBounds(500, 550, 280, 50);
		goBackButton.setBorderPainted(true);
		
		//Action when clicked
		startButton.addActionListener(e -> {startUp();});
		settingsButton.addActionListener(e -> {mechanics = true;});
		scoreButton.addActionListener(e -> {scoreboard = true;});
		exitButton.addActionListener(e -> {youWantToExit = true;});
		confirmButton.addActionListener(e -> System.exit(0));
		goBackButton.addActionListener(e -> closeWindow());
		
		//ScoreBoard display
		scoreDisplay = createTextArea();
		scoreDisplay.setBounds(470, 200, 360, 600);
		//Mechanics display
		mechanicsDisplay = createTextArea();
		mechanicsDisplay.setEditable(true);
		showMechanics(); //Add text
		//Add scroll pane to mechanics
		sp = new JScrollPane(mechanicsDisplay);
		sp.setBounds(190, 100, 900, 450);
		sp.setBorder(null);
		sp.setOpaque(false);
		sp.getViewport().setOpaque(false);
		sp.setVisible(false);//Initially hidden
		//Style the scroll pane
		sp.getVerticalScrollBar().setUI(new CustomScrollBarUI());
		
		//Add button to the JPanel
		this.add(startButton);
		this.add(settingsButton);
		this.add(scoreButton);
		this.add(exitButton);
		this.add(goBackButton);
		this.add(confirmButton);
		this.add(scoreDisplay);
		this.add(sp);
	}
	
	//Method to design text area
	private JTextArea createTextArea() {
		JTextArea textArea = new JTextArea();
		textArea.setForeground(new Color(0xffffff));
		textArea.setFont(new Font("Impact", Font.PLAIN, 25));
		textArea.setBorder(null);
		textArea.setEditable(false);
		textArea.setOpaque(false);
		textArea.setVisible(false); //Initially hidden
		return textArea;
	}
	
	//Method to design buttons
	private JButton createStyledButton(String text) {
		JButton button = new JButton(text);
		button.setContentAreaFilled(false);
		button.setForeground(new Color (0xffffff));
		button.setFocusPainted(false);
		button.setBorderPainted(false);
		button.setOpaque(false);
		button.setFont(new Font("ISOCTEUR", Font.PLAIN, 50));
		button.setVisible(false); //Hide it initially
		return button;
	}
	
	//ShowMechanics
	public static void showMechanics() {
		StringBuilder displayText = new StringBuilder();
		displayText.append("		                  CORE MECHANICS\n").//Append is to add
		append("\n").
		append("          GAME BOARD:\n").
		append("          The game board  is 20 blocks tall and 12 blocks wide.  The blocks will add up to the\n").
		append("          bottom floor once it becomes a static block.\n").
		append("\n").
		append("          TETRIMINOES:\n").
		append("          The game  has 12  tetriminoes available in its pool,  each piece has  different drop\n").
		append("          rates, respectively.\n").
		append("               Drop rate of each Tetriminoes;\n").
		append("                    Piece		Probability\n").
		append("                    L_Piece	13.889%\n").
		append("                    J_Piece	13.889%\n").
		append("                    I_Piece	15.278%\n").
		append("                    O_Piece	13.889%\n").
		append("                    S_Piece	13.889%\n").
		append("                    Z_Piece	13.889%\n").
		append("                    T_Piece	13.889%\n").
		append("                    C1_Piece	0.278%\n").
		append("                    C2_Piece	0.278%\n").
		append("                    C3_Piece 	0.278%\n").
		append("                    C4_Piece	0.278%\n").
		append("                    C5_Piece	0.278%\n").
		append("          These pieces can move left and right on the board, the regular pieces, such as J, S,\n").
		append("          Z, O, T, L, and I, can  rotate their falling direction. The remaining pieces are cursed\n").
		append("          or bomb pieces, which cannot rotate their falling  direction. Players can press \"A\"\n").
		append("          to move left, \"D\" to move right, and \"S\" to move the falling piece down by 1.\n").
		append("\n").
		append("          LEVEL:\n").
		append("          The player will level up every 10 lines cleared.\n").
		append("\n").
		append("          FALLING SPEED:\n").
		append("          At the beginning of the round, the tetrimino will fall at 60 frames per second (fps)\n").
		append("          as the player levels up this will speed up the piece  by deducting 20/10 fps from the\n").
		append("          falling  piece, once it  becomes 10 fps, leveling  up  will  deduct only 1 fps from the\n").
		append("          falling piece.\n").
		append("\n").
		append("		                  GAME PHASE\n").
		append("\n").
		append("          The  game  has 2  phases  that consist  of  different  events  that  the player can\n").
		append("          encounter throughout the game. this is:\n").
		append("\n").
		append("          ENDLESS GAMEPLAY:\n").
		append("          In this phase, also known as the normal phase, the player can get a falling random\n").
		append("          tetrimino  on  the  top  center  of  the  board,  once  the  piece  reaches  the  bottom\n").
		append("          side of the board, the  piece will become a static  block and will add to the bottom\n").
		append("          floor of  the  board.  When  the  block  locks  in  place, the  next indicated  tetrimino\n").
		append("          will spawn at the center of the board and will go down.\n").
		append("\n").
		append("          Once  the  player  accumulates  certain  points by  clearing a line,  the  player  will\n").
		append("          enter the gold rush phase.\n").
		append("\n").
		append("          GOLD RUSH:\n").
		append("          All the  blocks on the screen will turn into  gold blocks and will double the points\n").
		append("          during this duration, if the user's fps is above 10, the drop speed of the tetrimino\n").
		append("          will deduct 10 fps to the player's fps. If player fps is below  10 when event activates,\n").
		append("          all the falling pieces will stop moving to give player some mercy at fps 1, since this\n").
		append("          speed is mostly impossible to maintain.\n").
		append("\n").
		append("		                  GOAL OF THE GAME\n").
		append("\n").
		append("          The  goal of  this game  is to  get points  by  placing  12 blocks  horizontally  on the\n").
		append("          board with no gaps. Each line cleared will add 10 multiplied by the level, the points\n").
		append("          will be doubled when the game is in the gold rush phase.\n").
		append("\n").
		append("		                  GAME FEATURES\n").
		append("\n").
		append("          HOLD PIECE:\n").
		append("          The  player  can  hold  a piece  and  place  it outside  the  board, this  piece can  be\n").
		append("          switched and will be convenient to use to save up a major piece. The players can\n").
		append("          toggle \"SHIFT\" to hold a piece. The peice can only be held when the piece is within\n").
		append("          5 blocks form the starting point.\n").
		append("\n").
		append("          NEXT PIECE DISPLAY:\n").
		append("          The player can determine which piece will be next. It  will be shown on the left side\n").
		append("          of the board.\n").
		append("\n").
		append("          MAX DOWN:\n").
		append("          The  player can speed up  the falling  process  by skipping open  spaces and  going\n").
		append("          directly at the  bottom until  it hits something. Can be  triggered by pressing\n").
		append("           \"SPACE.\".\n").
		append("\n").
		append("          ROTATE PIECE:\n").
		append("          The player can rotate the falling piece direction by pressing \"W.\".\n");
		mechanicsDisplay.setText(displayText.toString());//Display it
	}
	
	//Update the scoreBoard
	public static void updateScoreDisplay() {
		StringBuilder displayText = new StringBuilder();
	    	int rank = 1;
	        for (TetrisScore score : GameManager.scoreBoard) { //Handle names and scores using string builder
	        	if(rank==10) {
	        		displayText.append(rank).append(".Lvl: ").append(score.level).append(", ").append(score.playerName).
		            append(" - ").append(score.score).append(" - line ").append(score.line).append("\n");
		            rank++;
	        	} else {
		            displayText.append(rank).append(".  Lvl: ").append(score.level).append(", ").append(score.playerName).
		            append(" - ").append(score.score).append(" - line ").append(score.line).append("\n");
		            rank++;
	        	}
	        }
	        scoreDisplay.setText(displayText.toString()); //Print scores in JTextArea
	    }
	
	//Start the game
	public void startUp() {
		//Reset score
		gm.score = 0;
		//stop background music
		bgMusic.stop();
		
		frame.getContentPane().removeAll(); //remove all the content of this JPanel
		TaskManager tm = new TaskManager(frame, width, height);
		frame.add(tm);  //add new JPanel
		frame.revalidate();
		tm.requestFocusInWindow(); //Set priority of action to TaskManager class
	}
	
	//Close current drawn component
	private void closeWindow() {
		//Set variable to false
		mechanics = false;
		scoreboard = false;
		youWantToExit=false;
		scoreDisplay.setVisible(false);
		mechanicsDisplay.setVisible(false);
		sp.setVisible(false);
		//Make close button not visible
		startButton.setVisible(true);
		scoreButton.setVisible(true);
		settingsButton.setVisible(true);
		exitButton.setVisible(true);
		goBackButton.setVisible(false);
		confirmButton.setVisible(false);
	}
	
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		//Inserting main backdrop
		bgImage = new ImageIcon(getClass().getResource("/BG1.gif")); 
		Image image = bgImage.getImage();
		g.drawImage(image, 0,0, width, height, this);
		
		//Falling coins
		bgImage1 = new ImageIcon(getClass().getResource("/goldenCoin.gif")); 
		Image image1 = bgImage1.getImage();
		g.drawImage(image1, 0,0, width, height, this);
		
		//Logo in the middle
		ImageIcon titleIcon = new ImageIcon(getClass().getResource("/mlogo.png"));
		Image titleImage = titleIcon.getImage();
		g.drawImage(titleImage, 340, 50, 550, 450, this);
		
		//Icons in each buttons
		ImageIcon power = new ImageIcon(getClass().getResource("/power.png"));
		Image powerImage = power.getImage();
		g.drawImage(powerImage, 90, 410, 60, 60, this);
		ImageIcon settings = new ImageIcon(getClass().getResource("/settings.png"));
		Image settingsImage = settings.getImage();
		g.drawImage(settingsImage, 95, 490, 40, 40, this);
		ImageIcon scores = new ImageIcon(getClass().getResource("/score.png"));
		Image scoreImage = scores.getImage();
		g.drawImage(scoreImage, 1130, 490, 40, 40, this);
		ImageIcon exit = new ImageIcon(getClass().getResource("/exit.png"));
		Image exitImage = exit.getImage();
		g.drawImage(exitImage, 1130, 420, 40, 40, this);
		
		//Show this window when How to play is clicked
		if (mechanics) {
			//Main window
			g.setColor(new Color(0x333333));
			g.fillRoundRect(190, 45, 900, 600, 30, 30);
			
			g.setColor(new Color(0xffffff));
			g.setFont(new Font("Impact",Font.PLAIN,50));
			g.drawString("GAME MECHANICS", 480, 100);
			
			mechanicsDisplay.setVisible(true);
			sp.setVisible(true);
			//Make other button disappear and make close visible
			startButton.setVisible(false);
			scoreButton.setVisible(false);
			settingsButton.setVisible(false);
			exitButton.setVisible(false);
			goBackButton.setVisible(true);
		}
		
		//Show this window when score board is clicked
		if (scoreboard) {
			//Main widow for score board
			g.setColor(new Color(0x333333));
			g.fillRoundRect(460, 45, 360, 600, 50, 50);
			g.setColor(new Color(0xe3c500));
			g.fillRoundRect(490, 65, 300, 70, 50, 50);
			
			//Show scores and text
			g.setColor(new Color(0x333333));
			g.setFont(new Font("Impact",Font.PLAIN,50));
			g.drawString("SCORE BOARD", 505, 120);
			g.setColor(new Color(0xe3c500));
			g.setFont(g.getFont().deriveFont(30f));
			g.drawString("Top 10 Highest Scores:", 500, 180);
			
			updateScoreDisplay();
			scoreDisplay.setVisible(true);
			
			//Make other button disappear and make close visible
			startButton.setVisible(false);
			scoreButton.setVisible(false);
			settingsButton.setVisible(false);
			exitButton.setVisible(false);
			goBackButton.setVisible(true);
		}
		if (youWantToExit) {
			//Create a window for confirmation
			g.setColor(Color.RED);
			g.drawRoundRect(459, 344, 362, 302, 50, 50);
			g.setColor(new Color(0x333333));
			g.fillRoundRect(460, 345, 360, 300, 50, 50);
			//Set text confirmation
			g.setFont(new Font("Impact",Font.PLAIN,30));
			g.setColor(Color.WHITE);
			g.drawString("You are about to exit", 520, 390);
			g.drawString("the game!", 580, 420);
			g.setColor(Color.YELLOW);
			g.drawString("(PLEASE CONFIRM)", 540, 480);
			
			//Make other button disappear and make close visible
			startButton.setVisible(false);
			scoreButton.setVisible(false);
			settingsButton.setVisible(false);
			exitButton.setVisible(false);
			confirmButton.setVisible(true);
			goBackButton.setVisible(true);
		}
	}
}

class CustomScrollBarUI extends BasicScrollBarUI {
    
	//Initialize dimension
    private final Dimension d = new Dimension();

    //Button for down scroll on scrollPane
    public JButton createDecreaseButton(int orientation) {
      //Return button size to make it invisible
      return new JButton() {
          private static final long serialVersionUID = -3592643796245558676L; //L represents long literal
          	//Get declared size
            public Dimension getPreferredSize() {
              return d;
            }
          };
    }
    //Button for up scroll on scrollPane
    public JButton createIncreaseButton(int orientation) {
      //Return button size to make it invisible
      return new JButton() {
          private static final long serialVersionUID = 1L; //L is used to recognize 1 digit as long and not int
        //Get declared size
        public Dimension getPreferredSize() {
          return d;
        }
      };
    }
    
    //drag part of scroll pane
    public void paintThumb(Graphics g, JComponent c, Rectangle r) {
      //Transform Graphics to Graphcs2D
      Graphics2D g2 = (Graphics2D) g.create(); //create is to copy context
      //Improve graphics or smoothen
      g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
      Color color = null;
      JScrollBar sb = (JScrollBar) c;
      
      //Draw scroll pane
      if (!sb.isEnabled() || r.width > r.height) {
        return; //If scroll pane is not active don't draw
      } else if (isDragging) { //When clicked
        color = new Color(0x444444); // change color
      } else if (isThumbRollover()) { //Pointed by mouse
        color = Color.LIGHT_GRAY; // change color
      } else { //Show scroll bar
        color = Color.GRAY; // change color
      }
      //Draw scroll bar
      g2.setPaint(color);
      g2.fillRoundRect(r.x, r.y, r.width, r.height, 10, 10);
      g2.setPaint(Color.WHITE);
      g2.drawRoundRect(r.x, r.y, r.width, r.height, 10, 10);
      g2.dispose();
    }
  }
