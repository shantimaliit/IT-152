package animate;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;

import object.OBJ_Key;

public class UI {

    int btnWidth = 250;
    int btnHeight = 60;

    int newGameY = 240;
    int loadGameY = 320;
    int quitY = 400;

    GamePanel gp;
    Graphics2D g2;
    Font arial_40, arial_80B;
    BufferedImage hear_full, heart_half, heart_empty;
    BufferedImage keyImage;
    public boolean messageOn = false;
    public String message = "";
    int messageCounter = 0;
    public boolean gameFinished = false;
    public String currentDialogue = "";
    public int menuCommandNum = 0; // 0=new game, 1=load game, 2=quit

    public UI(GamePanel gp) {
        this.gp = gp;

        arial_40 = new Font("Arial", Font.PLAIN, 40);
        arial_80B = new Font("Arial", Font.BOLD, 80);
        OBJ_Key key = new OBJ_Key(gp);
        keyImage = key.image;
    }
    
    //CREATE HUD OBJECT
    
    

    // Draw title screen
    public void drawTitleScreen(Graphics2D g2) {
        g2.setColor(Color.black);
        g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

        g2.setFont(arial_80B);
        g2.setColor(Color.white);

        // TITLE
        String text = "ENGKANTO";
        int x = getXforCenteredText(text);
        int y = gp.tileSize * 3;
        g2.drawString(text, x, y);

        // Draw buttons
        drawMenuButton(g2, "NEW GAME", newGameY, 0);
        drawMenuButton(g2, "LOAD GAME", loadGameY, 1);
        drawMenuButton(g2, "QUIT", quitY, 2);
    }

    // Draw a single menu button
    public void drawMenuButton(Graphics2D g2, String text, int y, int index) {
        int x = gp.screenWidth / 2 - btnWidth / 2;

        // Mouse hover detection
        boolean hovered = gp.mouseH.mouseX > x &&
                gp.mouseH.mouseX < x + btnWidth &&
                gp.mouseH.mouseY > y &&
                gp.mouseH.mouseY < y + btnHeight;

        // Highlight if hovered or selected
        if (hovered || menuCommandNum == index) {
            g2.setColor(Color.yellow);

            // Draw arrow for keyboard selection
            if (menuCommandNum == index) {
                int arrowX = x - 50;
                int arrowY = y + btnHeight / 2 - 10;
                g2.fillPolygon(
                        new int[]{arrowX, arrowX + 30, arrowX},
                        new int[]{arrowY, arrowY + 15, arrowY + 30}, 3);
            }
        } else {
            g2.setColor(Color.white);
        }

        g2.setFont(arial_40);
        int textX = getXforCenteredText(text);
        g2.drawString(text, textX, y + btnHeight - 15);
    }

    // Update menu selection by keyboard
    public void updateMenuSelection(int keyCode) {
        if (keyCode == KeyEvent.VK_W) {
            menuCommandNum--;
            if (menuCommandNum < 0) menuCommandNum = 2;
        }
        if (keyCode == KeyEvent.VK_S) {
            menuCommandNum++;
            if (menuCommandNum > 2) menuCommandNum = 0;
        }
        if (keyCode == KeyEvent.VK_ENTER) {
            selectMenuOption();
        }
    }

    // Execute menu action
    public void selectMenuOption() {
        switch(menuCommandNum) {
            case 0: gp.setupGame(); gp.gameState = gp.playState; break;
            case 1: gp.setupGame(); gp.gameState = gp.playState; break;
            case 2: System.exit(0); break;
        }
    }

