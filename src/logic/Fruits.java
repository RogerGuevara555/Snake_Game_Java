package logic;

import java.util.List;
import java.util.Random;
import java.util.ArrayList;


public class Fruits {

    private List<int[]> fruitsCoords;
    
    public Fruits () {
        this.fruitsCoords = new ArrayList<int[]>();
    }

    public void spawnFruit (List<int[]> freeCoords) {
        Random rn = new Random();
        int i = rn.nextInt(freeCoords.size());
        int[] newFruit = freeCoords.get(i);

        fruitsCoords.add(newFruit);
    }

    public List<int[]> getCoords () {return fruitsCoords;}
}
