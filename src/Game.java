import java.awt.Color;
import java.awt.*;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class Game extends JPanel implements KeyListener {
    private Gameboard board;
    private Gameboard previousBoard;
    private static Game newGame = new Game();
    private static JFrame frame = new JFrame( "2048" );

    private int highScore;

    private String fileName = "2048.txt";

    public Game() {
        board = new Gameboard();
        previousBoard = new Gameboard();
        board.setScore(0);
        board.randomSpawn();
        
        highScore = getHighScore();
    }

    public Gameboard getBoard() { return board; }
    public Gameboard getPreviousBoard() { return previousBoard; }

    public void setUpGUI() {
        frame.addKeyListener(newGame);
        frame.getContentPane().add(newGame);
        frame.setSize(1200, 800);
        frame.setVisible(true);
    }
    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyChar();
        int previousTotal = getTileSum();
        if (e.getKeyCode() == KeyEvent.VK_UP || key == 'w') {
            if(board.up()) board.randomSpawn();
            onPress(previousTotal);
        }
        else if (e.getKeyCode() == KeyEvent.VK_DOWN || key == 's') {
            if(board.down()) board.randomSpawn();
            onPress(previousTotal);
        }
        else if (e.getKeyCode() == KeyEvent.VK_LEFT || key == 'a') {
            if(board.left()) board.randomSpawn();
            onPress(previousTotal);
        }
        else if (e.getKeyCode() == KeyEvent.VK_RIGHT || key == 'd') {;
            if(board.right()) board.randomSpawn();
            onPress(previousTotal);
        }
        else if (key == 'q') {
            System.exit(0);
        }
        else if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            // System.out.print("RESET");
            board = new Gameboard();
            board.randomSpawn();
            board.randomSpawn();
            onPress(previousTotal);
        }
        /* test game over
        else if (key == 'g') {
            makeGameOver(board);
        }
        */
        
    }
    public void onPress(int previousTotal) {
    if (previousTotal > getTileSum()) { /* System.out.println("*********ERROR: tile sum went down*********");*/ }
        frame.repaint();
        board.copyBoard(board, previousBoard);
    }

/* NOT USING */
    public void keyReleased(KeyEvent e) {
        // TODO Auto-generated method stub

    }

    public void keyTyped(KeyEvent e) {
        // TODO Auto-generated method stub

    }
/* *********** */
    public void paint(Graphics g) {
        super.paint(g);
        highScore = getHighScore();
        setHighScore();
        Graphics2D g2 = (Graphics2D) g;
        g.setFont(new Font("Arial", Font.PLAIN, 36)); 
        g2.drawString("2048", 560, 50);
        g.setFont(new Font("Arial", Font.PLAIN, 24)); 
        g2.drawString("High Score: " + highScore, 450 - 4 * String.valueOf(highScore).length(), 100);
        g2.drawString("Score: " + board.getScore(), 650 - 4 * String.valueOf(board.getScore()).length(), 100);
        g2.drawString("Highest Tile: " + board.getHighestTile(), 530 - 4 * String.valueOf(board.getHighestTile()).length(), 150); 
        g2.drawString("Press 'q' to quit", 530, 650);
        g2.drawString("Use wasd or the arrow keys to move", 400, 700);
        g2.drawString("Press enter to start or restart later", 425, 750);

        g2.setColor(Color.GRAY);
        g2.fillRect(400, 180, 400, 400);

        for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                drawTiles(g, board.getTile(i, j), j * 96 + 415, i * 96 + 195 );
            }
        }

        if ( board.gameOver() ) {
            System.out.println("*********GAME OVER*********");
            g2.setColor( Color.gray );
            // g2.fillRect( 140, 50, 250, 250 );
            for ( int i = 0; i < 4; i++ ) {
                for ( int j = 0; j < 4; j++ ) {
                    g2.setColor( Color.RED );
                    g2.fillRect( j * 96 + 415, i * 96 + 195, 80, 80);
                    g2.setColor( Color.black );
                    g.drawString( "GAME", j * 96 + 420, i * 96 + 235 );
                    g.drawString( "OVER", j * 96 + 420, i * 96 + 260 );
                }
            }
            setHighScore();
        }
    }
    public void drawTiles(Graphics g, Tile tile, int x, int y) {    
        int value = tile.getValue();
        int valueLength = String.valueOf(value).length();
        Graphics2D g2 = (Graphics2D) g;

        g2.setColor(Color.lightGray);
        g2.fillRect(x, y, 80, 80);
        g2.setColor(Color.black);
        if (value > 0) {
            g2.setColor(tile.getColor());
            g2.fillRect(x, y, 80, 80);
            g2.setColor(Color.black);
            g2.setFont(new Font("TimesRoman", Font.PLAIN, 24)); 
            g2.drawString(String.valueOf(value), x + 35 - valueLength * 3, y + 44);
        }
    }

    public int getTileSum() {
        int sum = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                sum += board.getTile(i, j).getValue();
            }
        }
        return sum;
    }

    public void setHighScore() {
        if (board.getScore() > highScore) {
            highScore = board.getScore();
            // printWriter.print("");
            TextIO.writeFile(fileName);
            TextIO.putln(highScore);
        }
    }

    public int getHighScore() {
        int score = 0;
        try {
			TextIO.readFile(fileName);
            score = TextIO.getlnInt();
		}
		catch(IllegalArgumentException e) {
			System.out.println(e.getMessage());
			System.exit(0);
		}
        return score;	
    }
/* testing method */
    public void makeGameOver(Gameboard board) {
        int number = 1;
        Tile[][] tiles = board.getTiles();
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                tiles[i][j].setValue(number);
                number++;
            }
        }
    }
}
