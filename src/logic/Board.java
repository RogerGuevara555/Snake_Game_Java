package logic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Board {

    private Snake snake;
    private Fruits fruits;
    private char[][] board;
    final int X;                
    final int Y;

    
    public Board (int x, int y) {
        this.X = x;
        this.Y = y;
        this.board = makeBoard(x, y);
    }
    public Board (int x, int y, Snake snake) {
        this.X = x;
        this.Y = y;
        this.snake = snake;
        this.board = makeBoard(x, y);
        snake.centerSnakeCoord(x, y); putSnakeInBoard();
    }
    public Board (int x, int y, Snake snake, Fruits fruits) {
        this.X = x;
        this.Y = y;
        this.snake = snake;
        this.fruits = fruits;
        this.board = makeBoard(x, y);
        snake.centerSnakeCoord(x, y);      putSnakeInBoard(); 
        fruits.spawnFruit(getFreeSlots());
        fruits.spawnFruit(getFreeSlots()); putFruitsInBoard();
    }
    

    public char[][] makeBoard (int x, int y) {
        char[][] newBoard = new char[y][x];

        for (int row = 0; row < y; row++) {
            for (int slot = 0; slot < x; slot++) {
                newBoard[row][slot] = Slot.VOID.repr;
            }
        }
        return newBoard;
    }


    void putSnakeInBoard () {
        for (int[] coord : snake.getCoords()){
            setBoardSlot(coord, Slot.SNAKE.repr);
        }
    }                                   // TODO  Debo unificar esta funcion haciendo que resiva como parámetro 
    void putFruitsInBoard () {          // TODO una clase entidad (padre abstracto de Snake y Fruits)
        for (int[] coord : fruits.getCoords()){
            setBoardSlot(coord, Slot.APPLE.repr);
        }
    }


    public void reset () {
        this.board = makeBoard(X, Y); 
        putSnakeInBoard();
        putFruitsInBoard();
    }


    public boolean appleEaten () {
        int[] headCoord = snake.getHead();

        for (int[] fruit : fruits.getCoords()) {
            if ( Arrays.equals(fruit, headCoord) ) {
                return true;
            }
        }
        return false;
    }


    public char[][] getBoard () {return board;}

    public char getBoardSlot (int[] coord) {
        int coord_X = coord[0]; 
        int coord_Y = coord[1];
        boolean inRangeX = coord_X>=0 && coord_X<X;
        boolean inRangeY = coord_Y>=0 && coord_Y<Y;

        if (inRangeX && inRangeY)
            return board[coord_Y][coord_X];
        else
            return Slot.WALL.repr;
    }
    void setBoardSlot (int[] coord, char icon) {
        int coord_X = coord[0]; 
        int coord_Y = coord[1];
        board[coord_Y][coord_X] = icon;
    }
    
    public List<int[]> getFreeSlots () {
        List<int[]> freeSlots = new ArrayList<>();
        
        for (int i=0; i<this.Y; i++) {
            for (int j=0; j<this.X; j++) {
                if (board[i][j] == Slot.VOID.repr) freeSlots.add(new int[] {j, i});
            }
        }
        return freeSlots;
    }

}
