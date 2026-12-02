import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;


// SpaceInvaders Game Class
public class SpaceInvaders extends JPanel implements ActionListener, KeyListener {
    int tileSize = 32;
    int rows = 16;
    int columns = 16;
    int boardWidth;
    int boardHeight;
    Image shipImg;
    Image alienImg;
    Image alienCyanImg;
    Image alienMagentaImg;
    Image alienYellowImg;
    ArrayList<Image> alienImgArray;
    int shipWidth;
    int shipHeight;
    int shipX;
    int shipY;
    int shipVelocityX;
    Block ship;
    ArrayList<Block> alienArray;
    int alienWidth;
    int alienHeight;
    int alienX;
    int alienY;
    int alienRows;
    int alienColumns;
    int alienCount;
    int alienVelocityX;
    ArrayList<Block> bulletArray;
    int bulletWidth;
    int bulletHeight;
    int bulletVelocityY;
    Timer gameLoop;
    boolean gameOver;
    int score;
    Image backgroundImg;
    JButton pauseButton; // Add a button for pausing the game
    boolean isPaused = false; // Track whether the game is paused
    Image pauseButtonImg = new ImageIcon(this.getClass().getResource("./pauseButton.png")).getImage();
    int lives;
    int currentLevel;
    Image heartFilledImg;
    Image heartEmptyImg;
    JButton restartButton;
    JButton levelSelectButton;
    JButton mainMenuButton;


    // Inner Block class to represent ships, aliens, and bullets
    class Block {
        int x, y, width, height;
        Image img;
        boolean alive = true; // Only relevant for aliens
        boolean used = false; // Only relevant for bullets


        Block(int x, int y, int width, int height, Image img) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.img = img;
        }
    }


    SpaceInvaders() {
        this.boardWidth = this.tileSize * this.columns;
        this.boardHeight = this.tileSize * this.rows;
        this.shipWidth = this.tileSize * 2;
        this.shipHeight = this.tileSize;
        this.shipX = this.tileSize * this.columns / 2 - this.tileSize;
        this.shipY = this.tileSize * this.rows - this.tileSize * 2;
        this.shipVelocityX = this.tileSize;
        this.alienWidth = this.tileSize * 2;
        this.alienHeight = this.tileSize;
        this.alienX = this.tileSize;
        this.alienY = this.tileSize;
        this.alienRows = 2;
        this.alienColumns = 3;
        this.alienCount = 0;
        this.alienVelocityX = 1;
        this.bulletWidth = this.tileSize / 8;
        this.bulletHeight = this.tileSize / 2;
        this.bulletVelocityY = -10;
        this.gameOver = false;
        this.score = 0;
        this.setPreferredSize(new Dimension(this.boardWidth, this.boardHeight));
        this.setBackground(Color.black);
        this.setFocusable(true);
        this.addKeyListener(this);
        this.shipImg = new ImageIcon(this.getClass().getResource("./ownship.png")).getImage();
        this.alienImg = new ImageIcon(this.getClass().getResource("./alien.png")).getImage();
        this.alienCyanImg = new ImageIcon(this.getClass().getResource("./alien-cyan.png")).getImage();
        this.alienMagentaImg = new ImageIcon(this.getClass().getResource("./alien-magenta.png")).getImage();
        this.alienYellowImg = new ImageIcon(this.getClass().getResource("./alien-yellow.png")).getImage();
        this.backgroundImg = new ImageIcon(this.getClass().getResource("./background.png")).getImage();
        this.alienImgArray = new ArrayList<>();
        this.alienImgArray.add(this.alienImg);
        this.alienImgArray.add(this.alienCyanImg);
        this.alienImgArray.add(this.alienMagentaImg);
        this.alienImgArray.add(this.alienYellowImg);
        this.ship = new Block(this.shipX, this.shipY, this.shipWidth, this.shipHeight, this.shipImg);
        this.alienArray = new ArrayList<>();
        this.bulletArray = new ArrayList<>();
        this.gameLoop = new Timer(16, this);
        this.createAliens();
        this.gameLoop.start();
        this.lives = 3; // Initialize lives
        this.currentLevel = 1; // Start at level 1
        this.heartFilledImg = new ImageIcon(this.getClass().getResource("./heart_filled.png")).getImage();
        this.heartEmptyImg = new ImageIcon(this.getClass().getResource("./heart_empty.png")).getImage();
        this.setPreferredSize(new Dimension(this.boardWidth, this.boardHeight));
        int heartSize = 40;
        Image scaledPauseButtonImg = pauseButtonImg.getScaledInstance(heartSize, heartSize, Image.SCALE_SMOOTH);
        boolean inLevelSelection = false;


// Create the button with the scaled image
pauseButton = new JButton(new ImageIcon(scaledPauseButtonImg));
pauseButton.setPreferredSize(new Dimension(heartSize, heartSize)); // Set the preferred size
pauseButton.setBorderPainted(false);
pauseButton.setContentAreaFilled(false);
pauseButton.setFocusPainted(true);
pauseButton.setBounds(this.boardWidth - heartSize - 10, 10, heartSize, heartSize); // Position it with some padding
pauseButton.addActionListener(e -> togglePause());
this.setLayout(null); // Set layout to null to allow absolute positioning
this.add(pauseButton); // Add the button to the panel
   
        // Initialize the buttons for the game over screen
restartButton = new JButton("Restart");
levelSelectButton = new JButton("Level");
mainMenuButton = new JButton("Exit");


// Define button width and spacing
int buttonWidth = 150;
int buttonHeight = 40;
int spacing = 20; // Space between buttons


// Calculate total width of buttons and spacing
int totalWidth = (buttonWidth * 3) + (spacing * 2); // 3 buttons + 2 spaces


// Calculate starting X position to center the buttons
int startX = (this.boardWidth - totalWidth) / 2;


// Set button styles
for (JButton button : new JButton[]{restartButton, levelSelectButton, mainMenuButton}) {
    button.setFont(new Font("Arial", Font.BOLD, 16)); // Set font
    button.setBackground(Color.lightGray); // Set background color
    button.setForeground(Color.black); // Set text color
    button.setFocusPainted(false); // Remove focus border
    button.setBorder(BorderFactory.createEmptyBorder()); // Remove default border
}


// Set button bounds (x, y, width, height)
restartButton.setBounds(startX, this.boardHeight / 2 + 60, buttonWidth, buttonHeight);
levelSelectButton.setBounds(startX + buttonWidth + spacing, this.boardHeight / 2 + 60, buttonWidth, buttonHeight);
mainMenuButton.setBounds(startX + 2 * (buttonWidth + spacing), this.boardHeight / 2 + 60, buttonWidth, buttonHeight);


// Add action listeners to buttons
restartButton.addActionListener(e -> restartGame());
levelSelectButton.addActionListener(e -> goToLevelSelect());
mainMenuButton.addActionListener(e -> goToMainMenu());


// Add buttons to the panel
this.add(restartButton);
this.add(levelSelectButton);
this.add(mainMenuButton);
    }


