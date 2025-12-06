package object;

import java.io.IOException;

import javax.imageio.ImageIO;

import animate.GamePanel;

public class OBJ_Chest extends SuperObject {
    // Reference to the GamePanel
	GamePanel gp;
	
    // Constructor for OBJ_Chest
	public OBJ_Chest(GamePanel gp) {
		this.gp = gp;
		
        // Set the object name
		name = "Chest";
		try {
            // Load the chest image
			image = ImageIO.read(getClass().getResourceAsStream("/objects/chest.png"));
            // Scale the image to the tile size
			uTool.scaleImage(image, gp.tileSize, gp.tileSize);
			
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
