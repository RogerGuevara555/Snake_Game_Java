import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayDeque;
import java.util.Deque;


public class Main {
    
    public static void main(String[] args) { 

        gameLoop();
        System.out.println();
    }
    
    
    
    static Board board = new Board(40, 20);
    static Snake snake = new Snake(board);        
    
    
    static void gameLoop () {
        while (snake.isAlive()) {
            updateBoard();
            
            int[] frontCoord = snake.getFrontCoord();
            char front = board.getBoardSlot(frontCoord);
            if      ( Slot.VOID.equals (front) ) {snake.walk(false);}
            else if ( Slot.APPLE.equals(front) ) {snake.walk( true);} 
            else if ( Slot.SNAKE.equals(front) || Slot.WALL.equals(front) ) {snake.die();}
            
            int[] newDirection = SnakeInput.getDirInCola();
            snake.setDirection(newDirection);
            waitCoolDown();
        }
        Interface.printGameOver();
    }
    

    static void updateBoard () {
        Interface.cleanTerminal();

        board.reset();
        board.putSnakeInBoard(snake);
        
        String[][] decoratedBoard = Restile.decorateBoard(board.getBoard(), snake);
        String printableBoard = Restile.makeStringBoard(decoratedBoard);
        
        Interface.printFrame(printableBoard);
    }


    static void waitCoolDown () {
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}



class Interface {
    
    static void cleanTerminal () {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }


    static void printFrame(String printableBoard) {
        System.out.println(printableBoard);
    }


    public static void printGameOver () {
        String gameOver = """
                 _____                        _____                
                |  __ \\                      |  _  |               
                | |  \\/ __ _ _ __ ___   ___  | | | |_   _____ _ __ 
                | | __ / _` | '_ ` _ \\ / _ \\ | | | \\ \\ / / _ \\ '__|
                | |_\\ \\ (_| | | | | | |  __/ \\ \\_/ /\\ V /  __/ |   
                 \\____/\\__,_|_| |_| |_|\\___|  \\___/  \\_/ \\___|_|   
                """;;
        System.out.println(gameOver);
    }

}



class SnakeInput extends KeyAdapter {
    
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