// Method to restart the game
private void restartGame() {
    this.lives = 3; // Reset lives
    this.score = 0; // Reset score
    this.gameOver = false; // Reset game over state
    this.restartLevel(); // Restart the level
    this.gameLoop.start(); // Start the game loop
    this.repaint(); // Repaint the panel
}
private void goToLevelSelect() {
    App.showLevelMenu(); // Show level menu
    this.restartLevel(); // Restart the level
    this.gameOver = false; // Reset game over state
    this.gameLoop.start(); // Start the game loop
    this.repaint(); // Repaint the panel
    this.lives = 3; // Reset lives
    this.score = 0; // Reset score
}

private void goToMainMenu() {
    // Optionally, you can show a confirmation dialog before exiting
    int response = JOptionPane.showConfirmDialog(this, "Are you sure you want to exit?", "Confirm Exit", JOptionPane.YES_NO_OPTION);
    if (response == JOptionPane.YES_OPTION) {
        System.exit(0); // Exit the application
    }
}


    // Method to handle pause and resume
    private void togglePause() {
        if (isPaused) {
            gameLoop.start(); // Resume the game
            pauseButton.setText("Pause"); // Change button text back to "Pause"
        } else {
            gameLoop.stop(); // Pause the game
            pauseButton.setText("Resume"); // Change button text to "Resume"
        }
        isPaused = !isPaused; // Toggle the paused state
        repaint(); // Repaint the panel to show the pause screen
    }


    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // Draw the game elements (background, aliens, ship, bullets)
        g.drawImage(this.backgroundImg, 0, 0, this.boardWidth, this.boardHeight, null);
        this.draw(g); // Draw the ship, aliens, bullets, etc.
        
        // Draw lives (if needed)
        int heartSize = 32; // Size of the heart images
        int heartSpacing = 10; // Spacing between hearts
        for (int i = 0; i < 3; i++) {
            Image heartImg = (i < lives) ? heartFilledImg : heartEmptyImg;
            g.drawImage(heartImg, (this.boardWidth / 2) - (heartSize * 3 + heartSpacing * 2) / 2 + (heartSize + heartSpacing) * i, 10, heartSize, heartSize, null);
        }
        
        // If the game is paused, draw the overlay and pause text
        if (isPaused) {
            // Draw the semi-transparent dark overlay on top of everything
            g.setColor(new Color(0, 0, 0, 150)); // Semi-transparent overlay
            g.fillRect(0, 0, this.boardWidth, this.boardHeight);
        
            // Draw the "PAUSED" text
            g.setColor(Color.white);
            g.setFont(new Font("Arial", Font.BOLD, 48));
            String pauseText = "PAUSED";
            FontMetrics fm = g.getFontMetrics();
            int textWidth = fm.stringWidth(pauseText);
            int textHeight = fm.getHeight();
        
            // Draw the pause text centered
            g.drawString(pauseText, (this.boardWidth - textWidth) / 2, (this.boardHeight - textHeight) / 2);
        }
        
        // If the game is over, draw the "Game Over" screen and buttons
        if (gameOver) {
            // Draw semi-transparent dark overlay for Game Over screen
            g.setColor(new Color(0, 0, 0, 150));
            g.fillRect(0, 0, this.boardWidth, this.boardHeight);
           
            // Draw "Game Over" text
            g.setColor(Color.white);
            g.setFont(new Font("Arial", Font.BOLD, 48));
            int space = 40; // Space between texts
            g.drawString("GAME OVER", this.boardWidth / 2 - 150, this.boardHeight / 2 - space);
           
            // Draw "Final Score" text
            g.setFont(new Font("Arial", Font.PLAIN, 32));
            g.drawString("Final Score: " + this.score, this.boardWidth / 2 - 100, this.boardHeight / 2);
           
            // Show the buttons on the Game Over screen
            restartButton.setVisible(true);
            levelSelectButton.setVisible(true);
            mainMenuButton.setVisible(true);
            
            // Hide the pause button when game is over
            pauseButton.setVisible(false);
        } else {
            // Hide the buttons when the game is not over
            restartButton.setVisible(false);
            levelSelectButton.setVisible(false);
            mainMenuButton.setVisible(false);
            
            // Show the pause button when game is not over
            pauseButton.setVisible(true);
        }
    }
    


