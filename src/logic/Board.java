package logic;

public class Board {

    private Snake snake;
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
    

    public char[][] makeBoard (int x, int y) {
        char[][] newBoard = new char[y][x];

        for (int row = 0; row < y; row++) {
            for (int slot = 0; slot < x; slot++) {
                newBoard[row][slot] = Slot.VOID.getRepr();
            }
        }
        return newBoard;
    }


    void putSnakeInBoard () {                   //( Board <- Snake )
        for (int[] coord : snake.getCoords()){
            setBoardSlot(coord, Slot.SNAKE.getRepr());  //quitar el getRpr por un .value
        }
    }


    public void reset () {
        this.board = makeBoard(X, Y); 
        putSnakeInBoard();
        //putFruitsInBoard();
    }


    public char getBoardSlot (int[] coord) {
        int coord_X = coord[0]; 
        int coord_Y = coord[1];
        boolean inRangeX = coord_X>=0 && coord_X<X;
        boolean inRangeY = coord_Y>=0 && coord_Y<Y;

        if (inRangeX && inRangeY)
            return board[coord_Y][coord_X];
        else
            return Slot.WALL.getRepr();
    }
    void setBoardSlot (int[] coord, char icon) {
        int coord_X = coord[0]; 
        int coord_Y = coord[1];
        board[coord_Y][coord_X] = icon;
    }
    public char[][] getBoard () {return board;} 

}
