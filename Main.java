package animate;

import javax.swing.JFrame;

public class Main {

    public static void main(String[] args) {
        // Create a new JFrame window
        JFrame window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setTitle("Engkanto");

        // Create a new GamePanel
        GamePanel gamePanel = new GamePanel();

        // Add the GamePanel to the content pane of the JFrame
        window.getContentPane().add(gamePanel);

        // Adjust the size of the JFrame to fit the components
        window.pack();

        // Center the JFrame on the screen
        window.setLocationRelativeTo(null);

        // Make the JFrame visible
        window.setVisible(true);

        // Setup the initial game state and start the game thread
        gamePanel.gameState = gamePanel.titleState;
        gamePanel.startGameThread();

    }
}