public void draw(Graphics g) {
    g.drawImage(this.ship.img, this.ship.x, this.ship.y, this.ship.width, this.ship.height, null);


    for (Block alien : this.alienArray) {
        if (alien.alive) {
            g.drawImage(alien.img, alien.x, alien.y, alien.width, alien.height, null);
        }
    }
   
    g.setColor(Color.white); // Set bullet color
    for (Block bullet : this.bulletArray) {
        if (!bullet.used) {
            g.fillRect(bullet.x, bullet.y, bullet.width, bullet.height); // Draw the bullet
        }
    }


    // Only draw the score if the game is not over
    if (!this.gameOver) {
        g.setFont(new Font("Arial", Font.PLAIN, 32));
        g.drawString(String.valueOf(this.score), 10, 35);
    }
}


public void move() {
    // Move aliens
    for (Block alien : this.alienArray) {
        if (alien.alive) {
            alien.x += this.alienVelocityX;
            if (alien.x + alien.width >= this.boardWidth || alien.x <= 0) {
                this.alienVelocityX *= -1;
                alien.x += this.alienVelocityX * 2;


                for (Block otherAlien : this.alienArray) {
                    otherAlien.y += this.alienHeight;
                }
            }


            // Check if the alien has reached the ship
            if (alien.y + alien.height >= this.ship.y) {
                alien.alive = false; // Mark the alien as dead
                this.lives--; // Decrease lives


                // Check if all lives are lost
                if (this.lives < 1) {
                    this.lives = 0; // Ensure lives do not go below zero
                    this.gameOver = true; // End the game if no lives left
                } else {
                    // Restart the level but keep the current level
                    this.restartLevel();
                }
                return; // Exit the method to prevent further processing
            }
        }
    }


    // Move bullets
    for (Block bullet : this.bulletArray) {
        if (!bullet.used) {
            bullet.y += this.bulletVelocityY; // Move bullet upwards
        }
    }


    // Remove bullets that are used or out of bounds
    this.bulletArray.removeIf(bullet -> bullet.used || bullet.y < 0);


    // Check for bullet collisions with aliens
    for (Block bullet : this.bulletArray) {
        if (!bullet.used) {
            for (Block alien : this.alienArray) {
                if (alien.alive && detectCollision(bullet, alien)) {
                    bullet.used = true; // Mark bullet as used
                    alien.alive = false; // Mark alien as dead
                    this.score += 100; // Increase score for hitting an alien
                    this.alienCount--; // Decrease the alien count
                    break; // Exit inner loop after collision
                }
            }
        }
    }


    // Check if all aliens are dead and create new ones
    if (this.alienCount == 0) {
        this.score += this.alienColumns * this.alienRows * 100;
        this.alienColumns = Math.min(this.alienColumns + 1, this.columns / 2 - 2);
        this.alienRows = Math.min(this.alienRows + 1, this.rows - 6);
        this.alienArray.clear();
        this.bulletArray.clear();
        this.createAliens();
    }
}

   
private void restartLevel() {
    this.alienArray.clear();
    this.bulletArray.clear();
    this.createAliens(); // Recreate aliens for the current level


    // If lives are greater than 0, reset the level with remaining lives
    // No need to change lives here; it is handled in move()
}
    // Create the aliens with proper alignment
