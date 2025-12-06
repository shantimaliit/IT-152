package object;

import java.io.IOException;

import javax.imageio.ImageIO;

import animate.GamePanel;

public class OBJ_Boots extends SuperObject {
	
    // Reference to the GamePanel
	GamePanel gp;
	
    // Constructor for OBJ_Boots
    public OBJ_Boots(GamePanel gp) {
        this.gp = gp;
		
        // Set the object name
        name = "Boots";
		
        try {
            // Load the boots image
            image = ImageIO.read(getClass().getResourceAsStream("/objects/boots.png"));
            // Scale the image to the tile size
            uTool.scaleImage(image, gp.tileSize, gp.tileSize);
			
        } catch (IOException e) {
            e.printStackTrace();
        }		
    }
}
