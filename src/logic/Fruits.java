package logic;

import java.util.List;
import java.util.Random;
import java.util.ArrayList;
import java.util.Arrays;


public class Fruits {

    private List<int[]> fruitCoords;
    
    public Fruits () {
        this.fruitCoords = new ArrayList<int[]>();
    }

    public void spawnFruit (List<int[]> freeCoords) {
        Random rn = new Random();
        int i = rn.nextInt(freeCoords.size());
        int[] newFruit = freeCoords.get(i);

        fruitCoords.add(newFruit);
    }

    public void delete (int[] fruitEaten) {
        for (int[] fruit : fruitCoords) {
            if ( Arrays.equals(fruitEaten, fruit) ) {
                fruitCoords.remove(fruit);
                break;
            }
        }
    }

    public List<int[]> getCoords () {return fruitCoords;}
}
