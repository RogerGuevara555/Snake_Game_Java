import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.*;


public class Main {
    
    static Board board = new Board(40, 20);
    static Snake snake = new Snake(board);        
    static SnakePanel panel = new SnakePanel(new PlayerInput(), 55, 20, 15);
    
    public static void main(String[] args) { 
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Snake");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            panel.mostrar(frame);

            new Timer(150, e -> {
                gameLoop();
                if (!snake.isAlive()) {
                    ((Timer) e.getSource()).stop();
                }
            }).start();

        });
    }
    
    
    static void gameLoop () {
        int[] newDirection = PlayerInput.getDirInCola();
        int[] frontCoord = snake.getFrontCoord();
        char front = board.getBoardSlot(frontCoord);
        
        snake.setDirection(newDirection);
        snake.upgradeState(front);
        
        updateBoard();
    }


    static void updateBoard () {
        board.reset();
        board.putSnakeInBoard(snake);
        
        String[][] decoratedBoard = Restile.decorateBoard(board.getBoard(), snake);
        String printableBoard = Restile.makeStringBoard(decoratedBoard);
        
        panel.imprimir(printableBoard);
        if (!snake.isAlive()) panel.printGameOver();
    }
}



class PlayerInput extends KeyAdapter {
    
    private static int[] cola = {1,0}; //derecha

    @Override
    public void keyPressed(KeyEvent e) {
        int[] nueva = switch (e.getKeyCode()) {
            case KeyEvent.VK_UP,    KeyEvent.VK_W -> cola = new int[] { 0,-1};
            case KeyEvent.VK_DOWN,  KeyEvent.VK_S -> cola = new int[] { 0, 1};
            case KeyEvent.VK_LEFT,  KeyEvent.VK_A -> cola = new int[] {-1, 0};
            case KeyEvent.VK_RIGHT, KeyEvent.VK_D -> cola = new int[] { 1, 0};
            default -> null;
        };

        if (nueva == null) return;

    }

    // Llamar una sola vez al inicio de cada tick del game loop
    public static int[] getDirInCola() {return cola;}
}