public void createAliens() {
    Random random = new Random();

    // Calculate the initial positions for the aliens
    int initialX = this.alienX;  // Starting X position
    int initialY = this.alienY;  // Starting Y position
    int horizontalSpacing = this.alienWidth + 5; // Space between aliens horizontally
    int verticalSpacing = this.alienHeight + 5;   // Space between aliens vertically

    // Loop through rows and columns to create aliens
    for (int r = 0; r < this.alienRows; ++r) {
        for (int c = 0; c < this.alienColumns; ++c) {
            int x = initialX + c * horizontalSpacing;  // Calculate X position for each alien
            int y = initialY + r * verticalSpacing;    // Calculate Y position for each alien

            // Select a random image for the alien
            int randomImgIndex = random.nextInt(this.alienImgArray.size());
            Block alien = new Block(x, y, this.alienWidth, this.alienHeight, this.alienImgArray.get(randomImgIndex));
            this.alienArray.add(alien);
        }
    }

    // Update the alien count
    this.alienCount = this.alienArray.size();
}



    public boolean detectCollision(Block a, Block b) {
        return a.x < b.x + b.width && a.x + a.width > b.x && a.y < b.y + b.height && a.y + a.height > b.y;
    }


    public void actionPerformed(ActionEvent e) {
        this.move();
        this.repaint();
        if (this.gameOver) {
            this.gameLoop.stop();
        }
    }


    public void keyPressed(KeyEvent e) {
    }


    public void keyTyped(KeyEvent e) {
    }


    public void keyReleased(KeyEvent e) {
        if (this.gameOver) {
            // Do not reset lives or level here
            return; // Just return if the game is over
        }
    
        // Check for left and right movement
        if (e.getKeyCode() == KeyEvent.VK_LEFT && this.ship.x - this.shipVelocityX >= 0) {
            this.ship.x -= this.shipVelocityX;
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT
                && this.ship.x + this.shipVelocityX + this.ship.width <= this.boardWidth) {
            this.ship.x += this.shipVelocityX;
        }
    
        // Check for shooting
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            // Create a bullet and add it to the bullet array
            Block bullet = new Block(this.ship.x + this.shipWidth * 15 / 32, this.ship.y, this.bulletWidth,
                    this.bulletHeight, null);
            this.bulletArray.add(bullet);
        }
    
        // Check for pausing the game
        if (e.getKeyCode() == KeyEvent.VK_P) { // You can choose any key for pausing, here 'P' is used
            togglePause(); // Call the pause method
        }
    }

//levels
public void setDifficulty(int difficultyLevel) {
    switch (difficultyLevel) {
        case 1 -> {
            this.alienVelocityX = 1; // Slow speed
            this.alienRows = 2;      // Fewer rows
            this.alienColumns = 3;   // Fewer columns
        }
        case 2 -> {
            this.alienVelocityX = 2; // Medium speed
            this.alienRows = 3;      // More rows
            this.alienColumns = 4;   // More columns
        }
        case 3 -> {
            this.alienVelocityX = 3; // Faster speed
            this.alienRows = 4;      // Increased rows
            this.alienColumns = 5;   // Increased columns
        }
        case 4 -> {
            this.alienVelocityX = 4; // Very fast
            this.alienRows = 3;      // Fewer rows at higher levels
            this.alienColumns = 6;   // Larger grid of enemies
        }
        case 5 -> {
            this.alienVelocityX = 5; // Fastest speed
            this.alienRows = 2;      // Very few rows at highest level
            this.alienColumns = 7;   // Maximum columns
        }
        default -> {
            System.out.println("Invalid level: Setting to default (Level 1).");
            this.alienVelocityX = 1;
            this.alienRows = 2;
            this.alienColumns = 3;
        }
    }


    this.alienArray.clear();
    this.createAliens();
    this.repaint();
}






}    



