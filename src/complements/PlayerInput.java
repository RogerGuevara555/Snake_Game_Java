package complements;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;


public class PlayerInput extends KeyAdapter {
    
    private static int[] cola = {1,0}; //derecha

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
        cola = nueva;
    }

    public static int[] getDirInCola() {return cola;}
}
