package animate;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

public class UtilityTool {
    
    // Utility class for common image manipulation tasks
    
    // Scale the given image to the specified width and height
    public static BufferedImage scaleImage(BufferedImage original, int width, int height) {
        
        // Create a new BufferedImage with the specified dimensions
        BufferedImage scaledImage = new BufferedImage(width, height, original.getType());
        
        // Get the Graphics2D object to draw on the new image
        Graphics2D g2 = scaledImage.createGraphics();
        
        // Draw the original image on the new image with the specified width and height
        g2.drawImage(original, 0, 0, width, height, null);
        
        // Release system resources associated with Graphics2D object
        g2.dispose();
        
        return scaledImage;
    }
}
