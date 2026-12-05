package complements;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;


enum Dir {
    UP  (new int[] { 0,-1}),
    DOWN(new int[] { 0, 1}),
    LEFT(new int[] {-1, 0}),
    RIGT(new int[] { 1, 0});

    public final int[] vector;

    private Dir (int[] vector) {this.vector=vector;}
}


public class PlayerInput extends KeyAdapter {
    
    private static int[] cola = Dir.RIGT.vector;
    private static boolean wasPressed = false;

    @Override
    public void keyPressed(KeyEvent e) {
        int[] nueva = switch (e.getKeyCode()) {
            case KeyEvent.VK_UP,    KeyEvent.VK_W -> Dir.UP  .vector;
            case KeyEvent.VK_DOWN,  KeyEvent.VK_S -> Dir.DOWN.vector;
            case KeyEvent.VK_LEFT,  KeyEvent.VK_A -> Dir.LEFT.vector;
            case KeyEvent.VK_RIGHT, KeyEvent.VK_D -> Dir.RIGT.vector;
            default -> null;
        };

        if (nueva == null) return;
        if (!wasPressed) {cola = nueva; wasPressed = true;} 
    }

    static int[] verifyDir(int[] dir) {}

    public static int[] getCola() {return cola;}
    public static void enableInput() {wasPressed = false;}
}
