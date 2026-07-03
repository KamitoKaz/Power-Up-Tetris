package FinalProject;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class PowerUpTetris{
	public static void main(String[]args){
		
		JFrame window = new JFrame("Power-Up Tetris"); //Main window
		ImageIcon icon = new ImageIcon(PowerUpTetris.class.getResource("/mlogo.png")); //Initializing icon for the game
		final int width = 1280; //Setting width
		final int height = 720; //Setting height
		window.setIconImage(icon.getImage()); //Inserting the icon into the window (JFrame)
		window.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE); //Set exit on close
		window.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				showExitConfirmation(window);
			}
		});
		window.setResizable(false); //Set window to fixed size and cannot be change by the user 
		window.setSize(width, height); // Setting the size of window (JFrame)
		
		StartUpMenu sm = new StartUpMenu(window, width, height); // Setting start-up window
		
		window.add(sm); //Adding start-up menu to the JFrame
		window.setVisible(true); //Make the window visible
		window.setLocationRelativeTo(null); //Set the window in the middle of the screen
		
	}
	private static void showExitConfirmation(JFrame window) {
		KeyBindings.pauseKey = true;
        int response = JOptionPane.showConfirmDialog(
            window,
            "Are you sure you want to exit the application?",
            "Exit Confirmation",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        if (response == JOptionPane.YES_OPTION) {
            System.exit(0); // Exit the application
        }
    }
}