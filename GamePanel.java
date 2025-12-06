package animate;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

import entity.Entity;
import entity.NPC_OldMan;
import entity.Player;
import object.SuperObject;
import tile.TileManager;

public class GamePanel extends JPanel implements Runnable {

    // Constants for tile size, scale, and screen/world dimensions
    final int originalTileSize = 16;
    final int scale = 3;

    public final int tileSize = originalTileSize * scale;
    public final int maxScreenCol = 16;
    public final int maxScreenRow = 16;
    public final int screenWidth = tileSize * maxScreenCol;
    public final int screenHeight = tileSize * maxScreenRow;
    public final int maxWorldCol = 50;
    public final int maxWorldRow = 50;
    public final int worldWidth = tileSize * maxWorldCol;
    public final int worldHeight = tileSize * maxWorldRow;
    
    int FPS = 60;
    
    // System components
    public TileManager tileM = new TileManager(this);
    public KeyHandler keyH = new KeyHandler(this);
    public MouseHandler mouseH = new MouseHandler(this);
    Sound music = new Sound();
    Sound se = new Sound();
    public CollisionChecker oChecker = new CollisionChecker(this);
    public AssetSetter aSetter = new AssetSetter(this);
    public UI ui = new UI(this);
    Thread gameThread;
    
    // Entities and objects
    public Player player = new Player(this, keyH);
    public SuperObject obj[] = new SuperObject[10];
    public Entity npc[] = new Entity[10];
    
    
    // Game states
    public int gameState;
    public final int playState = 1;
    public final int pauseState = 2;
    public final int dialogueState = 3;
	public int titleState;
	public int maxWorldX;
	public int maxWorldY;
    
    
    public GamePanel() {
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        this.addMouseListener(mouseH);
        this.addMouseMotionListener(mouseH);
        this.setFocusable(true);
    }
    
    
    
    // Setup game with initial objects and NPCs
    public void setupGame() {
        aSetter.setObject();
        aSetter.setNPC();
        gameState = playState;
    }

    // Start the game thread
    public void startGameThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    // Game loop
    public void run() {
        double drawInterval = 1000000000 / FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;
        long timer = 0;
        int drawCount = 0;

        while (gameThread != null) {
            currentTime = System.nanoTime();

            delta += (currentTime - lastTime) / drawInterval;
            timer += (currentTime - lastTime);
            lastTime = currentTime;

            if (delta >= 1) {
                update();
                repaint();
                delta--;
                drawCount++;
            }

            if (timer >= 1000000000) {
                System.out.println("FPS:" + drawCount);
                drawCount = 0;
                timer = 0;
            }
        }
    }
    
    public void handleMenuInput() {

        // MOUSE CLICK
        if (mouseH.mousePressed) {

            // NEW GAME
            if (mouseH.mouseY > ui.newGameY - ui.btnHeight &&
                mouseH.mouseY < ui.newGameY) {
                setupGame();
                gameState = playState;
            }

            // LOAD GAME
            else if (mouseH.mouseY > ui.loadGameY - ui.btnHeight &&
                     mouseH.mouseY < ui.loadGameY) {
                setupGame();
                gameState = playState;
            }

            // QUIT
            else if (mouseH.mouseY > ui.quitY - ui.btnHeight &&
                     mouseH.mouseY < ui.quitY) {
                System.exit(0);
            }
        }
    }


    // Update game logic
    public void update() {
    	if (gameState == titleState) {
    	    handleMenuInput();
    	    return;
    	}

    	
        if (gameState == playState) {
            // Update player
            player.update();

            // Update NPCs
            for (int i = 0; i < npc.length; i++) {
                if (npc[i] != null) {
                    npc[i].update();
                }
            }
        }
        if (gameState == pauseState) {
            // Logic for pause state
        }    
    }
    
    

    // Render the game components
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        
        // Debugging draw time
        long drawStart = 0;
        if (keyH.checkDrawTime == true) {
            drawStart = System.nanoTime();
        }

        // Draw tiles
        tileM.draw(g2);
        
        // Draw objects
        for (int i = 0; i < obj.length; i++) {
            if (obj[i] != null) {
                obj[i].draw(g2, this);
            }
        }

        // Draw NPCs
        for (int i = 0; i < npc.length; i++) {
            if (npc[i] != null) {
                npc[i].draw(g2);
            }
        }

        // Draw player
        player.draw(g2);

        // Draw UI
        ui.draw(g2);

        // Display draw time if requested
        if (keyH.checkDrawTime == true) {
            long drawEnd = System.nanoTime();
            long passed = drawEnd - drawStart;
            g2.setColor(Color.white);
            g2.drawString("Draw Time: " + passed, 10, 400);
            System.out.println("Draw Time: " + passed);
        }

        g2.dispose();
    }
    
    // Play background music
    public void playMusic(int i) {
        music.setFile(i);
        music.play();
        music.loop();
    }

    // Stop background music
    public void stopMusic() {
        music.stop();
    }

    // Play sound effect
    public void playSE(int i) {
        music.setFile(i);
        music.play();
    }
}
