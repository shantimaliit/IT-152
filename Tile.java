package tile;

import java.awt.image.BufferedImage;

/**
 * Tile class represents a basic unit of the game world.
 * It contains an image for graphical representation and a flag indicating collision.
 */
public class Tile {
    // BufferedImage to store the tile's image
    public BufferedImage image;
    // Flag to indicate whether the tile has collision
    public boolean collision = false;
}
