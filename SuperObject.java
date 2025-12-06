package object;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import animate.GamePanel;
import animate.UtilityTool;

public class SuperObject {
    // BufferedImage to store the object's image
    public BufferedImage image, image2, image3;
    // Name of the object
    public String name;
    // Flag to indicate whether the object has collision
    public boolean collision = false;
    // Position of the object in the game world
    public int worldX, worldY;
    // Rectangle representing the solid area of the object
    public Rectangle solidArea = new Rectangle(0, 0, 40, 48);
    // Default values for the solid area
    public int solidAreaDefaultX = 0;
    public int solidAreaDefaultY = 0;
    // Utility tool for image scaling
    UtilityTool uTool = new UtilityTool();

    /**
     * Draw the object on the graphics context provided by the GamePanel.
     * 
     * @param g2 Graphics2D object to draw on
     * @param gp Reference to the GamePanel
     */
    public void draw(Graphics2D g2, GamePanel gp) {
        // Calculate the screen coordinates of the object
        int screenX = worldX - gp.player.worldX + gp.player.screenX;
        int screenY = worldY - gp.player.worldY + gp.player.screenY;

        // Check if the object is within the visible screen area
        if (worldX + gp.tileSize > gp.player.worldX - gp.player.screenX &&
            worldX - gp.tileSize < gp.player.worldX + gp.player.screenX &&
            worldY + gp.tileSize > gp.player.worldY - gp.player.screenY &&
            worldY - gp.tileSize < gp.player.worldY + gp.player.screenY) {

            // Draw the object on the screen
            g2.drawImage(image, screenX, screenY, gp.tileSize, gp.tileSize, null);
        }
    }
}
