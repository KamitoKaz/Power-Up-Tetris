package FinalProject;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyBindings implements KeyListener{
	//Instantiating needed variable types
	public static boolean upKey, downKey, leftKey, rightKey, spaceKey, pauseKey, holdKey;
	
	//Must declared method but not to be used
	@Override
	public void keyTyped(KeyEvent e) {}
	@Override
	public void keyPressed(KeyEvent e) {
		// TODO Auto-generated method stub
		int code = e.getKeyCode();
		
		if (code == KeyEvent.VK_SPACE) {
			spaceKey= true;
		}
		if (code == KeyEvent.VK_W) {
			upKey = true;
			}
		if (code == KeyEvent.VK_S) {
			downKey = true;
			}
		if (code == KeyEvent.VK_A) {
			leftKey = true;
			}
		if (code == KeyEvent.VK_D) {
			rightKey = true;
			}
		if (code == KeyEvent.VK_SHIFT) {
			holdKey = true;
		}
		if (code == KeyEvent.VK_ESCAPE) {
			if (pauseKey) {
				pauseKey = false;
				} else {
					pauseKey = true;
				}
		}
	}
	//Must declared method but not to be used
	@Override
	public void keyReleased(KeyEvent e) {
		
	}
}
