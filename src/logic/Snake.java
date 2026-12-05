package logic;

import java.util.ArrayList;
import java.util.List;


public class Snake {
    

    private List<int[]> snakeCoords;
    private int[] direction;
    private boolean alive=true;

    
    public Snake () {
        List<int[]> newSnakeCoords = new ArrayList<int[]>();
            newSnakeCoords.add(new int[]{ 0,0});
            newSnakeCoords.add(new int[]{-1,0});
            newSnakeCoords.add(new int[]{-2,0});
            newSnakeCoords.add(new int[]{-3,0});
        this.snakeCoords = newSnakeCoords;
        this.direction = new int[]{0,-1};
    }

    void centerSnakeCoord (int boardX, int boardY) {
        List<int[]> newSnakeCoords = snakeCoords;
        for (int[] coord : newSnakeCoords){
            coord[0] += boardX/2;
            coord[1] += boardY/2;
        }
        this.snakeCoords = newSnakeCoords;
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

        //switch (front) {
        //    case Slot.VOID .repr -> walk(false);
        //    case Slot.APPLE.repr -> walk(true );
        //    case Slot.SNAKE.repr -> die();
        //    case Slot.SNAKE.repr -> die();
        //}

        if      ( front == Slot.VOID .repr ) {walk(false);}
        else if ( front == Slot.APPLE.repr ) {walk(true );} 
        else if ( front == Slot.SNAKE.repr || front == Slot.WALL.repr ) {die();}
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