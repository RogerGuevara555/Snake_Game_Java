import logic.*;
import complements.*;

import javax.swing.*;


public class Main {
    
    static Snake snake = new Snake();        
    static Board board = new Board(40, 20, snake);
    static SnakePanel panel = new SnakePanel(new PlayerInput(), 55, 20, 15);
    
    public static void main(String[] args) { 
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Snake");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            panel.mostrar(frame);

            new Timer(150, e -> {
                run();
                if (!snake.isAlive()) {
                    ((Timer) e.getSource()).stop();
                }
            }).start();

        });
    }
    
    
    static void run () {
        int[] newDirection = PlayerInput.getDirInCola();
        int[] frontCoord = snake.getFrontCoord();
        char front = board.getBoardSlot(frontCoord);
        
        snake.setDirection(newDirection);
        snake.upgradeState(front);
        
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



