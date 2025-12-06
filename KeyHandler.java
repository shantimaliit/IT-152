package animate;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {
	
    // Reference to the GamePanel
	GamePanel gp;

    // Boolean flags to track key states
	public boolean upPressed, downPressed, leftPressed, rightPressed, enterPressed;

    // Debugging flag for checking draw time
	boolean checkDrawTime = false;

    // Constructor takes a GamePanel reference
	public KeyHandler(GamePanel gp) {
		this.gp = gp;
	}	
	
    // Unused method for keyTyped event
	@Override
	public void keyTyped(KeyEvent e) {
		
	}

    // Handling key press events
	
	@Override
	public void keyPressed(KeyEvent e) {
	    int code = e.getKeyCode();

	    // === TITLE SCREEN KEY NAVIGATION ===
	    if (gp.gameState == gp.titleState) {
	        if (code == KeyEvent.VK_W) {
	            gp.ui.menuCommandNum--;
	            if (gp.ui.menuCommandNum < 0) gp.ui.menuCommandNum = 2;
	        }
	        if (code == KeyEvent.VK_S) {
	            gp.ui.menuCommandNum++;
	            if (gp.ui.menuCommandNum > 2) gp.ui.menuCommandNum = 0;
	        }
	        if (code == KeyEvent.VK_ENTER) {
	            gp.ui.selectMenuOption();
	        }
	        return; // stop here so it doesn't affect play state
	    }

	    // === PLAY STATE KEYS ===
	    if (gp.gameState == gp.playState) {
	        if(code == KeyEvent.VK_W) upPressed = true;
	        if(code == KeyEvent.VK_S) downPressed = true;
	        if(code == KeyEvent.VK_A) leftPressed = true;
	        if(code == KeyEvent.VK_D) rightPressed = true;
	        if(code == KeyEvent.VK_P) gp.gameState = gp.pauseState;
	        if(code == KeyEvent.VK_ENTER) enterPressed = true;
	        if(code == KeyEvent.VK_T) checkDrawTime = !checkDrawTime;
	    }

	    // === PAUSE STATE ===
	    else if (gp.gameState == gp.pauseState) {
	        if(code == KeyEvent.VK_P) gp.gameState = gp.playState;
	    }

	    // === DIALOGUE STATE ===
	    else if (gp.gameState == gp.dialogueState) {
	        if(code == KeyEvent.VK_ENTER) gp.gameState = gp.playState;
	    }
	


		
        // Handling key events in the play state
		if(gp.gameState == gp.playState) {
			if(code == KeyEvent.VK_W) {
				upPressed = true;
			}
			if(code == KeyEvent.VK_S) {
				downPressed = true;
			}
			if(code == KeyEvent.VK_A) {
				leftPressed = true;
			}
			if(code == KeyEvent.VK_D) {
				rightPressed = true;
			}
			if(code == KeyEvent.VK_P) {
				// Pause the game when 'P' is pressed
				gp.gameState = gp.pauseState;
			}
			if(code == KeyEvent.VK_ENTER) {
				enterPressed = true;
			}
			
            // Debugging: Toggle draw time check
			if(code == KeyEvent.VK_T) {
				checkDrawTime = !checkDrawTime;
			}
		}
		// Handling key events in the pause state
		else if(gp.gameState == gp.pauseState) {
			if(code == KeyEvent.VK_P) {
				// Resume the game when 'P' is pressed
				gp.gameState = gp.playState;
			}
			
		}
		// Handling key events in the dialogue state
		else if(gp.gameState == gp.dialogueState) {
			if(code == KeyEvent.VK_ENTER) {
				// Continue the game when 'Enter' is pressed
				gp.gameState = gp.playState;
			}			
		}
	}

    // Handling key release events
	@Override
	public void keyReleased(KeyEvent e) {
		int code = e.getKeyCode();
		
        // Resetting movement flags when keys are released
		if(code == KeyEvent.VK_W) {
			upPressed = false;
		}
		if(code == KeyEvent.VK_S) {
			downPressed = false;
		}
		if(code == KeyEvent.VK_A) {
			leftPressed = false;
		}
		if(code == KeyEvent.VK_D) {
			rightPressed = false;
		}
	}
}
