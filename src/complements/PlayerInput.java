package complements;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;


enum Dir {
    RIGT(new int[] {0,-1}),
    LEFT(new int[] {0,-1}),
    UP  (new int[] {0,-1}),
    DOWN(new int[] {0,-1})
}


public class PlayerInput extends KeyAdapter {
    
    private static int[] cola = {1,0}; //derecha
    private static boolean wasPressed = false;

    @Override
    public void keyPressed(KeyEvent e) {
        int[] nueva = switch (e.getKeyCode()) {
            case KeyEvent.VK_UP,    KeyEvent.VK_W -> new int[] { 0,-1};
            case KeyEvent.VK_DOWN,  KeyEvent.VK_S -> new int[] { 0, 1};
            case KeyEvent.VK_LEFT,  KeyEvent.VK_A -> new int[] {-1, 0};
            case KeyEvent.VK_RIGHT, KeyEvent.VK_D -> new int[] { 1, 0};
            default -> null;
        };

        if (nueva == null) return;
        if (!wasPressed) {cola = nueva; wasPressed = true;} 
    }

    static int[] verifyDir(int[] dir) {}

    public static int[] getCola() {return cola;}
    public static void enableInput() {wasPressed = false;}
}
