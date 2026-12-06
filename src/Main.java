import logic.*;
import complements.*;

import javax.swing.*;


public class Main {
    
    private static final int cooldown = 150;
    static int X = 35;
    static int Y = 15;

    static Snake  snake  = new Snake (); 
    static Fruits fruits = new Fruits();
    static Board  board  = new Board (X, Y, snake, fruits);
    static SnakePanel panel = new SnakePanel(X+2, Y+2, 15);
    
    public static void main(String[] args) { 
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Snake");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            panel.mostrar(frame);

            new Timer(cooldown, e -> {
                run();
                PlayerInput.enableInput();
                if (!snake.isAlive()) {
                    ((Timer) e.getSource()).stop();
                }
            }).start();

        });
    }
    
    
    static void run () {
        int[] newDirection = PlayerInput.getCola();
        snake.setDirection(newDirection);

        int[] frontCoord = snake.getFrontCoord();
        char front = board.getBoardSlot(frontCoord);
        snake.upgradeState(front);
        //fruits.spawnFruit(board.getFreeSlots());
        
        updateBoard();
    }


    static void updateBoard () {
        board.reset();
        
        int[] headCoord = snake.getCoords().getFirst();
        String[][] decoratedBoard = Restile.decorateBoard(board.getBoard(), headCoord);
        String printableBoard = Restile.makeStringBoard(decoratedBoard);
        
        panel.imprimir(printableBoard);
        if (!snake.isAlive()) panel.printGameOver();
    }
}