 // Check if the player clicked on a menu button
    public void checkMenuClick(int mouseX, int mouseY) {
        int x = gp.screenWidth / 2 - btnWidth / 2;

        // NEW GAME
        if (mouseX > x && mouseX < x + btnWidth &&
            mouseY > newGameY && mouseY < newGameY + btnHeight) {
            menuCommandNum = 0;
            selectMenuOption();
        }

        // LOAD GAME
        if (mouseX > x && mouseX < x + btnWidth &&
            mouseY > loadGameY && mouseY < loadGameY + btnHeight) {
            menuCommandNum = 1;
            selectMenuOption();
        }

        // QUIT
        if (mouseX > x && mouseX < x + btnWidth &&
            mouseY > quitY && mouseY < quitY + btnHeight) {
            menuCommandNum = 2;
            selectMenuOption();
        }
    }

 // Display a temporary message on the screen
    public void showMessage(String text) {
        message = text;
        messageOn = true;
        messageCounter = 0;
    }


    // Draw UI elements
    public void draw(Graphics2D g2) {
        this.g2 = g2;

        // Game finished
        if (gameFinished) {
            g2.setFont(arial_40);
            g2.setColor(Color.white);

            String text = "You found the treasure!";
            int textLength = (int) g2.getFontMetrics().getStringBounds(text, g2).getWidth();
            int x = gp.screenWidth / 2 - textLength / 2;
            int y = gp.screenHeight / 2 - (gp.tileSize * 3);
            g2.drawString(text, x, y);

            g2.setFont(arial_80B);
            g2.setColor(Color.yellow);
            text = "Congratulations!";
            textLength = (int) g2.getFontMetrics().getStringBounds(text, g2).getWidth();
            x = gp.screenWidth / 2 - textLength / 2;
            y = gp.screenHeight / 2 + (gp.tileSize * 2);
            g2.drawString(text, x, y);

            gp.gameThread = null;
            return;
        }

        // Draw key counter
        g2.setFont(arial_40);
        g2.setColor(Color.white);
        g2.drawImage(keyImage, gp.tileSize / 2, gp.tileSize / 2, gp.tileSize, gp.tileSize, null);
        g2.drawString("x " + gp.player.hasKey, 74, 65);

        // Draw messages
        if (messageOn) {
            g2.setFont(g2.getFont().deriveFont(30F));
            g2.drawString(message, gp.tileSize / 2, gp.tileSize * 5);

            messageCounter++;
            if (messageCounter > 120) {
                messageCounter = 0;
                messageOn = false;
            }
        }

        // Draw according to game state
        if (gp.gameState == gp.titleState) {
            drawTitleScreen(g2);
        }
        if (gp.gameState == gp.pauseState) {
            drawPauseScreen();
        }
        if (gp.gameState == gp.dialogueState) {
            drawDialogueScreen();
        }
    }

    // Draw pause screen
    public void drawPauseScreen() {
        g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 40F));
        String text = "PAUSED";
        int x = getXforCenteredText(text);
        int y = gp.screenHeight / 2;
        g2.drawString(text, x, y);
    }

    // Draw dialogue screen
    public void drawDialogueScreen() {
        int x = gp.tileSize * 2;
        int y = gp.tileSize / 2;
        int width = gp.screenWidth - (gp.tileSize * 4);
        int height = gp.tileSize * 4;
        drawSubWindow(x, y, width, height);

        g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 28F));
        x += gp.tileSize;
        y += gp.tileSize;

        for (String line : currentDialogue.split("\n")) {
            g2.drawString(line, x, y);
            y += 40;
        }
    }

    // Draw a semi-transparent window
    public void drawSubWindow(int x, int y, int width, int height) {
        Color c = new Color(0, 0, 0, 210);
        g2.setColor(c);
        g2.fillRoundRect(x, y, width, height, 35, 35);

        c = new Color(255, 255, 255);
        g2.setColor(c);
        g2.setStroke(new BasicStroke(5));
        g2.drawRoundRect(x + 5, y + 5, width - 10, height - 10, 25, 25);
    }

    // Get X coordinate to center text
    public int getXforCenteredText(String text) {
        int length = (int) g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        return gp.screenWidth / 2 - length / 2;
    }
}
