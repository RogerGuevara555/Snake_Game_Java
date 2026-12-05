package complements;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Arrays;


enum Dir {
    UP  (new int[] { 0,-1}),
    DOWN(new int[] { 0, 1}),
    LEFT(new int[] {-1, 0}),
    RIGT(new int[] { 1, 0}),

    ZERO(new int[] { 0, 0});

    public final int[] vector;
    private Dir (int[] vector) {this.vector=vector;}
}


public class PlayerInput extends KeyAdapter {
    
    private static int[] tailDir = Dir.RIGT.vector;
    private static boolean wasPressed = false;

    @Override
    public void keyPressed(KeyEvent e) {
        int[] newDir = switch (e.getKeyCode()) {
            case KeyEvent.VK_UP,    KeyEvent.VK_W -> Dir.UP  .vector;
            case KeyEvent.VK_DOWN,  KeyEvent.VK_S -> Dir.DOWN.vector;
            case KeyEvent.VK_LEFT,  KeyEvent.VK_A -> Dir.LEFT.vector;
            case KeyEvent.VK_RIGHT, KeyEvent.VK_D -> Dir.RIGT.vector;
            default -> null;
        };

        if (newDir == null) return;
        if (!wasPressed) {tailDir = verifyDir(newDir); wasPressed = true;} 
    }

    static int[] verifyDir(int[] newDir) {
        int[] sum = {newDir[0] + tailDir[0], 
                     newDir[1] + tailDir[1]};
        if (Arrays.equals(sum, Dir.ZERO.vector)) return tailDir;
        return newDir;
    }

    public static int[] getCola() {return tailDir;}
    public static void enableInput() {wasPressed = false;}
}
