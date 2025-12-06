package object;

import java.io.IOException;

import javax.imageio.ImageIO;

import animate.GamePanel;

public class OBJ_Door extends SuperObject {
    // Reference to the GamePanel
	GamePanel gp;

    // Constructor for OBJ_Door
	public OBJ_Door(GamePanel gp) {
		this.gp = gp;
		
        // Set the object name
		name = "Door";
		try {
            // Load the door image
			image = ImageIO.read(getClass().getResourceAsStream("/objects/door.png"));
            // Scale the image to the tile size
			uTool.scaleImage(image, gp.tileSize, gp.tileSize);
			
		} catch (IOException e) {
			e.printStackTrace();
		}
        // Enable collision for the door
		collision = true;
	}
}
