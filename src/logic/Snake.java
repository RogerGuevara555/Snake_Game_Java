package logic.Snake;

import java.util.ArrayList;
import java.util.List;


public class Snake {
    

    private List<int[]> snakeCoords;
    private int[] direction;
    private boolean alive=true;

    
    public Snake (Board board) {
        List<int[]> newSnakeCoords = new ArrayList<int[]>();
            newSnakeCoords.add(new int[]{ 0,0});
            newSnakeCoords.add(new int[]{-1,0});
            newSnakeCoords.add(new int[]{-2,0});
            newSnakeCoords.add(new int[]{-3,0});

        this.snakeCoords = newSnakeCoords;
        this.snakeCoords = centerSnakeCoord(board);
        this.direction = new int[]{0,-1};
    }
    List<int[]> centerSnakeCoord (Board board) {    //que solo se tengan que pasar los parámetros de board
        List<int[]> newSnakeCoords = snakeCoords;   //        ^
        for (int[] coord : newSnakeCoords){         //        |
            coord[0] += board.X/2;          // correlacion confusa, es mejor que snake quede encapsulada en board
            coord[1] += board.Y/2;
        }
        return newSnakeCoords;
    }


    void walk (boolean grow) {
        int snakeSize = snakeCoords.size();
        int[] frontCoord = getFrontCoord();
        snakeCoords.addFirst(frontCoord);
        if (!grow) {
            snakeCoords.remove(snakeSize); //* removing the tail
        }
    }

    
    public void        die       () {alive = false;}
    public boolean     isAlive   () {return alive;}
    public List<int[]> getCoords () {return snakeCoords;}
    
    public void setDirection (int[] newDirection) {direction = newDirection;} 
    
    
    public void upgradeState(char front) {
        if      ( Slot.VOID .equals(front) ) {walk(false);}
        else if ( Slot.APPLE.equals(front) ) {walk(true );} 
        else if ( Slot.SNAKE.equals(front) || Slot.WALL.equals(front) ) {die();}
    }
    

    public int[] getFrontCoord () {
        int[] headCoord = snakeCoords.get(0);
        int[] frontCoord = new int[] {
            headCoord[0] + direction[0], 
            headCoord[1] + direction[1]
        }; // suma vectorial
        return frontCoord;
    }
}