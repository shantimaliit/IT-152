package object;

import java.io.IOException;

import javax.imageio.ImageIO;

import animate.GamePanel;

public class OBJ_Key extends SuperObject {
    // Reference to the GamePanel
    GamePanel gp;

    // Constructor for OBJ_Key
    public OBJ_Key(GamePanel gp) {
        this.gp = gp;

        // Set the object name
        name = "REDGEM";
        try {
            // Load the key image
            image = ImageIO.read(getClass().getResourceAsStream("/objects/REDGEM.png"));
            // Scale the image to the tile size
            uTool.scaleImage(image, gp.tileSize, gp.tileSize);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
