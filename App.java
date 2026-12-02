import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.LayoutManager;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;


import javax.swing.JProgressBar;


public class App {
    static JFrame frame;
    static JPanel overlayMenu;
    static SpaceInvaders spaceInvaders;
    static JPanel splashScreenPanel;


    // Variable for storing the best score
    static int bestScore = 0;


    public App() {
    }


    public static void main(String[] args) {
        int tileSize = 32;
        int rows = 16;
        int columns = 16;
        int boardWidth = tileSize * columns;
        int boardHeight = tileSize * rows;


        frame = new JFrame("Space Invaders");
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo((Component) null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        // Create and show the splash screen first
        splashScreenPanel = createSplashScreen();
        frame.add(splashScreenPanel);
        frame.setVisible(true);


        new Thread(() -> {
            try {
                Thread.sleep(3000); // splash screen for 3 seconds
                frame.remove(splashScreenPanel); // Removes the splash screen
                spaceInvaders = new SpaceInvaders();
                frame.add(spaceInvaders);
                overlayMenu = createOverlayMenu();
                spaceInvaders.setLayout((LayoutManager) null);
                spaceInvaders.add(overlayMenu);
                spaceInvaders.revalidate();
                spaceInvaders.repaint();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }


    public static JPanel createSplashScreen() {
        JPanel splashPanel = new JPanel();
        splashPanel.setBackground(Color.BLACK); // Black background
        splashPanel.setLayout(new BorderLayout());


        // Image
        ImageIcon splashImageIcon = new ImageIcon("GROUP3_SpaceInvader_FINAL/logospace.png");
        Image splashImage = splashImageIcon.getImage();
        Image scaledImage = splashImage.getScaledInstance(frame.getWidth(), frame.getHeight() - 50, Image.SCALE_SMOOTH);
        JLabel splashLabel = new JLabel(new ImageIcon(scaledImage));
        splashPanel.add(splashLabel, BorderLayout.CENTER);


        // Progress bar
        JProgressBar progressBar = new JProgressBar();
        progressBar.setIndeterminate(true);
        progressBar.setBackground(Color.BLACK);
        progressBar.setForeground(Color.GREEN);
        splashPanel.add(progressBar, BorderLayout.SOUTH);


        return splashPanel;
    }


    public static JPanel createOverlayMenu() {
        JPanel panel = new JPanel();
        panel.setBounds(150, 150, 200, 300);
        panel.setBackground(new Color(0, 0, 0, 200));
        panel.setLayout(new GridLayout(5, 1, 10, 10));


        // Best score label at the top
        JLabel bestScoreLabel = new JLabel("Best Score: " + bestScore, JLabel.CENTER);
        bestScoreLabel.setFont(new Font("Arial", Font.BOLD, 26));
        bestScoreLabel.setForeground(Color.WHITE);
        panel.add(bestScoreLabel);


        JButton playButton = new JButton("Play");
        JButton instructionsButton = new JButton("Instructions");
        JButton exitButton = new JButton("Exit");


        playButton.addActionListener((e) -> {
            overlayMenu.setVisible(false);
            showLevelMenu();
        });
        instructionsButton.addActionListener((e) -> {
            showInstructions();
        });
        exitButton.addActionListener((e) -> {
            System.exit(0);
        });


        JButton[] buttons = { playButton, instructionsButton, exitButton };


        for (JButton button : buttons) {
            button.setFont(new Font("Arial", Font.BOLD, 16));
            button.setBackground(new Color(53, 51, 205)); // main menu button color
            button.setForeground(Color.WHITE);
            panel.add(button);
        }


        return panel;
    }


    public static void showLevelMenu() {
        JPanel levelMenu = new JPanel();
        levelMenu.setBounds(150, 100, 200, 300);
        levelMenu.setBackground(new Color(0, 0, 0, 200));
        levelMenu.setLayout(new GridLayout(6, 1, 10, 10)); // Increased rows level selection


        // Level buttons
        JButton level1Button = new JButton("Level 1");
        JButton level2Button = new JButton("Level 2");
        JButton level3Button = new JButton("Level 3");
        JButton level4Button = new JButton("Level 4");
        JButton level5Button = new JButton("Level 5");


        level1Button.addActionListener((e) -> {
            startGame("Level 1");
        });
        level2Button.addActionListener((e) -> {
            startGame("Level 2");
        });
        level3Button.addActionListener((e) -> {
            startGame("Level 3");
        });
        level4Button.addActionListener((e) -> {
            startGame("Level 4");
        });
        level5Button.addActionListener((e) -> {
            startGame("Level 5");
        });


        JButton backButton = new JButton("Back");
        backButton.addActionListener((e) -> {
            spaceInvaders.remove(levelMenu);
            overlayMenu.setVisible(true);
            spaceInvaders.revalidate();
            spaceInvaders.repaint();
        });


        // button colors
        JButton[] buttons = { level1Button, level2Button, level3Button, level4Button, level5Button, backButton };


        level1Button.setBackground(new Color(15, 255, 187));
        level2Button.setBackground(new Color(218, 67, 250));
        level3Button.setBackground(new Color(255, 0, 255));
        level4Button.setBackground(new Color(113, 1, 219));
        level5Button.setBackground(new Color(11, 79, 162));
        backButton.setBackground(new Color(53, 51, 205));


        for (JButton button : buttons) {
            button.setFont(new Font("Arial", Font.BOLD, 16));
            button.setForeground(Color.WHITE); // Text color


            // button color hover
            button.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    button.setBackground(button.getBackground().darker()); // Darken color on hover
                }


                @Override
                public void mouseExited(MouseEvent e) {
                    button.setBackground(button.getBackground().brighter()); // Revert to original color
                }
            });
            levelMenu.add(button);
        }


        spaceInvaders.add(levelMenu);
        spaceInvaders.revalidate();
        spaceInvaders.repaint();
    }


    public static void startGame(String level) {
        Component[] components = spaceInvaders.getComponents();
        for (Component component : components) {
            if (component instanceof JPanel) {
                spaceInvaders.remove(component);
            }
        }


        switch (level) {
            case "Level 1":
                spaceInvaders.setDifficulty(1);
                break;
            case "Level 2":
                spaceInvaders.setDifficulty(2);
                break;
            case "Level 3":
                spaceInvaders.setDifficulty(3);
                break;
            case "Level 4":
                spaceInvaders.setDifficulty(4);
                break;
            case "Level 5":
                spaceInvaders.setDifficulty(5);
                break;
        }


        spaceInvaders.requestFocus();
        spaceInvaders.revalidate();
        spaceInvaders.repaint();
    }


    public static void showInstructions() {
        JPanel instructionMenu = new JPanel();
        instructionMenu.setBounds(150, 100, 200, 300);
        instructionMenu.setBackground(new Color(0, 0, 0, 200));
        instructionMenu.setLayout(new BorderLayout());
        JLabel instructions = new JLabel(
                "<html><div style='text-align:center;color:white;'>Use LEFT and RIGHT arrows to move.<br>Press SPACE to shoot.<br>Destroy all aliens to win!<br>Avoid being hit by aliens.</div></html>",
                0);
        instructions.setFont(new Font("Arial", 0, 12));
        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", 1, 16));
        backButton.setBackground(Color.DARK_GRAY);
        backButton.setForeground(Color.WHITE);
        backButton.addActionListener((e) -> {
            spaceInvaders.remove(instructionMenu);
            overlayMenu.setVisible(true);
            spaceInvaders.revalidate();
            spaceInvaders.repaint();
        });
        instructionMenu.add(instructions, "Center");
        instructionMenu.add(backButton, "South");
        overlayMenu.setVisible(false);
        spaceInvaders.add(instructionMenu);
        spaceInvaders.revalidate();
        spaceInvaders.repaint();
    }


    // Method to update the best score label
    public static void updateBestScoreLabel() {
        JLabel bestScoreLabel = (JLabel) overlayMenu.getComponent(0);
        bestScoreLabel.setText("Best Score: " + bestScore);
    }
}

